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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class pk8 extends xz6 implements l07 {
    public static final ArrayList J;
    public static final ArrayList K;
    public int E;
    public boolean F;
    public boolean G;
    public final ArrayList H;
    public final ArrayList I;
    public final j35 r;
    public final MediaRouter s;
    public final k07 w;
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

    public pk8(Context context, j35 j35Var) {
        super(context, new fj4((Object) new ComponentName("android", pk8.class.getName()), (byte) 17));
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.r = j35Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new k07(this);
        this.x = n07.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(R.string.mr_user_route_category_name), false);
        B();
    }

    public static ok8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof ok8) {
            return (ok8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.G;
        k07 k07Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(k07Var);
        }
        this.G = true;
        mediaRouter.addCallback(this.E, k07Var, (this.F ? 1 : 0) | 2);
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

    public void C(ok8 ok8Var) {
        MediaRouter.UserRouteInfo userRouteInfo = ok8Var.b;
        f07 f07Var = ok8Var.a;
        userRouteInfo.setName(f07Var.d);
        userRouteInfo.setPlaybackType(f07Var.l);
        userRouteInfo.setPlaybackStream(f07Var.m);
        userRouteInfo.setVolume(f07Var.p);
        userRouteInfo.setVolumeMax(f07Var.q);
        userRouteInfo.setVolumeHandling((!f07Var.e() || h07.g()) ? f07Var.o : 0);
        userRouteInfo.setDescription(f07Var.e);
    }

    @Override // l07
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        ok8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override // l07
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        ok8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override // xz6
    public final wz6 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new mk8(((nk8) this.H.get(p)).a);
        }
        return null;
    }

    @Override // xz6
    public final void f(cz6 cz6Var) {
        boolean z;
        int i = 0;
        if (cz6Var != null) {
            cz6Var.a();
            ArrayList c = cz6Var.b.c();
            int size = c.size();
            int i2 = 0;
            while (i < size) {
                String str = (String) c.get(i);
                i2 = str.equals("android.media.intent.category.LIVE_AUDIO") ? i2 | 1 : str.equals("android.media.intent.category.LIVE_VIDEO") ? i2 | 2 : i2 | TLObject.FLAG_23;
                i++;
            }
            z = cz6Var.b();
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
        nk8 nk8Var = new nk8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        zy6 zy6Var = new zy6(format, name2 != null ? name2.toString() : "");
        u(nk8Var, zy6Var);
        nk8Var.c = zy6Var.b();
        this.H.add(nk8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((nk8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((nk8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(f07 f07Var) {
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((ok8) arrayList.get(i)).a == f07Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(nk8 nk8Var) {
        return nk8Var.a.isConnecting();
    }

    public void u(nk8 nk8Var, zy6 zy6Var) {
        MediaRouter.RouteInfo routeInfo = nk8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            zy6Var.a(J);
        }
        if ((supportedTypes & 2) != 0) {
            zy6Var.a(K);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = zy6Var.a;
        Bundle bundle2 = zy6Var.a;
        bundle.putInt("playbackType", playbackType);
        bundle2.putInt("playbackStream", routeInfo.getPlaybackStream());
        bundle2.putInt("volume", routeInfo.getVolume());
        bundle2.putInt("volumeMax", routeInfo.getVolumeMax());
        bundle2.putInt("volumeHandling", routeInfo.getVolumeHandling());
        bundle2.putBoolean("isSystemRoute", (supportedTypes & TLObject.FLAG_23) == 0);
        if (!routeInfo.isEnabled()) {
            bundle2.putBoolean("enabled", false);
        }
        if (t(nk8Var)) {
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

    public final void v(f07 f07Var) {
        xz6 c = f07Var.c();
        MediaRouter mediaRouter = this.s;
        if (c == this) {
            int o = o(mediaRouter.getSelectedRoute(8388611));
            if (o < 0 || !((nk8) this.H.get(o)).b.equals(f07Var.b)) {
                return;
            }
            f07Var.l();
            return;
        }
        MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
        ok8 ok8Var = new ok8(f07Var, createUserRoute);
        createUserRoute.setTag(ok8Var);
        createUserRoute.setVolumeCallback(this.x);
        C(ok8Var);
        this.I.add(ok8Var);
        mediaRouter.addUserRoute(createUserRoute);
    }

    public final void w(f07 f07Var) {
        int q;
        if (f07Var.c() == this || (q = q(f07Var)) < 0) {
            return;
        }
        MediaRouter.UserRouteInfo userRouteInfo = ((ok8) this.I.remove(q)).b;
        userRouteInfo.setTag(null);
        userRouteInfo.setVolumeCallback(null);
        try {
            this.s.removeUserRoute(userRouteInfo);
        } catch (IllegalArgumentException e) {
            Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
        }
    }

    public final void x(f07 f07Var) {
        if (f07Var.g()) {
            if (f07Var.c() != this) {
                int q = q(f07Var);
                if (q >= 0) {
                    z(((ok8) this.I.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(f07Var.b);
            if (p >= 0) {
                z(((nk8) this.H.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.H;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            az6 az6Var = ((nk8) arrayList2.get(i)).c;
            if (az6Var == null) {
                nf6.i("route must not be null");
                return;
            } else {
                if (arrayList.contains(az6Var)) {
                    nf6.i("route descriptor already added");
                    return;
                }
                arrayList.add(az6Var);
            }
        }
        g(new xq4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
