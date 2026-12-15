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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class ho8 extends i27 implements v27 {
    public static final ArrayList J;
    public static final ArrayList K;
    public int E;
    public boolean F;
    public boolean G;
    public final ArrayList H;
    public final ArrayList I;
    public final y55 r;
    public final MediaRouter s;
    public final u27 w;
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

    public ho8(Context context, y55 y55Var) {
        super(context, new yl4((Object) new ComponentName("android", ho8.class.getName()), (byte) 18));
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.r = y55Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new u27(this);
        this.x = x27.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(R.string.mr_user_route_category_name), false);
        B();
    }

    public static go8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof go8) {
            return (go8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.G;
        u27 u27Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(u27Var);
        }
        this.G = true;
        mediaRouter.addCallback(this.E, u27Var, (this.F ? 1 : 0) | 2);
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

    public void C(go8 go8Var) {
        MediaRouter.UserRouteInfo userRouteInfo = go8Var.b;
        p27 p27Var = go8Var.a;
        userRouteInfo.setName(p27Var.d);
        userRouteInfo.setPlaybackType(p27Var.l);
        userRouteInfo.setPlaybackStream(p27Var.m);
        userRouteInfo.setVolume(p27Var.p);
        userRouteInfo.setVolumeMax(p27Var.q);
        userRouteInfo.setVolumeHandling((!p27Var.e() || r27.g()) ? p27Var.o : 0);
        userRouteInfo.setDescription(p27Var.e);
    }

    @Override // v27
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        go8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override // v27
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        go8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override // i27
    public final h27 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new eo8(((fo8) this.H.get(p)).a);
        }
        return null;
    }

    @Override // i27
    public final void f(n17 n17Var) {
        boolean z;
        int i = 0;
        if (n17Var != null) {
            n17Var.a();
            ArrayList c = n17Var.b.c();
            int size = c.size();
            int i2 = 0;
            while (i < size) {
                String str = (String) c.get(i);
                i2 = str.equals("android.media.intent.category.LIVE_AUDIO") ? i2 | 1 : str.equals("android.media.intent.category.LIVE_VIDEO") ? i2 | 2 : i2 | TLObject.FLAG_23;
                i++;
            }
            z = n17Var.b();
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
        fo8 fo8Var = new fo8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        k17 k17Var = new k17(format, name2 != null ? name2.toString() : "");
        u(fo8Var, k17Var);
        fo8Var.c = k17Var.b();
        this.H.add(fo8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((fo8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((fo8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(p27 p27Var) {
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((go8) arrayList.get(i)).a == p27Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(fo8 fo8Var) {
        return fo8Var.a.isConnecting();
    }

    public void u(fo8 fo8Var, k17 k17Var) {
        MediaRouter.RouteInfo routeInfo = fo8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            k17Var.a(J);
        }
        if ((supportedTypes & 2) != 0) {
            k17Var.a(K);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = k17Var.a;
        Bundle bundle2 = k17Var.a;
        bundle.putInt("playbackType", playbackType);
        bundle2.putInt("playbackStream", routeInfo.getPlaybackStream());
        bundle2.putInt("volume", routeInfo.getVolume());
        bundle2.putInt("volumeMax", routeInfo.getVolumeMax());
        bundle2.putInt("volumeHandling", routeInfo.getVolumeHandling());
        bundle2.putBoolean("isSystemRoute", (supportedTypes & TLObject.FLAG_23) == 0);
        if (!routeInfo.isEnabled()) {
            bundle2.putBoolean("enabled", false);
        }
        if (t(fo8Var)) {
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

    public final void v(p27 p27Var) {
        i27 c = p27Var.c();
        MediaRouter mediaRouter = this.s;
        if (c == this) {
            int o = o(mediaRouter.getSelectedRoute(8388611));
            if (o < 0 || !((fo8) this.H.get(o)).b.equals(p27Var.b)) {
                return;
            }
            p27Var.l();
            return;
        }
        MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
        go8 go8Var = new go8(p27Var, createUserRoute);
        createUserRoute.setTag(go8Var);
        createUserRoute.setVolumeCallback(this.x);
        C(go8Var);
        this.I.add(go8Var);
        mediaRouter.addUserRoute(createUserRoute);
    }

    public final void w(p27 p27Var) {
        int q;
        if (p27Var.c() == this || (q = q(p27Var)) < 0) {
            return;
        }
        MediaRouter.UserRouteInfo userRouteInfo = ((go8) this.I.remove(q)).b;
        userRouteInfo.setTag(null);
        userRouteInfo.setVolumeCallback(null);
        try {
            this.s.removeUserRoute(userRouteInfo);
        } catch (IllegalArgumentException e) {
            Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
        }
    }

    public final void x(p27 p27Var) {
        if (p27Var.g()) {
            if (p27Var.c() != this) {
                int q = q(p27Var);
                if (q >= 0) {
                    z(((go8) this.I.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(p27Var.b);
            if (p >= 0) {
                z(((fo8) this.H.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.H;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            l17 l17Var = ((fo8) arrayList2.get(i)).c;
            if (l17Var == null) {
                ji6.j("route must not be null");
                return;
            } else {
                if (arrayList.contains(l17Var)) {
                    ji6.j("route descriptor already added");
                    return;
                }
                arrayList.add(l17Var);
            }
        }
        g(new ds4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
