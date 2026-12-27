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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class a77 extends q87 {
    public final v67 H;
    public final z60 I;
    public ArrayList J;
    public final ArrayMap K;
    public final MediaRouter2 r;
    public final yo4 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final z67 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public a77(Context context, yo4 yo4Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new z67(this);
        this.H = new v67(this);
        this.J = new ArrayList();
        this.K = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = yo4Var;
        this.I = new z60(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new y67(this, (byte) 1);
        } else {
            this.x = new y67(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(p87 p87Var) {
        MediaRouter2.RoutingController routingController;
        if ((p87Var instanceof w67) && (routingController = ((w67) p87Var).g) != null) {
            return routingController.getId();
        }
        return null;
    }

    @Override // q87
    public final o87 c(String str) {
        Iterator it = this.w.entrySet().iterator();
        while (it.hasNext()) {
            w67 w67Var = (w67) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, w67Var.f)) {
                return w67Var;
            }
        }
        return null;
    }

    @Override // q87
    public final p87 d(String str) {
        return new x67((String) this.K.get(str), null);
    }

    @Override // q87
    public final p87 e(String str, String str2) {
        String str3 = (String) this.K.get(str);
        for (w67 w67Var : this.w.values()) {
            if (TextUtils.equals(str2, w67Var.p())) {
                return new x67(str3, w67Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new x67(str3, null);
    }

    @Override // q87
    public final void f(v77 v77Var) {
        RouteDiscoveryPreference build;
        String str;
        int i = z87.c == null ? 0 : z87.c().B;
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        v67 v67Var = this.H;
        z67 z67Var = this.y;
        if (i <= 0) {
            this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
            this.r.unregisterTransferCallback(z67Var);
            this.r.unregisterControllerCallback(v67Var);
            return;
        }
        b97 b97Var = z87.c().u;
        boolean z = b97Var == null ? false : b97Var.d;
        if (v77Var == null) {
            v77Var = new v77(r87.c, false);
        }
        v77Var.a();
        ArrayList c = v77Var.b.c();
        if (!z) {
            c.remove("android.media.intent.category.LIVE_AUDIO");
        } else if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
            c.add("android.media.intent.category.LIVE_AUDIO");
        }
        xs4 xs4Var = new xs4();
        xs4Var.f(c);
        r87 g = xs4Var.g();
        boolean b = v77Var.b();
        if (g == null) {
            no6.j("selector must not be null");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBundle("selector", g.a);
        bundle.putBoolean("activeScan", b);
        MediaRouter2 mediaRouter2 = this.r;
        g.a();
        if (g.b.contains(null)) {
            ii3.c();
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
        this.r.registerTransferCallback(z60Var, z67Var);
        this.r.registerControllerCallback(z60Var, v67Var);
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
            MediaRoute2Info f = no6.f(obj);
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
            MediaRoute2Info f = no6.f(it.next());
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
            MediaRoute2Info f2 = no6.f(obj);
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
            MediaRoute2Info f3 = no6.f(obj2);
            t77 z = z1b.z(f3);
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
                t77 t77Var = (t77) obj3;
                if (t77Var == null) {
                    no6.j("route must not be null");
                    return;
                } else {
                    if (arrayList5.contains(t77Var)) {
                        no6.j("route descriptor already added");
                        return;
                    }
                    arrayList5.add(t77Var);
                }
            }
        }
        g(new ww4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        s77 s77Var;
        w67 w67Var = (w67) this.w.get(routingController);
        if (w67Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList i = z1b.i(selectedRoutes);
        int i2 = 0;
        t77 z = z1b.z(no6.f(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(R.string.mr_dialog_default_group_name);
        t77 t77Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    t77Var = new t77(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (t77Var == null) {
            s77Var = new s77(routingController.getId(), string);
            Bundle bundle2 = s77Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            s77Var = new s77(t77Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = s77Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        s77Var.c.clear();
        s77Var.a(z.b());
        ArrayList arrayList = s77Var.b;
        arrayList.clear();
        if (!i.isEmpty()) {
            int size = i.size();
            while (i2 < size) {
                Object obj = i.get(i2);
                i2++;
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    no6.j("groupMemberId must not be empty");
                    return;
                } else if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        t77 b = s77Var.b();
        ArrayList i3 = z1b.i(routingController.getSelectableRoutes());
        ArrayList i4 = z1b.i(routingController.getDeselectableRoutes());
        ww4 ww4Var = (ww4) this.n;
        if (ww4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<t77> list = ww4Var.b;
        if (!list.isEmpty()) {
            for (t77 t77Var2 : list) {
                String d = t77Var2.d();
                arrayList2.add(new n87(t77Var2, i.contains(d) ? 3 : 1, i4.contains(d), i3.contains(d), true));
            }
        }
        w67Var.o = b;
        w67Var.l(b, arrayList2);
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
