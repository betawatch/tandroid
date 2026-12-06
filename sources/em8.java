// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.media.MediaRouter;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class em8 extends p07 implements d17 {
    public static final ArrayList J;
    public static final ArrayList K;
    public int E;
    public boolean F;
    public boolean G;
    public final ArrayList H;
    public final ArrayList I;
    public final z35 r;
    public final MediaRouter s;
    public final c17 w;
    public final MediaRouter.VolumeCallback x;
    public final MediaRouter.RouteCategory y;

    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addCategory("android.media.intent.category.LIVE_AUDIO");
        ArrayList arrayList = new ArrayList();
        J = arrayList;
        arrayList.add(intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addCategory("android.media.intent.category.LIVE_VIDEO");
        ArrayList arrayList2 = new ArrayList();
        K = arrayList2;
        arrayList2.add(intentFilter2);
    }

    public em8(Context context, z35 z35Var) {
        super(context, new xu4((Object) new ComponentName("android", em8.class.getName()), (byte) 14));
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.r = z35Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new c17(this);
        this.x = f17.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(R.string.mr_user_route_category_name), false);
        B();
    }

    public static dm8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof dm8) {
            return (dm8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.G;
        c17 c17Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(c17Var);
        }
        this.G = true;
        mediaRouter.addCallback(this.E, c17Var, (this.F ? 1 : 0) | 2);
    }

    public final void B() {
        A();
        MediaRouter mediaRouter = this.s;
        int routeCount = mediaRouter.getRouteCount();
        ArrayList arrayList = new ArrayList(routeCount);
        boolean z = false;
        for (int i = 0; i < routeCount; i++) {
            arrayList.add(mediaRouter.getRouteAt(i));
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            z |= n((MediaRouter.RouteInfo) obj);
        }
        if (z) {
            y();
        }
    }

    public void C(dm8 dm8Var) {
        MediaRouter.UserRouteInfo userRouteInfo = dm8Var.b;
        x07 x07Var = dm8Var.a;
        userRouteInfo.setName(x07Var.d);
        userRouteInfo.setPlaybackType(x07Var.l);
        userRouteInfo.setPlaybackStream(x07Var.m);
        userRouteInfo.setVolume(x07Var.p);
        userRouteInfo.setVolumeMax(x07Var.q);
        userRouteInfo.setVolumeHandling((!x07Var.e() || z07.g()) ? x07Var.o : 0);
        userRouteInfo.setDescription(x07Var.e);
    }

    @Override // d17
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        dm8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override // d17
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        dm8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override // p07
    public final o07 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new bm8(((cm8) this.H.get(p)).a);
        }
        return null;
    }

    @Override // p07
    public final void f(uz6 uz6Var) {
        boolean z;
        int i = 0;
        if (uz6Var != null) {
            uz6Var.a();
            ArrayList c = uz6Var.b.c();
            int size = c.size();
            int i2 = 0;
            while (i < size) {
                String str = (String) c.get(i);
                i2 = str.equals("android.media.intent.category.LIVE_AUDIO") ? i2 | 1 : str.equals("android.media.intent.category.LIVE_VIDEO") ? i2 | 2 : i2 | TLObject.FLAG_23;
                i++;
            }
            z = uz6Var.b();
            i = i2;
        } else {
            z = false;
        }
        if (this.E == i && this.F == z) {
            return;
        }
        this.E = i;
        this.F = z;
        B();
    }

    public final boolean n(MediaRouter.RouteInfo routeInfo) {
        String format;
        String str;
        if (s(routeInfo) != null || o(routeInfo) >= 0) {
            return false;
        }
        MediaRouter.RouteInfo r = r();
        Context context = this.a;
        if (r == routeInfo) {
            format = "DEFAULT_ROUTE";
        } else {
            Locale locale = Locale.US;
            CharSequence name = routeInfo.getName(context);
            format = String.format(locale, "ROUTE_%08x", Integer.valueOf((name != null ? name.toString() : "").hashCode()));
        }
        if (p(format) >= 0) {
            int i = 2;
            while (true) {
                Locale locale2 = Locale.US;
                str = format + "_" + i;
                if (p(str) < 0) {
                    break;
                }
                i++;
            }
            format = str;
        }
        cm8 cm8Var = new cm8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        rz6 rz6Var = new rz6(format, name2 != null ? name2.toString() : "");
        u(cm8Var, rz6Var);
        cm8Var.c = rz6Var.b();
        this.H.add(cm8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((cm8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((cm8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(x07 x07Var) {
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((dm8) arrayList.get(i)).a == x07Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(cm8 cm8Var) {
        return cm8Var.a.isConnecting();
    }

    public void u(cm8 cm8Var, rz6 rz6Var) {
        MediaRouter.RouteInfo routeInfo = cm8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            rz6Var.a(J);
        }
        if ((supportedTypes & 2) != 0) {
            rz6Var.a(K);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = rz6Var.a;
        Bundle bundle2 = rz6Var.a;
        bundle.putInt("playbackType", playbackType);
        bundle2.putInt("playbackStream", routeInfo.getPlaybackStream());
        bundle2.putInt("volume", routeInfo.getVolume());
        bundle2.putInt("volumeMax", routeInfo.getVolumeMax());
        bundle2.putInt("volumeHandling", routeInfo.getVolumeHandling());
        bundle2.putBoolean("isSystemRoute", (supportedTypes & TLObject.FLAG_23) == 0);
        if (!routeInfo.isEnabled()) {
            bundle2.putBoolean("enabled", false);
        }
        if (t(cm8Var)) {
            bundle2.putInt("connectionState", 1);
        }
        Display presentationDisplay = routeInfo.getPresentationDisplay();
        if (presentationDisplay != null) {
            bundle2.putInt("presentationDisplayId", presentationDisplay.getDisplayId());
        }
        CharSequence description = routeInfo.getDescription();
        if (description != null) {
            bundle2.putString("status", description.toString());
        }
    }

    public final void v(x07 x07Var) {
        p07 c = x07Var.c();
        MediaRouter mediaRouter = this.s;
        if (c == this) {
            int o = o(mediaRouter.getSelectedRoute(8388611));
            if (o < 0 || !((cm8) this.H.get(o)).b.equals(x07Var.b)) {
                return;
            }
            x07Var.l();
            return;
        }
        MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
        dm8 dm8Var = new dm8(x07Var, createUserRoute);
        createUserRoute.setTag(dm8Var);
        createUserRoute.setVolumeCallback(this.x);
        C(dm8Var);
        this.I.add(dm8Var);
        mediaRouter.addUserRoute(createUserRoute);
    }

    public final void w(x07 x07Var) {
        int q;
        if (x07Var.c() == this || (q = q(x07Var)) < 0) {
            return;
        }
        MediaRouter.UserRouteInfo userRouteInfo = ((dm8) this.I.remove(q)).b;
        userRouteInfo.setTag(null);
        userRouteInfo.setVolumeCallback(null);
        try {
            this.s.removeUserRoute(userRouteInfo);
        } catch (IllegalArgumentException e) {
            Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
        }
    }

    public final void x(x07 x07Var) {
        if (x07Var.g()) {
            if (x07Var.c() != this) {
                int q = q(x07Var);
                if (q >= 0) {
                    z(((dm8) this.I.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(x07Var.b);
            if (p >= 0) {
                z(((cm8) this.H.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.H;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            sz6 sz6Var = ((cm8) arrayList2.get(i)).c;
            if (sz6Var == null) {
                eg6.i("route must not be null");
                return;
            } else {
                if (arrayList.contains(sz6Var)) {
                    eg6.i("route descriptor already added");
                    return;
                }
                arrayList.add(sz6Var);
            }
        }
        g(new jr4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
