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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class g77 extends w87 {
    public final b77 H;
    public final b70 I;
    public ArrayList J;
    public final ArrayMap K;
    public final MediaRouter2 r;
    public final sp4 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final f77 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public g77(Context context, sp4 sp4Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new f77(this);
        this.H = new b77(this);
        this.J = new ArrayList();
        this.K = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = sp4Var;
        this.I = new b70(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new e77(this, (byte) 1);
        } else {
            this.x = new e77(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(v87 v87Var) {
        MediaRouter2.RoutingController routingController;
        if ((v87Var instanceof c77) && (routingController = ((c77) v87Var).g) != null) {
            return routingController.getId();
        }
        return null;
    }

    @Override // w87
    public final u87 c(String str) {
        Iterator it = this.w.entrySet().iterator();
        while (it.hasNext()) {
            c77 c77Var = (c77) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, c77Var.f)) {
                return c77Var;
            }
        }
        return null;
    }

    @Override // w87
    public final v87 d(String str) {
        return new d77((String) this.K.get(str), null);
    }

    @Override // w87
    public final v87 e(String str, String str2) {
        String str3 = (String) this.K.get(str);
        for (c77 c77Var : this.w.values()) {
            if (TextUtils.equals(str2, c77Var.p())) {
                return new d77(str3, c77Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new d77(str3, null);
    }

    @Override // w87
    public final void f(b87 b87Var) {
        RouteDiscoveryPreference build;
        String str;
        int i = g97.c == null ? 0 : g97.c().B;
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        b77 b77Var = this.H;
        f77 f77Var = this.y;
        if (i <= 0) {
            this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
            this.r.unregisterTransferCallback(f77Var);
            this.r.unregisterControllerCallback(b77Var);
            return;
        }
        i97 i97Var = g97.c().u;
        boolean z = i97Var == null ? false : i97Var.d;
        if (b87Var == null) {
            b87Var = new b87(y87.c, false);
        }
        b87Var.a();
        ArrayList c = b87Var.b.c();
        if (!z) {
            c.remove("android.media.intent.category.LIVE_AUDIO");
        } else if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
            c.add("android.media.intent.category.LIVE_AUDIO");
        }
        x87 x87Var = new x87();
        x87Var.f(c);
        y87 g = x87Var.g();
        boolean b = b87Var.b();
        if (g == null) {
            to6.k("selector must not be null");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBundle("selector", g.a);
        bundle.putBoolean("activeScan", b);
        MediaRouter2 mediaRouter2 = this.r;
        g.a();
        if (g.b.contains(null)) {
            qi3.c();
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
        b70 b70Var = this.I;
        mediaRouter2.registerRouteCallback(b70Var, mediaRouter2$RouteCallback, build);
        this.r.registerTransferCallback(b70Var, f77Var);
        this.r.registerControllerCallback(b70Var, b77Var);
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
            MediaRoute2Info f = to6.f(obj);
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
            MediaRoute2Info f = to6.f(it.next());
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
            MediaRoute2Info f2 = to6.f(obj);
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
            MediaRoute2Info f3 = to6.f(obj2);
            z77 z = g2b.z(f3);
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
                z77 z77Var = (z77) obj3;
                if (z77Var == null) {
                    to6.k("route must not be null");
                    return;
                } else {
                    if (arrayList5.contains(z77Var)) {
                        to6.k("route descriptor already added");
                        return;
                    }
                    arrayList5.add(z77Var);
                }
            }
        }
        g(new bx4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        y77 y77Var;
        c77 c77Var = (c77) this.w.get(routingController);
        if (c77Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList i = g2b.i(selectedRoutes);
        int i2 = 0;
        z77 z = g2b.z(to6.f(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(R.string.mr_dialog_default_group_name);
        z77 z77Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    z77Var = new z77(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (z77Var == null) {
            y77Var = new y77(routingController.getId(), string);
            Bundle bundle2 = y77Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            y77Var = new y77(z77Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = y77Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        y77Var.c.clear();
        y77Var.a(z.b());
        ArrayList arrayList = y77Var.b;
        arrayList.clear();
        if (!i.isEmpty()) {
            int size = i.size();
            while (i2 < size) {
                Object obj = i.get(i2);
                i2++;
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    to6.k("groupMemberId must not be empty");
                    return;
                } else if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        z77 b = y77Var.b();
        ArrayList i3 = g2b.i(routingController.getSelectableRoutes());
        ArrayList i4 = g2b.i(routingController.getDeselectableRoutes());
        bx4 bx4Var = (bx4) this.n;
        if (bx4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<z77> list = bx4Var.b;
        if (!list.isEmpty()) {
            for (z77 z77Var2 : list) {
                String d = z77Var2.d();
                arrayList2.add(new t87(z77Var2, i.contains(d) ? 3 : 1, i4.contains(d), i3.contains(d), true));
            }
        }
        c77Var.o = b;
        c77Var.l(b, arrayList2);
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
