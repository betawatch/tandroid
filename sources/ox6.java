// default package

import android.content.Context;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$RouteCallback;
import android.media.RouteDiscoveryPreference;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Messenger;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ox6 extends ez6 {
    public final jx6 E;
    public final r40 F;
    public ArrayList G;
    public final ArrayMap H;
    public final MediaRouter2 r;
    public final sq3 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final nx6 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public ox6(Context context, sq3 sq3Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new nx6(this);
        this.E = new jx6(this);
        this.G = new ArrayList();
        this.H = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = sq3Var;
        this.F = new r40(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new mx6(this, (byte) 1);
        } else {
            this.x = new mx6(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(dz6 dz6Var) {
        MediaRouter2.RoutingController routingController;
        if ((dz6Var instanceof kx6) && (routingController = ((kx6) dz6Var).g) != null) {
            return routingController.getId();
        }
        return null;
    }

    @Override // ez6
    public final cz6 c(String str) {
        Iterator it = this.w.entrySet().iterator();
        while (it.hasNext()) {
            kx6 kx6Var = (kx6) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, kx6Var.f)) {
                return kx6Var;
            }
        }
        return null;
    }

    @Override // ez6
    public final dz6 d(String str) {
        return new lx6((String) this.H.get(str), null);
    }

    @Override // ez6
    public final dz6 e(String str, String str2) {
        String str3 = (String) this.H.get(str);
        for (kx6 kx6Var : this.w.values()) {
            if (TextUtils.equals(str2, kx6Var.p())) {
                return new lx6(str3, kx6Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new lx6(str3, null);
    }

    @Override // ez6
    public final void f(jy6 jy6Var) {
        RouteDiscoveryPreference build;
        String str;
        int i = oz6.c == null ? 0 : oz6.c().B;
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        jx6 jx6Var = this.E;
        nx6 nx6Var = this.y;
        if (i <= 0) {
            this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
            this.r.unregisterTransferCallback(nx6Var);
            this.r.unregisterControllerCallback(jx6Var);
            return;
        }
        qz6 qz6Var = oz6.c().u;
        boolean z = qz6Var == null ? false : qz6Var.d;
        if (jy6Var == null) {
            jy6Var = new jy6(gz6.c, false);
        }
        jy6Var.a();
        ArrayList c = jy6Var.b.c();
        if (!z) {
            c.remove("android.media.intent.category.LIVE_AUDIO");
        } else if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
            c.add("android.media.intent.category.LIVE_AUDIO");
        }
        fz6 fz6Var = new fz6();
        fz6Var.a(c);
        gz6 b = fz6Var.b();
        boolean b2 = jy6Var.b();
        if (b == null) {
            te6.i("selector must not be null");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBundle("selector", b.a);
        bundle.putBoolean("activeScan", b2);
        MediaRouter2 mediaRouter2 = this.r;
        b.a();
        if (b.b.contains(null)) {
            ae3.c();
            build = new RouteDiscoveryPreference.Builder(new ArrayList(), false).build();
        } else {
            boolean z2 = bundle.getBoolean("activeScan");
            ArrayList arrayList = new ArrayList();
            ArrayList c2 = b.c();
            int size = c2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = c2.get(i2);
                i2++;
                str = (String) obj;
                str.getClass();
                switch (str) {
                    case "android.media.intent.category.REMOTE_PLAYBACK":
                        str = "android.media.route.feature.REMOTE_PLAYBACK";
                        break;
                    case "android.media.intent.category.LIVE_AUDIO":
                        str = "android.media.route.feature.LIVE_AUDIO";
                        break;
                    case "android.media.intent.category.LIVE_VIDEO":
                        str = "android.media.route.feature.LIVE_VIDEO";
                        break;
                }
                arrayList.add(str);
            }
            build = new RouteDiscoveryPreference.Builder(arrayList, z2).build();
        }
        r40 r40Var = this.F;
        mediaRouter2.registerRouteCallback(r40Var, mediaRouter2$RouteCallback, build);
        this.r.registerTransferCallback(r40Var, nx6Var);
        this.r.registerControllerCallback(r40Var, jx6Var);
    }

    public final MediaRoute2Info o(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = this.G;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            MediaRoute2Info f = te6.f(obj);
            if (TextUtils.equals(f.getId(), str)) {
                return f;
            }
        }
        return null;
    }

    public final void q() {
        ArrayList arrayList = new ArrayList();
        ArraySet arraySet = new ArraySet();
        Iterator<MediaRoute2Info> it = this.r.getRoutes().iterator();
        while (it.hasNext()) {
            MediaRoute2Info f = te6.f(it.next());
            if (f != null && !arraySet.contains(f) && !f.isSystemRoute()) {
                arraySet.add(f);
                arrayList.add(f);
            }
        }
        if (arrayList.equals(this.G)) {
            return;
        }
        this.G = arrayList;
        ArrayMap arrayMap = this.H;
        arrayMap.clear();
        ArrayList arrayList2 = this.G;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            MediaRoute2Info f2 = te6.f(obj);
            Bundle extras = f2.getExtras();
            if (extras == null || extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") == null) {
                Log.w("MR2Provider", "Cannot find the original route Id. route=" + f2);
            } else {
                arrayMap.put(f2.getId(), extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.G;
        int size2 = arrayList4.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList4.get(i3);
            i3++;
            MediaRoute2Info f3 = te6.f(obj2);
            hy6 x = npa.x(f3);
            if (f3 != null) {
                arrayList3.add(x);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (!arrayList3.isEmpty()) {
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                hy6 hy6Var = (hy6) obj3;
                if (hy6Var == null) {
                    te6.i("route must not be null");
                    return;
                } else {
                    if (arrayList5.contains(hy6Var)) {
                        te6.i("route descriptor already added");
                        return;
                    }
                    arrayList5.add(hy6Var);
                }
            }
        }
        g(new eq4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        gy6 gy6Var;
        kx6 kx6Var = (kx6) this.w.get(routingController);
        if (kx6Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList h = npa.h(selectedRoutes);
        int i = 0;
        hy6 x = npa.x(te6.f(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(R.string.mr_dialog_default_group_name);
        hy6 hy6Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    hy6Var = new hy6(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (hy6Var == null) {
            gy6Var = new gy6(routingController.getId(), string);
            Bundle bundle2 = gy6Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            gy6Var = new gy6(hy6Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = gy6Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        gy6Var.c.clear();
        gy6Var.a(x.b());
        ArrayList arrayList = gy6Var.b;
        arrayList.clear();
        if (!h.isEmpty()) {
            int size = h.size();
            while (i < size) {
                Object obj = h.get(i);
                i++;
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    te6.i("groupMemberId must not be empty");
                    return;
                } else if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        hy6 b = gy6Var.b();
        ArrayList h2 = npa.h(routingController.getSelectableRoutes());
        ArrayList h3 = npa.h(routingController.getDeselectableRoutes());
        eq4 eq4Var = (eq4) this.n;
        if (eq4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<hy6> list = eq4Var.b;
        if (!list.isEmpty()) {
            for (hy6 hy6Var2 : list) {
                String d = hy6Var2.d();
                arrayList2.add(new bz6(hy6Var2, h.contains(d) ? 3 : 1, h3.contains(d), h2.contains(d), true));
            }
        }
        kx6Var.o = b;
        kx6Var.l(b, arrayList2);
    }

    public final void s(String str) {
        MediaRoute2Info o = o(str);
        if (o != null) {
            this.r.transferTo(o);
            return;
        }
        Log.w("MR2Provider", "transferTo: Specified route not found. routeId=" + str);
    }
}
