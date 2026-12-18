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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class j67 extends a87 {
    public final e67 H;
    public final b60 I;
    public ArrayList J;
    public final ArrayMap K;
    public final MediaRouter2 r;
    public final br4 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final i67 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public j67(Context context, br4 br4Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new i67(this);
        this.H = new e67(this);
        this.J = new ArrayList();
        this.K = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = br4Var;
        this.I = new b60(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new h67(this, (byte) 1);
        } else {
            this.x = new h67(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(z77 z77Var) {
        MediaRouter2.RoutingController routingController;
        if ((z77Var instanceof f67) && (routingController = ((f67) z77Var).g) != null) {
            return routingController.getId();
        }
        return null;
    }

    @Override // a87
    public final y77 c(String str) {
        Iterator it = this.w.entrySet().iterator();
        while (it.hasNext()) {
            f67 f67Var = (f67) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, f67Var.f)) {
                return f67Var;
            }
        }
        return null;
    }

    @Override // a87
    public final z77 d(String str) {
        return new g67((String) this.K.get(str), null);
    }

    @Override // a87
    public final z77 e(String str, String str2) {
        String str3 = (String) this.K.get(str);
        for (f67 f67Var : this.w.values()) {
            if (TextUtils.equals(str2, f67Var.p())) {
                return new g67(str3, f67Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new g67(str3, null);
    }

    @Override // a87
    public final void f(f77 f77Var) {
        RouteDiscoveryPreference build;
        String str;
        int i = j87.c == null ? 0 : j87.c().B;
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        e67 e67Var = this.H;
        i67 i67Var = this.y;
        if (i <= 0) {
            this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
            this.r.unregisterTransferCallback(i67Var);
            this.r.unregisterControllerCallback(e67Var);
            return;
        }
        l87 l87Var = j87.c().u;
        boolean z = l87Var == null ? false : l87Var.d;
        if (f77Var == null) {
            f77Var = new f77(b87.c, false);
        }
        f77Var.a();
        ArrayList c = f77Var.b.c();
        if (!z) {
            c.remove("android.media.intent.category.LIVE_AUDIO");
        } else if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
            c.add("android.media.intent.category.LIVE_AUDIO");
        }
        kn4 kn4Var = new kn4();
        kn4Var.k(c);
        b87 m = kn4Var.m();
        boolean b = f77Var.b();
        if (m == null) {
            nn6.k("selector must not be null");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBundle("selector", m.a);
        bundle.putBoolean("activeScan", b);
        MediaRouter2 mediaRouter2 = this.r;
        m.a();
        if (m.b.contains(null)) {
            nh3.c();
            build = new RouteDiscoveryPreference.Builder(new ArrayList(), false).build();
        } else {
            boolean z2 = bundle.getBoolean("activeScan");
            ArrayList arrayList = new ArrayList();
            ArrayList c2 = m.c();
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
        b60 b60Var = this.I;
        mediaRouter2.registerRouteCallback(b60Var, mediaRouter2$RouteCallback, build);
        this.r.registerTransferCallback(b60Var, i67Var);
        this.r.registerControllerCallback(b60Var, e67Var);
    }

    public final MediaRoute2Info o(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = this.J;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            MediaRoute2Info e = nn6.e(obj);
            if (TextUtils.equals(e.getId(), str)) {
                return e;
            }
        }
        return null;
    }

    public final void q() {
        ArrayList arrayList = new ArrayList();
        ArraySet arraySet = new ArraySet();
        Iterator<MediaRoute2Info> it = this.r.getRoutes().iterator();
        while (it.hasNext()) {
            MediaRoute2Info e = nn6.e(it.next());
            if (e != null && !arraySet.contains(e) && !e.isSystemRoute()) {
                arraySet.add(e);
                arrayList.add(e);
            }
        }
        if (arrayList.equals(this.J)) {
            return;
        }
        this.J = arrayList;
        ArrayMap arrayMap = this.K;
        arrayMap.clear();
        ArrayList arrayList2 = this.J;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            MediaRoute2Info e2 = nn6.e(obj);
            Bundle extras = e2.getExtras();
            if (extras == null || extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") == null) {
                Log.w("MR2Provider", "Cannot find the original route Id. route=" + e2);
            } else {
                arrayMap.put(e2.getId(), extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.J;
        int size2 = arrayList4.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList4.get(i3);
            i3++;
            MediaRoute2Info e3 = nn6.e(obj2);
            d77 z = s1b.z(e3);
            if (e3 != null) {
                arrayList3.add(z);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (!arrayList3.isEmpty()) {
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                d77 d77Var = (d77) obj3;
                if (d77Var == null) {
                    nn6.k("route must not be null");
                    return;
                } else {
                    if (arrayList5.contains(d77Var)) {
                        nn6.k("route descriptor already added");
                        return;
                    }
                    arrayList5.add(d77Var);
                }
            }
        }
        g(new zv4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        c77 c77Var;
        f67 f67Var = (f67) this.w.get(routingController);
        if (f67Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList i = s1b.i(selectedRoutes);
        int i2 = 0;
        d77 z = s1b.z(nn6.e(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(R.string.mr_dialog_default_group_name);
        d77 d77Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    d77Var = new d77(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (d77Var == null) {
            c77Var = new c77(routingController.getId(), string);
            Bundle bundle2 = c77Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            c77Var = new c77(d77Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = c77Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        c77Var.c.clear();
        c77Var.a(z.b());
        ArrayList arrayList = c77Var.b;
        arrayList.clear();
        if (!i.isEmpty()) {
            int size = i.size();
            while (i2 < size) {
                Object obj = i.get(i2);
                i2++;
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    nn6.k("groupMemberId must not be empty");
                    return;
                } else if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        d77 b = c77Var.b();
        ArrayList i3 = s1b.i(routingController.getSelectableRoutes());
        ArrayList i4 = s1b.i(routingController.getDeselectableRoutes());
        zv4 zv4Var = (zv4) this.n;
        if (zv4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<d77> list = zv4Var.b;
        if (!list.isEmpty()) {
            for (d77 d77Var2 : list) {
                String d = d77Var2.d();
                arrayList2.add(new x77(d77Var2, i.contains(d) ? 3 : 1, i4.contains(d), i3.contains(d), true));
            }
        }
        f67Var.o = b;
        f67Var.l(b, arrayList2);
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
