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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class rz6 extends i17 {
    public final mz6 E;
    public final p50 F;
    public ArrayList G;
    public final ArrayMap H;
    public final MediaRouter2 r;
    public final w64 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final qz6 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public rz6(Context context, w64 w64Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new qz6(this);
        this.E = new mz6(this);
        this.G = new ArrayList();
        this.H = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = w64Var;
        this.F = new p50(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new pz6(this, (byte) 1);
        } else {
            this.x = new pz6(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(h17 h17Var) {
        MediaRouter2.RoutingController routingController;
        if ((h17Var instanceof nz6) && (routingController = ((nz6) h17Var).g) != null) {
            return routingController.getId();
        }
        return null;
    }

    @Override // i17
    public final g17 c(String str) {
        Iterator it = this.w.entrySet().iterator();
        while (it.hasNext()) {
            nz6 nz6Var = (nz6) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, nz6Var.f)) {
                return nz6Var;
            }
        }
        return null;
    }

    @Override // i17
    public final h17 d(String str) {
        return new oz6((String) this.H.get(str), null);
    }

    @Override // i17
    public final h17 e(String str, String str2) {
        String str3 = (String) this.H.get(str);
        for (nz6 nz6Var : this.w.values()) {
            if (TextUtils.equals(str2, nz6Var.p())) {
                return new oz6(str3, nz6Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new oz6(str3, null);
    }

    @Override // i17
    public final void f(n07 n07Var) {
        RouteDiscoveryPreference build;
        String str;
        int i = r17.c == null ? 0 : r17.c().B;
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        mz6 mz6Var = this.E;
        qz6 qz6Var = this.y;
        if (i <= 0) {
            this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
            this.r.unregisterTransferCallback(qz6Var);
            this.r.unregisterControllerCallback(mz6Var);
            return;
        }
        t17 t17Var = r17.c().u;
        boolean z = t17Var == null ? false : t17Var.d;
        if (n07Var == null) {
            n07Var = new n07(j17.c, false);
        }
        n07Var.a();
        ArrayList c = n07Var.b.c();
        if (!z) {
            c.remove("android.media.intent.category.LIVE_AUDIO");
        } else if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
            c.add("android.media.intent.category.LIVE_AUDIO");
        }
        oj2 oj2Var = new oj2();
        oj2Var.a(c);
        j17 b = oj2Var.b();
        boolean b2 = n07Var.b();
        if (b == null) {
            ih6.i("selector must not be null");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBundle("selector", b.a);
        bundle.putBoolean("activeScan", b2);
        MediaRouter2 mediaRouter2 = this.r;
        b.a();
        if (b.b.contains(null)) {
            cf3.c();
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
        p50 p50Var = this.F;
        mediaRouter2.registerRouteCallback(p50Var, mediaRouter2$RouteCallback, build);
        this.r.registerTransferCallback(p50Var, qz6Var);
        this.r.registerControllerCallback(p50Var, mz6Var);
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
            MediaRoute2Info f = ih6.f(obj);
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
            MediaRoute2Info f = ih6.f(it.next());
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
            MediaRoute2Info f2 = ih6.f(obj);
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
            MediaRoute2Info f3 = ih6.f(obj2);
            l07 z = ksa.z(f3);
            if (f3 != null) {
                arrayList3.add(z);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (!arrayList3.isEmpty()) {
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                l07 l07Var = (l07) obj3;
                if (l07Var == null) {
                    ih6.i("route must not be null");
                    return;
                } else {
                    if (arrayList5.contains(l07Var)) {
                        ih6.i("route descriptor already added");
                        return;
                    }
                    arrayList5.add(l07Var);
                }
            }
        }
        g(new nr4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        k07 k07Var;
        nz6 nz6Var = (nz6) this.w.get(routingController);
        if (nz6Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList i = ksa.i(selectedRoutes);
        int i2 = 0;
        l07 z = ksa.z(ih6.f(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(R.string.mr_dialog_default_group_name);
        l07 l07Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    l07Var = new l07(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (l07Var == null) {
            k07Var = new k07(routingController.getId(), string);
            Bundle bundle2 = k07Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            k07Var = new k07(l07Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = k07Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        k07Var.c.clear();
        k07Var.a(z.b());
        ArrayList arrayList = k07Var.b;
        arrayList.clear();
        if (!i.isEmpty()) {
            int size = i.size();
            while (i2 < size) {
                Object obj = i.get(i2);
                i2++;
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    ih6.i("groupMemberId must not be empty");
                    return;
                } else if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        l07 b = k07Var.b();
        ArrayList i3 = ksa.i(routingController.getSelectableRoutes());
        ArrayList i4 = ksa.i(routingController.getDeselectableRoutes());
        nr4 nr4Var = (nr4) this.n;
        if (nr4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<l07> list = nr4Var.b;
        if (!list.isEmpty()) {
            for (l07 l07Var2 : list) {
                String d = l07Var2.d();
                arrayList2.add(new f17(l07Var2, i.contains(d) ? 3 : 1, i4.contains(d), i3.contains(d), true));
            }
        }
        nz6Var.o = b;
        nz6Var.l(b, arrayList2);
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
