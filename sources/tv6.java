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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tv6 extends ix6 {
    public final ov6 H;
    public final e60 I;
    public ArrayList J;
    public final ArrayMap K;
    public final MediaRouter2 r;
    public final se3 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final sv6 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public tv6(Context context, se3 se3Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new sv6(this);
        this.H = new ov6(this);
        this.J = new ArrayList();
        this.K = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = se3Var;
        this.I = new e60(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new rv6(this, (byte) 1);
        } else {
            this.x = new rv6(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(hx6 hx6Var) {
        MediaRouter2.RoutingController routingController;
        if ((hx6Var instanceof pv6) && (routingController = ((pv6) hx6Var).g) != null) {
            return routingController.getId();
        }
        return null;
    }

    @Override // ix6
    public final gx6 c(String str) {
        Iterator it = this.w.entrySet().iterator();
        while (it.hasNext()) {
            pv6 pv6Var = (pv6) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, pv6Var.f)) {
                return pv6Var;
            }
        }
        return null;
    }

    @Override // ix6
    public final hx6 d(String str) {
        return new qv6((String) this.K.get(str), null);
    }

    @Override // ix6
    public final hx6 e(String str, String str2) {
        String str3 = (String) this.K.get(str);
        for (pv6 pv6Var : this.w.values()) {
            if (TextUtils.equals(str2, pv6Var.p())) {
                return new qv6(str3, pv6Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new qv6(str3, null);
    }

    @Override // ix6
    public final void f(nw6 nw6Var) {
        RouteDiscoveryPreference build;
        String str;
        int i = sx6.c == null ? 0 : sx6.c().B;
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        ov6 ov6Var = this.H;
        sv6 sv6Var = this.y;
        if (i <= 0) {
            this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
            this.r.unregisterTransferCallback(sv6Var);
            this.r.unregisterControllerCallback(ov6Var);
            return;
        }
        ux6 ux6Var = sx6.c().u;
        boolean z = ux6Var == null ? false : ux6Var.d;
        if (nw6Var == null) {
            nw6Var = new nw6(kx6.c, false);
        }
        nw6Var.a();
        ArrayList c = nw6Var.b.c();
        if (!z) {
            c.remove("android.media.intent.category.LIVE_AUDIO");
        } else if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
            c.add("android.media.intent.category.LIVE_AUDIO");
        }
        jx6 jx6Var = new jx6();
        jx6Var.a(c);
        kx6 b = jx6Var.b();
        boolean b2 = nw6Var.b();
        if (b == null) {
            ld6.l("selector must not be null");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBundle("selector", b.a);
        bundle.putBoolean("activeScan", b2);
        MediaRouter2 mediaRouter2 = this.r;
        b.a();
        if (b.b.contains(null)) {
            uc3.c();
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
        e60 e60Var = this.I;
        mediaRouter2.registerRouteCallback(e60Var, mediaRouter2$RouteCallback, build);
        this.r.registerTransferCallback(e60Var, sv6Var);
        this.r.registerControllerCallback(e60Var, ov6Var);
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
            MediaRoute2Info f = ld6.f(obj);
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
            MediaRoute2Info f = ld6.f(it.next());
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
            MediaRoute2Info f2 = ld6.f(obj);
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
            MediaRoute2Info f3 = ld6.f(obj2);
            lw6 z = fia.z(f3);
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
                lw6 lw6Var = (lw6) obj3;
                if (lw6Var == null) {
                    ld6.l("route must not be null");
                    return;
                } else {
                    if (arrayList5.contains(lw6Var)) {
                        ld6.l("route descriptor already added");
                        return;
                    }
                    arrayList5.add(lw6Var);
                }
            }
        }
        g(new ro4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        kw6 kw6Var;
        pv6 pv6Var = (pv6) this.w.get(routingController);
        if (pv6Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList i = fia.i(selectedRoutes);
        int i2 = 0;
        lw6 z = fia.z(ld6.f(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(R.string.mr_dialog_default_group_name);
        lw6 lw6Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    lw6Var = new lw6(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (lw6Var == null) {
            kw6Var = new kw6(routingController.getId(), string);
            Bundle bundle2 = kw6Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            kw6Var = new kw6(lw6Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = kw6Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        kw6Var.c.clear();
        kw6Var.a(z.b());
        ArrayList arrayList = kw6Var.b;
        arrayList.clear();
        if (!i.isEmpty()) {
            int size = i.size();
            while (i2 < size) {
                Object obj = i.get(i2);
                i2++;
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    ld6.l("groupMemberId must not be empty");
                    return;
                } else if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        lw6 b = kw6Var.b();
        ArrayList i3 = fia.i(routingController.getSelectableRoutes());
        ArrayList i4 = fia.i(routingController.getDeselectableRoutes());
        ro4 ro4Var = (ro4) this.n;
        if (ro4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<lw6> list = ro4Var.b;
        if (!list.isEmpty()) {
            for (lw6 lw6Var2 : list) {
                String d = lw6Var2.d();
                arrayList2.add(new fx6(lw6Var2, i.contains(d) ? 3 : 1, i4.contains(d), i3.contains(d), true));
            }
        }
        pv6Var.o = b;
        pv6Var.l(b, arrayList2);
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
