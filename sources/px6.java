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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class px6 extends fz6 {
    public final kx6 E;
    public final r40 F;
    public ArrayList G;
    public final ArrayMap H;
    public final MediaRouter2 r;
    public final tq3 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final ox6 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public px6(Context context, tq3 tq3Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new ox6(this);
        this.E = new kx6(this);
        this.G = new ArrayList();
        this.H = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = tq3Var;
        this.F = new r40(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new nx6(this, (byte) 1);
        } else {
            this.x = new nx6(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(ez6 ez6Var) {
        MediaRouter2.RoutingController routingController;
        if ((ez6Var instanceof lx6) && (routingController = ((lx6) ez6Var).g) != null) {
            return routingController.getId();
        }
        return null;
    }

    @Override // fz6
    public final dz6 c(String str) {
        Iterator it = this.w.entrySet().iterator();
        while (it.hasNext()) {
            lx6 lx6Var = (lx6) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, lx6Var.f)) {
                return lx6Var;
            }
        }
        return null;
    }

    @Override // fz6
    public final ez6 d(String str) {
        return new mx6((String) this.H.get(str), null);
    }

    @Override // fz6
    public final ez6 e(String str, String str2) {
        String str3 = (String) this.H.get(str);
        for (lx6 lx6Var : this.w.values()) {
            if (TextUtils.equals(str2, lx6Var.p())) {
                return new mx6(str3, lx6Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new mx6(str3, null);
    }

    @Override // fz6
    public final void f(ky6 ky6Var) {
        RouteDiscoveryPreference build;
        String str;
        int i = pz6.c == null ? 0 : pz6.c().B;
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        kx6 kx6Var = this.E;
        ox6 ox6Var = this.y;
        if (i <= 0) {
            this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
            this.r.unregisterTransferCallback(ox6Var);
            this.r.unregisterControllerCallback(kx6Var);
            return;
        }
        rz6 rz6Var = pz6.c().u;
        boolean z = rz6Var == null ? false : rz6Var.d;
        if (ky6Var == null) {
            ky6Var = new ky6(hz6.c, false);
        }
        ky6Var.a();
        ArrayList c = ky6Var.b.c();
        if (!z) {
            c.remove("android.media.intent.category.LIVE_AUDIO");
        } else if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
            c.add("android.media.intent.category.LIVE_AUDIO");
        }
        gz6 gz6Var = new gz6();
        gz6Var.a(c);
        hz6 b = gz6Var.b();
        boolean b2 = ky6Var.b();
        if (b == null) {
            ue6.j("selector must not be null");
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
        this.r.registerTransferCallback(r40Var, ox6Var);
        this.r.registerControllerCallback(r40Var, kx6Var);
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
            MediaRoute2Info f = ue6.f(obj);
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
            MediaRoute2Info f = ue6.f(it.next());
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
            MediaRoute2Info f2 = ue6.f(obj);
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
            MediaRoute2Info f3 = ue6.f(obj2);
            iy6 x = mpa.x(f3);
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
                iy6 iy6Var = (iy6) obj3;
                if (iy6Var == null) {
                    ue6.j("route must not be null");
                    return;
                } else {
                    if (arrayList5.contains(iy6Var)) {
                        ue6.j("route descriptor already added");
                        return;
                    }
                    arrayList5.add(iy6Var);
                }
            }
        }
        g(new fq4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        hy6 hy6Var;
        lx6 lx6Var = (lx6) this.w.get(routingController);
        if (lx6Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList h = mpa.h(selectedRoutes);
        int i = 0;
        iy6 x = mpa.x(ue6.f(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(R.string.mr_dialog_default_group_name);
        iy6 iy6Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    iy6Var = new iy6(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (iy6Var == null) {
            hy6Var = new hy6(routingController.getId(), string);
            Bundle bundle2 = hy6Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            hy6Var = new hy6(iy6Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = hy6Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        hy6Var.c.clear();
        hy6Var.a(x.b());
        ArrayList arrayList = hy6Var.b;
        arrayList.clear();
        if (!h.isEmpty()) {
            int size = h.size();
            while (i < size) {
                Object obj = h.get(i);
                i++;
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    ue6.j("groupMemberId must not be empty");
                    return;
                } else if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        iy6 b = hy6Var.b();
        ArrayList h2 = mpa.h(routingController.getSelectableRoutes());
        ArrayList h3 = mpa.h(routingController.getDeselectableRoutes());
        fq4 fq4Var = (fq4) this.n;
        if (fq4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<iy6> list = fq4Var.b;
        if (!list.isEmpty()) {
            for (iy6 iy6Var2 : list) {
                String d = iy6Var2.d();
                arrayList2.add(new cz6(iy6Var2, h.contains(d) ? 3 : 1, h3.contains(d), h2.contains(d), true));
            }
        }
        lx6Var.o = b;
        lx6Var.l(b, arrayList2);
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
