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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class d07 extends u17 {
    public final yz6 E;
    public final p50 F;
    public ArrayList G;
    public final ArrayMap H;
    public final MediaRouter2 r;
    public final tm4 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final c07 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public d07(Context context, tm4 tm4Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new c07(this);
        this.E = new yz6(this);
        this.G = new ArrayList();
        this.H = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = tm4Var;
        this.F = new p50(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new b07(this, (byte) 1);
        } else {
            this.x = new b07(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(t17 t17Var) {
        MediaRouter2.RoutingController routingController;
        if ((t17Var instanceof zz6) && (routingController = ((zz6) t17Var).g) != null) {
            return routingController.getId();
        }
        return null;
    }

    @Override // u17
    public final s17 c(String str) {
        Iterator it = this.w.entrySet().iterator();
        while (it.hasNext()) {
            zz6 zz6Var = (zz6) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, zz6Var.f)) {
                return zz6Var;
            }
        }
        return null;
    }

    @Override // u17
    public final t17 d(String str) {
        return new a07((String) this.H.get(str), null);
    }

    @Override // u17
    public final t17 e(String str, String str2) {
        String str3 = (String) this.H.get(str);
        for (zz6 zz6Var : this.w.values()) {
            if (TextUtils.equals(str2, zz6Var.p())) {
                return new a07(str3, zz6Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new a07(str3, null);
    }

    @Override // u17
    public final void f(z07 z07Var) {
        RouteDiscoveryPreference build;
        String str;
        int i = d27.c == null ? 0 : d27.c().B;
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        yz6 yz6Var = this.E;
        c07 c07Var = this.y;
        if (i <= 0) {
            this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
            this.r.unregisterTransferCallback(c07Var);
            this.r.unregisterControllerCallback(yz6Var);
            return;
        }
        f27 f27Var = d27.c().u;
        boolean z = f27Var == null ? false : f27Var.d;
        if (z07Var == null) {
            z07Var = new z07(v17.c, false);
        }
        z07Var.a();
        ArrayList c = z07Var.b.c();
        if (!z) {
            c.remove("android.media.intent.category.LIVE_AUDIO");
        } else if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
            c.add("android.media.intent.category.LIVE_AUDIO");
        }
        oj2 oj2Var = new oj2();
        oj2Var.a(c);
        v17 b = oj2Var.b();
        boolean b2 = z07Var.b();
        if (b == null) {
            jh6.j("selector must not be null");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBundle("selector", b.a);
        bundle.putBoolean("activeScan", b2);
        MediaRouter2 mediaRouter2 = this.r;
        b.a();
        if (b.b.contains(null)) {
            ef3.c();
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
        this.r.registerTransferCallback(p50Var, c07Var);
        this.r.registerControllerCallback(p50Var, yz6Var);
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
            MediaRoute2Info f = jh6.f(obj);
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
            MediaRoute2Info f = jh6.f(it.next());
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
            MediaRoute2Info f2 = jh6.f(obj);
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
            MediaRoute2Info f3 = jh6.f(obj2);
            x07 z = ssa.z(f3);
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
                x07 x07Var = (x07) obj3;
                if (x07Var == null) {
                    jh6.j("route must not be null");
                    return;
                } else {
                    if (arrayList5.contains(x07Var)) {
                        jh6.j("route descriptor already added");
                        return;
                    }
                    arrayList5.add(x07Var);
                }
            }
        }
        g(new pr4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        w07 w07Var;
        zz6 zz6Var = (zz6) this.w.get(routingController);
        if (zz6Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList i = ssa.i(selectedRoutes);
        int i2 = 0;
        x07 z = ssa.z(jh6.f(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(R.string.mr_dialog_default_group_name);
        x07 x07Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    x07Var = new x07(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (x07Var == null) {
            w07Var = new w07(routingController.getId(), string);
            Bundle bundle2 = w07Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            w07Var = new w07(x07Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = w07Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        w07Var.c.clear();
        w07Var.a(z.b());
        ArrayList arrayList = w07Var.b;
        arrayList.clear();
        if (!i.isEmpty()) {
            int size = i.size();
            while (i2 < size) {
                Object obj = i.get(i2);
                i2++;
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    jh6.j("groupMemberId must not be empty");
                    return;
                } else if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        x07 b = w07Var.b();
        ArrayList i3 = ssa.i(routingController.getSelectableRoutes());
        ArrayList i4 = ssa.i(routingController.getDeselectableRoutes());
        pr4 pr4Var = (pr4) this.n;
        if (pr4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<x07> list = pr4Var.b;
        if (!list.isEmpty()) {
            for (x07 x07Var2 : list) {
                String d = x07Var2.d();
                arrayList2.add(new r17(x07Var2, i.contains(d) ? 3 : 1, i4.contains(d), i3.contains(d), true));
            }
        }
        zz6Var.o = b;
        zz6Var.l(b, arrayList2);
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
