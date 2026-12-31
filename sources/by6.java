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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class by6 extends qz6 {
    public final wx6 H;
    public final f60 I;
    public ArrayList J;
    public final ArrayMap K;
    public final MediaRouter2 r;
    public final ej4 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final ay6 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public by6(Context context, ej4 ej4Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new ay6(this);
        this.H = new wx6(this);
        this.J = new ArrayList();
        this.K = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = ej4Var;
        this.I = new f60(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new zx6(this, (byte) 1);
        } else {
            this.x = new zx6(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(pz6 pz6Var) {
        MediaRouter2.RoutingController routingController;
        if ((pz6Var instanceof xx6) && (routingController = ((xx6) pz6Var).g) != null) {
            return routingController.getId();
        }
        return null;
    }

    @Override // qz6
    public final oz6 c(String str) {
        Iterator it = this.w.entrySet().iterator();
        while (it.hasNext()) {
            xx6 xx6Var = (xx6) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, xx6Var.f)) {
                return xx6Var;
            }
        }
        return null;
    }

    @Override // qz6
    public final pz6 d(String str) {
        return new yx6((String) this.K.get(str), null);
    }

    @Override // qz6
    public final pz6 e(String str, String str2) {
        String str3 = (String) this.K.get(str);
        for (xx6 xx6Var : this.w.values()) {
            if (TextUtils.equals(str2, xx6Var.p())) {
                return new yx6(str3, xx6Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new yx6(str3, null);
    }

    @Override // qz6
    public final void f(vy6 vy6Var) {
        RouteDiscoveryPreference build;
        String str;
        int i = zz6.c == null ? 0 : zz6.c().B;
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        wx6 wx6Var = this.H;
        ay6 ay6Var = this.y;
        if (i <= 0) {
            this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
            this.r.unregisterTransferCallback(ay6Var);
            this.r.unregisterControllerCallback(wx6Var);
            return;
        }
        b07 b07Var = zz6.c().u;
        boolean z = b07Var == null ? false : b07Var.d;
        if (vy6Var == null) {
            vy6Var = new vy6(rz6.c, false);
        }
        vy6Var.a();
        ArrayList c = vy6Var.b.c();
        if (!z) {
            c.remove("android.media.intent.category.LIVE_AUDIO");
        } else if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
            c.add("android.media.intent.category.LIVE_AUDIO");
        }
        wc4 wc4Var = new wc4();
        wc4Var.a(c);
        rz6 b = wc4Var.b();
        boolean b2 = vy6Var.b();
        if (b == null) {
            qf6.j("selector must not be null");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBundle("selector", b.a);
        bundle.putBoolean("activeScan", b2);
        MediaRouter2 mediaRouter2 = this.r;
        b.a();
        if (b.b.contains(null)) {
            yd3.c();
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
        f60 f60Var = this.I;
        mediaRouter2.registerRouteCallback(f60Var, mediaRouter2$RouteCallback, build);
        this.r.registerTransferCallback(f60Var, ay6Var);
        this.r.registerControllerCallback(f60Var, wx6Var);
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
            MediaRoute2Info f = qf6.f(obj);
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
            MediaRoute2Info f = qf6.f(it.next());
            if (f != null && !arraySet.contains(f) && !f.isSystemRoute()) {
                arraySet.add(f);
                arrayList.add(f);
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
            MediaRoute2Info f2 = qf6.f(obj);
            Bundle extras = f2.getExtras();
            if (extras == null || extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") == null) {
                Log.w("MR2Provider", "Cannot find the original route Id. route=" + f2);
            } else {
                arrayMap.put(f2.getId(), extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.J;
        int size2 = arrayList4.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList4.get(i3);
            i3++;
            MediaRoute2Info f3 = qf6.f(obj2);
            ty6 z = bna.z(f3);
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
                ty6 ty6Var = (ty6) obj3;
                if (ty6Var == null) {
                    qf6.j("route must not be null");
                    return;
                } else {
                    if (arrayList5.contains(ty6Var)) {
                        qf6.j("route descriptor already added");
                        return;
                    }
                    arrayList5.add(ty6Var);
                }
            }
        }
        g(new lq4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        sy6 sy6Var;
        xx6 xx6Var = (xx6) this.w.get(routingController);
        if (xx6Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList i = bna.i(selectedRoutes);
        int i2 = 0;
        ty6 z = bna.z(qf6.f(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(R.string.mr_dialog_default_group_name);
        ty6 ty6Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    ty6Var = new ty6(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (ty6Var == null) {
            sy6Var = new sy6(routingController.getId(), string);
            Bundle bundle2 = sy6Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            sy6Var = new sy6(ty6Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = sy6Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        sy6Var.c.clear();
        sy6Var.a(z.b());
        ArrayList arrayList = sy6Var.b;
        arrayList.clear();
        if (!i.isEmpty()) {
            int size = i.size();
            while (i2 < size) {
                Object obj = i.get(i2);
                i2++;
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    qf6.j("groupMemberId must not be empty");
                    return;
                } else if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        ty6 b = sy6Var.b();
        ArrayList i3 = bna.i(routingController.getSelectableRoutes());
        ArrayList i4 = bna.i(routingController.getDeselectableRoutes());
        lq4 lq4Var = (lq4) this.n;
        if (lq4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<ty6> list = lq4Var.b;
        if (!list.isEmpty()) {
            for (ty6 ty6Var2 : list) {
                String d = ty6Var2.d();
                arrayList2.add(new nz6(ty6Var2, i.contains(d) ? 3 : 1, i4.contains(d), i3.contains(d), true));
            }
        }
        xx6Var.o = b;
        xx6Var.l(b, arrayList2);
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
