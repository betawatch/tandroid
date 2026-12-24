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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class u17 extends l37 {
    public final p17 E;
    public final q50 F;
    public ArrayList G;
    public final ArrayMap H;
    public final MediaRouter2 r;
    public final en4 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final t17 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public u17(Context context, en4 en4Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new t17(this);
        this.E = new p17(this);
        this.G = new ArrayList();
        this.H = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = en4Var;
        this.F = new q50(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new s17(this, (byte) 1);
        } else {
            this.x = new s17(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(k37 k37Var) {
        MediaRouter2.RoutingController routingController;
        if ((k37Var instanceof q17) && (routingController = ((q17) k37Var).g) != null) {
            return routingController.getId();
        }
        return null;
    }

    @Override // l37
    public final j37 c(String str) {
        Iterator it = this.w.entrySet().iterator();
        while (it.hasNext()) {
            q17 q17Var = (q17) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, q17Var.f)) {
                return q17Var;
            }
        }
        return null;
    }

    @Override // l37
    public final k37 d(String str) {
        return new r17((String) this.H.get(str), null);
    }

    @Override // l37
    public final k37 e(String str, String str2) {
        String str3 = (String) this.H.get(str);
        for (q17 q17Var : this.w.values()) {
            if (TextUtils.equals(str2, q17Var.p())) {
                return new r17(str3, q17Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new r17(str3, null);
    }

    @Override // l37
    public final void f(q27 q27Var) {
        RouteDiscoveryPreference build;
        String str;
        int i = u37.c == null ? 0 : u37.c().B;
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        p17 p17Var = this.E;
        t17 t17Var = this.y;
        if (i <= 0) {
            this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
            this.r.unregisterTransferCallback(t17Var);
            this.r.unregisterControllerCallback(p17Var);
            return;
        }
        w37 w37Var = u37.c().u;
        boolean z = w37Var == null ? false : w37Var.d;
        if (q27Var == null) {
            q27Var = new q27(m37.c, false);
        }
        q27Var.a();
        ArrayList c = q27Var.b.c();
        if (!z) {
            c.remove("android.media.intent.category.LIVE_AUDIO");
        } else if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
            c.add("android.media.intent.category.LIVE_AUDIO");
        }
        ak2 ak2Var = new ak2();
        ak2Var.a(c);
        m37 b = ak2Var.b();
        boolean b2 = q27Var.b();
        if (b == null) {
            vi6.i("selector must not be null");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBundle("selector", b.a);
        bundle.putBoolean("activeScan", b2);
        MediaRouter2 mediaRouter2 = this.r;
        b.a();
        if (b.b.contains(null)) {
            mf3.c();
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
        q50 q50Var = this.F;
        mediaRouter2.registerRouteCallback(q50Var, mediaRouter2$RouteCallback, build);
        this.r.registerTransferCallback(q50Var, t17Var);
        this.r.registerControllerCallback(q50Var, p17Var);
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
            MediaRoute2Info f = vi6.f(obj);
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
            MediaRoute2Info f = vi6.f(it.next());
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
            MediaRoute2Info f2 = vi6.f(obj);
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
            MediaRoute2Info f3 = vi6.f(obj2);
            o27 z = qva.z(f3);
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
                o27 o27Var = (o27) obj3;
                if (o27Var == null) {
                    vi6.i("route must not be null");
                    return;
                } else {
                    if (arrayList5.contains(o27Var)) {
                        vi6.i("route descriptor already added");
                        return;
                    }
                    arrayList5.add(o27Var);
                }
            }
        }
        g(new ds4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        n27 n27Var;
        q17 q17Var = (q17) this.w.get(routingController);
        if (q17Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList i = qva.i(selectedRoutes);
        int i2 = 0;
        o27 z = qva.z(vi6.f(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(R.string.mr_dialog_default_group_name);
        o27 o27Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    o27Var = new o27(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (o27Var == null) {
            n27Var = new n27(routingController.getId(), string);
            Bundle bundle2 = n27Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            n27Var = new n27(o27Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = n27Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        n27Var.c.clear();
        n27Var.a(z.b());
        ArrayList arrayList = n27Var.b;
        arrayList.clear();
        if (!i.isEmpty()) {
            int size = i.size();
            while (i2 < size) {
                Object obj = i.get(i2);
                i2++;
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    vi6.i("groupMemberId must not be empty");
                    return;
                } else if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        o27 b = n27Var.b();
        ArrayList i3 = qva.i(routingController.getSelectableRoutes());
        ArrayList i4 = qva.i(routingController.getDeselectableRoutes());
        ds4 ds4Var = (ds4) this.n;
        if (ds4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<o27> list = ds4Var.b;
        if (!list.isEmpty()) {
            for (o27 o27Var2 : list) {
                String d = o27Var2.d();
                arrayList2.add(new i37(o27Var2, i.contains(d) ? 3 : 1, i4.contains(d), i3.contains(d), true));
            }
        }
        q17Var.o = b;
        q17Var.l(b, arrayList2);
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
