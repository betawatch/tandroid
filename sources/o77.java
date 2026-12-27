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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class o77 extends e97 {
    public final j77 H;
    public final z60 I;
    public ArrayList J;
    public final ArrayMap K;
    public final MediaRouter2 r;
    public final zo4 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final n77 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public o77(Context context, zo4 zo4Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new n77(this);
        this.H = new j77(this);
        this.J = new ArrayList();
        this.K = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = zo4Var;
        this.I = new z60(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new m77(this, (byte) 1);
        } else {
            this.x = new m77(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(d97 d97Var) {
        MediaRouter2.RoutingController routingController;
        if ((d97Var instanceof k77) && (routingController = ((k77) d97Var).g) != null) {
            return routingController.getId();
        }
        return null;
    }

    @Override // e97
    public final c97 c(String str) {
        Iterator it = this.w.entrySet().iterator();
        while (it.hasNext()) {
            k77 k77Var = (k77) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, k77Var.f)) {
                return k77Var;
            }
        }
        return null;
    }

    @Override // e97
    public final d97 d(String str) {
        return new l77((String) this.K.get(str), null);
    }

    @Override // e97
    public final d97 e(String str, String str2) {
        String str3 = (String) this.K.get(str);
        for (k77 k77Var : this.w.values()) {
            if (TextUtils.equals(str2, k77Var.p())) {
                return new l77(str3, k77Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new l77(str3, null);
    }

    @Override // e97
    public final void f(j87 j87Var) {
        RouteDiscoveryPreference build;
        String str;
        int i = n97.c == null ? 0 : n97.c().B;
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        j77 j77Var = this.H;
        n77 n77Var = this.y;
        if (i <= 0) {
            this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
            this.r.unregisterTransferCallback(n77Var);
            this.r.unregisterControllerCallback(j77Var);
            return;
        }
        p97 p97Var = n97.c().u;
        boolean z = p97Var == null ? false : p97Var.d;
        if (j87Var == null) {
            j87Var = new j87(f97.c, false);
        }
        j87Var.a();
        ArrayList c = j87Var.b.c();
        if (!z) {
            c.remove("android.media.intent.category.LIVE_AUDIO");
        } else if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
            c.add("android.media.intent.category.LIVE_AUDIO");
        }
        ys4 ys4Var = new ys4();
        ys4Var.f(c);
        f97 g = ys4Var.g();
        boolean b = j87Var.b();
        if (g == null) {
            po6.j("selector must not be null");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBundle("selector", g.a);
        bundle.putBoolean("activeScan", b);
        MediaRouter2 mediaRouter2 = this.r;
        g.a();
        if (g.b.contains(null)) {
            ji3.c();
            build = new RouteDiscoveryPreference.Builder(new ArrayList(), false).build();
        } else {
            boolean z2 = bundle.getBoolean("activeScan");
            ArrayList arrayList = new ArrayList();
            ArrayList c2 = g.c();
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
        z60 z60Var = this.I;
        mediaRouter2.registerRouteCallback(z60Var, mediaRouter2$RouteCallback, build);
        this.r.registerTransferCallback(z60Var, n77Var);
        this.r.registerControllerCallback(z60Var, j77Var);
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
            MediaRoute2Info f = po6.f(obj);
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
            MediaRoute2Info f = po6.f(it.next());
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
            MediaRoute2Info f2 = po6.f(obj);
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
            MediaRoute2Info f3 = po6.f(obj2);
            h87 z = y2b.z(f3);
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
                h87 h87Var = (h87) obj3;
                if (h87Var == null) {
                    po6.j("route must not be null");
                    return;
                } else {
                    if (arrayList5.contains(h87Var)) {
                        po6.j("route descriptor already added");
                        return;
                    }
                    arrayList5.add(h87Var);
                }
            }
        }
        g(new xw4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        g87 g87Var;
        k77 k77Var = (k77) this.w.get(routingController);
        if (k77Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList i = y2b.i(selectedRoutes);
        int i2 = 0;
        h87 z = y2b.z(po6.f(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(R.string.mr_dialog_default_group_name);
        h87 h87Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    h87Var = new h87(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (h87Var == null) {
            g87Var = new g87(routingController.getId(), string);
            Bundle bundle2 = g87Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            g87Var = new g87(h87Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = g87Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        g87Var.c.clear();
        g87Var.a(z.b());
        ArrayList arrayList = g87Var.b;
        arrayList.clear();
        if (!i.isEmpty()) {
            int size = i.size();
            while (i2 < size) {
                Object obj = i.get(i2);
                i2++;
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    po6.j("groupMemberId must not be empty");
                    return;
                } else if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        h87 b = g87Var.b();
        ArrayList i3 = y2b.i(routingController.getSelectableRoutes());
        ArrayList i4 = y2b.i(routingController.getDeselectableRoutes());
        xw4 xw4Var = (xw4) this.n;
        if (xw4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<h87> list = xw4Var.b;
        if (!list.isEmpty()) {
            for (h87 h87Var2 : list) {
                String d = h87Var2.d();
                arrayList2.add(new b97(h87Var2, i.contains(d) ? 3 : 1, i4.contains(d), i3.contains(d), true));
            }
        }
        k77Var.o = b;
        k77Var.l(b, arrayList2);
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
