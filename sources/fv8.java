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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class fv8 extends q87 implements d97 {
    public static final ArrayList M;
    public static final ArrayList N;
    public int H;
    public boolean I;
    public boolean J;
    public final ArrayList K;
    public final ArrayList L;
    public final ob5 r;
    public final MediaRouter s;
    public final c97 w;
    public final MediaRouter.VolumeCallback x;
    public final MediaRouter.RouteCategory y;

    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addCategory("android.media.intent.category.LIVE_AUDIO");
        ArrayList arrayList = new ArrayList();
        M = arrayList;
        arrayList.add(intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addCategory("android.media.intent.category.LIVE_VIDEO");
        ArrayList arrayList2 = new ArrayList();
        N = arrayList2;
        arrayList2.add(intentFilter2);
    }

    public fv8(Context context, ob5 ob5Var) {
        super(context, new jc5(new ComponentName("android", fv8.class.getName()), (byte) 10));
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.r = ob5Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new c97(this);
        this.x = f97.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(R.string.mr_user_route_category_name), false);
        B();
    }

    public static ev8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof ev8) {
            return (ev8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.J;
        c97 c97Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(c97Var);
        }
        this.J = true;
        mediaRouter.addCallback(this.H, c97Var, (this.I ? 1 : 0) | 2);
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

    public void C(ev8 ev8Var) {
        MediaRouter.UserRouteInfo userRouteInfo = ev8Var.b;
        x87 x87Var = ev8Var.a;
        userRouteInfo.setName(x87Var.d);
        userRouteInfo.setPlaybackType(x87Var.l);
        userRouteInfo.setPlaybackStream(x87Var.m);
        userRouteInfo.setVolume(x87Var.p);
        userRouteInfo.setVolumeMax(x87Var.q);
        userRouteInfo.setVolumeHandling((!x87Var.e() || z87.g()) ? x87Var.o : 0);
        userRouteInfo.setDescription(x87Var.e);
    }

    @Override // d97
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        ev8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override // d97
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        ev8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override // q87
    public final p87 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new cv8(((dv8) this.K.get(p)).a);
        }
        return null;
    }

    @Override // q87
    public final void f(v77 v77Var) {
        boolean z;
        int i = 0;
        if (v77Var != null) {
            v77Var.a();
            ArrayList c = v77Var.b.c();
            int size = c.size();
            int i2 = 0;
            while (i < size) {
                String str = (String) c.get(i);
                i2 = str.equals("android.media.intent.category.LIVE_AUDIO") ? i2 | 1 : str.equals("android.media.intent.category.LIVE_VIDEO") ? i2 | 2 : i2 | TLObject.FLAG_23;
                i++;
            }
            z = v77Var.b();
            i = i2;
        } else {
            z = false;
        }
        if (this.H == i && this.I == z) {
            return;
        }
        this.H = i;
        this.I = z;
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
        dv8 dv8Var = new dv8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        s77 s77Var = new s77(format, name2 != null ? name2.toString() : "");
        u(dv8Var, s77Var);
        dv8Var.c = s77Var.b();
        this.K.add(dv8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((dv8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((dv8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(x87 x87Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((ev8) arrayList.get(i)).a == x87Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(dv8 dv8Var) {
        return dv8Var.a.isConnecting();
    }

    public void u(dv8 dv8Var, s77 s77Var) {
        MediaRouter.RouteInfo routeInfo = dv8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            s77Var.a(M);
        }
        if ((supportedTypes & 2) != 0) {
            s77Var.a(N);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = s77Var.a;
        Bundle bundle2 = s77Var.a;
        bundle.putInt("playbackType", playbackType);
        bundle2.putInt("playbackStream", routeInfo.getPlaybackStream());
        bundle2.putInt("volume", routeInfo.getVolume());
        bundle2.putInt("volumeMax", routeInfo.getVolumeMax());
        bundle2.putInt("volumeHandling", routeInfo.getVolumeHandling());
        bundle2.putBoolean("isSystemRoute", (supportedTypes & TLObject.FLAG_23) == 0);
        if (!routeInfo.isEnabled()) {
            bundle2.putBoolean("enabled", false);
        }
        if (t(dv8Var)) {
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

    public final void v(x87 x87Var) {
        q87 c = x87Var.c();
        MediaRouter mediaRouter = this.s;
        if (c == this) {
            int o = o(mediaRouter.getSelectedRoute(8388611));
            if (o < 0 || !((dv8) this.K.get(o)).b.equals(x87Var.b)) {
                return;
            }
            x87Var.l();
            return;
        }
        MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
        ev8 ev8Var = new ev8(x87Var, createUserRoute);
        createUserRoute.setTag(ev8Var);
        createUserRoute.setVolumeCallback(this.x);
        C(ev8Var);
        this.L.add(ev8Var);
        mediaRouter.addUserRoute(createUserRoute);
    }

    public final void w(x87 x87Var) {
        int q;
        if (x87Var.c() == this || (q = q(x87Var)) < 0) {
            return;
        }
        MediaRouter.UserRouteInfo userRouteInfo = ((ev8) this.L.remove(q)).b;
        userRouteInfo.setTag(null);
        userRouteInfo.setVolumeCallback(null);
        try {
            this.s.removeUserRoute(userRouteInfo);
        } catch (IllegalArgumentException e) {
            Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
        }
    }

    public final void x(x87 x87Var) {
        if (x87Var.g()) {
            if (x87Var.c() != this) {
                int q = q(x87Var);
                if (q >= 0) {
                    z(((ev8) this.L.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(x87Var.b);
            if (p >= 0) {
                z(((dv8) this.K.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.K;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            t77 t77Var = ((dv8) arrayList2.get(i)).c;
            if (t77Var == null) {
                no6.j("route must not be null");
                return;
            } else {
                if (arrayList.contains(t77Var)) {
                    no6.j("route descriptor already added");
                    return;
                }
                arrayList.add(t77Var);
            }
        }
        g(new ww4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
