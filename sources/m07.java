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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class m07 extends c27 {
    public final h07 E;
    public final q50 F;
    public ArrayList G;
    public final ArrayMap H;
    public final MediaRouter2 r;
    public final pd3 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final l07 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public m07(Context context, pd3 pd3Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new l07(this);
        this.E = new h07(this);
        this.G = new ArrayList();
        this.H = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = pd3Var;
        this.F = new q50(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new k07(this, (byte) 1);
        } else {
            this.x = new k07(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(b27 b27Var) {
        MediaRouter2.RoutingController routingController;
        if ((b27Var instanceof i07) && (routingController = ((i07) b27Var).g) != null) {
            return routingController.getId();
        }
        return null;
    }

    @Override // c27
    public final a27 c(String str) {
        Iterator it = this.w.entrySet().iterator();
        while (it.hasNext()) {
            i07 i07Var = (i07) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, i07Var.f)) {
                return i07Var;
            }
        }
        return null;
    }

    @Override // c27
    public final b27 d(String str) {
        return new j07((String) this.H.get(str), null);
    }

    @Override // c27
    public final b27 e(String str, String str2) {
        String str3 = (String) this.H.get(str);
        for (i07 i07Var : this.w.values()) {
            if (TextUtils.equals(str2, i07Var.p())) {
                return new j07(str3, i07Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new j07(str3, null);
    }

    @Override // c27
    public final void f(h17 h17Var) {
        RouteDiscoveryPreference build;
        String str;
        int i = l27.c == null ? 0 : l27.c().B;
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        h07 h07Var = this.E;
        l07 l07Var = this.y;
        if (i <= 0) {
            this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
            this.r.unregisterTransferCallback(l07Var);
            this.r.unregisterControllerCallback(h07Var);
            return;
        }
        n27 n27Var = l27.c().u;
        boolean z = n27Var == null ? false : n27Var.d;
        if (h17Var == null) {
            h17Var = new h17(d27.c, false);
        }
        h17Var.a();
        ArrayList c = h17Var.b.c();
        if (!z) {
            c.remove("android.media.intent.category.LIVE_AUDIO");
        } else if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
            c.add("android.media.intent.category.LIVE_AUDIO");
        }
        ak2 ak2Var = new ak2();
        ak2Var.a(c);
        d27 b = ak2Var.b();
        boolean b2 = h17Var.b();
        if (b == null) {
            ei6.j("selector must not be null");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBundle("selector", b.a);
        bundle.putBoolean("activeScan", b2);
        MediaRouter2 mediaRouter2 = this.r;
        b.a();
        if (b.b.contains(null)) {
            pf3.c();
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
        this.r.registerTransferCallback(q50Var, l07Var);
        this.r.registerControllerCallback(q50Var, h07Var);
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
            MediaRoute2Info g = ei6.g(obj);
            if (TextUtils.equals(g.getId(), str)) {
                return g;
            }
        }
        return null;
    }

    public final void q() {
        ArrayList arrayList = new ArrayList();
        ArraySet arraySet = new ArraySet();
        Iterator<MediaRoute2Info> it = this.r.getRoutes().iterator();
        while (it.hasNext()) {
            MediaRoute2Info g = ei6.g(it.next());
            if (g != null && !arraySet.contains(g) && !g.isSystemRoute()) {
                arraySet.add(g);
                arrayList.add(g);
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
            MediaRoute2Info g2 = ei6.g(obj);
            Bundle extras = g2.getExtras();
            if (extras == null || extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") == null) {
                Log.w("MR2Provider", "Cannot find the original route Id. route=" + g2);
            } else {
                arrayMap.put(g2.getId(), extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.G;
        int size2 = arrayList4.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList4.get(i3);
            i3++;
            MediaRoute2Info g3 = ei6.g(obj2);
            f17 z = tta.z(g3);
            if (g3 != null) {
                arrayList3.add(z);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (!arrayList3.isEmpty()) {
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                f17 f17Var = (f17) obj3;
                if (f17Var == null) {
                    ei6.j("route must not be null");
                    return;
                } else {
                    if (arrayList5.contains(f17Var)) {
                        ei6.j("route descriptor already added");
                        return;
                    }
                    arrayList5.add(f17Var);
                }
            }
        }
        g(new as4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        e17 e17Var;
        i07 i07Var = (i07) this.w.get(routingController);
        if (i07Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList i = tta.i(selectedRoutes);
        int i2 = 0;
        f17 z = tta.z(ei6.g(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(R.string.mr_dialog_default_group_name);
        f17 f17Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    f17Var = new f17(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (f17Var == null) {
            e17Var = new e17(routingController.getId(), string);
            Bundle bundle2 = e17Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            e17Var = new e17(f17Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = e17Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        e17Var.c.clear();
        e17Var.a(z.b());
        ArrayList arrayList = e17Var.b;
        arrayList.clear();
        if (!i.isEmpty()) {
            int size = i.size();
            while (i2 < size) {
                Object obj = i.get(i2);
                i2++;
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    ei6.j("groupMemberId must not be empty");
                    return;
                } else if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        f17 b = e17Var.b();
        ArrayList i3 = tta.i(routingController.getSelectableRoutes());
        ArrayList i4 = tta.i(routingController.getDeselectableRoutes());
        as4 as4Var = (as4) this.n;
        if (as4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<f17> list = as4Var.b;
        if (!list.isEmpty()) {
            for (f17 f17Var2 : list) {
                String d = f17Var2.d();
                arrayList2.add(new z17(f17Var2, i.contains(d) ? 3 : 1, i4.contains(d), i3.contains(d), true));
            }
        }
        i07Var.o = b;
        i07Var.l(b, arrayList2);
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
