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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class kw8 extends l97 implements z97 {
    public static final ArrayList M;
    public static final ArrayList N;
    public int H;
    public boolean I;
    public boolean J;
    public final ArrayList K;
    public final ArrayList L;
    public final vb5 r;
    public final MediaRouter s;
    public final y97 w;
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

    public kw8(Context context, vb5 vb5Var) {
        super(context, new lo4((Object) new ComponentName("android", kw8.class.getName()), (byte) 19));
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.r = vb5Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new y97(this);
        this.x = ba7.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(R.string.mr_user_route_category_name), false);
        B();
    }

    public static jw8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof jw8) {
            return (jw8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.J;
        y97 y97Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(y97Var);
        }
        this.J = true;
        mediaRouter.addCallback(this.H, y97Var, (this.I ? 1 : 0) | 2);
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

    public void C(jw8 jw8Var) {
        MediaRouter.UserRouteInfo userRouteInfo = jw8Var.b;
        t97 t97Var = jw8Var.a;
        userRouteInfo.setName(t97Var.d);
        userRouteInfo.setPlaybackType(t97Var.l);
        userRouteInfo.setPlaybackStream(t97Var.m);
        userRouteInfo.setVolume(t97Var.p);
        userRouteInfo.setVolumeMax(t97Var.q);
        userRouteInfo.setVolumeHandling((!t97Var.e() || v97.g()) ? t97Var.o : 0);
        userRouteInfo.setDescription(t97Var.e);
    }

    @Override // z97
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        jw8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override // z97
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        jw8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override // l97
    public final k97 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new hw8(((iw8) this.K.get(p)).a);
        }
        return null;
    }

    @Override // l97
    public final void f(q87 q87Var) {
        boolean z;
        int i = 0;
        if (q87Var != null) {
            q87Var.a();
            ArrayList c = q87Var.b.c();
            int size = c.size();
            int i2 = 0;
            while (i < size) {
                String str = (String) c.get(i);
                i2 = str.equals("android.media.intent.category.LIVE_AUDIO") ? i2 | 1 : str.equals("android.media.intent.category.LIVE_VIDEO") ? i2 | 2 : i2 | TLObject.FLAG_23;
                i++;
            }
            z = q87Var.b();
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
        iw8 iw8Var = new iw8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        n87 n87Var = new n87(format, name2 != null ? name2.toString() : "");
        u(iw8Var, n87Var);
        iw8Var.c = n87Var.b();
        this.K.add(iw8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((iw8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((iw8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(t97 t97Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((jw8) arrayList.get(i)).a == t97Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(iw8 iw8Var) {
        return iw8Var.a.isConnecting();
    }

    public void u(iw8 iw8Var, n87 n87Var) {
        MediaRouter.RouteInfo routeInfo = iw8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            n87Var.a(M);
        }
        if ((supportedTypes & 2) != 0) {
            n87Var.a(N);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = n87Var.a;
        Bundle bundle2 = n87Var.a;
        bundle.putInt("playbackType", playbackType);
        bundle2.putInt("playbackStream", routeInfo.getPlaybackStream());
        bundle2.putInt("volume", routeInfo.getVolume());
        bundle2.putInt("volumeMax", routeInfo.getVolumeMax());
        bundle2.putInt("volumeHandling", routeInfo.getVolumeHandling());
        bundle2.putBoolean("isSystemRoute", (supportedTypes & TLObject.FLAG_23) == 0);
        if (!routeInfo.isEnabled()) {
            bundle2.putBoolean("enabled", false);
        }
        if (t(iw8Var)) {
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

    public final void v(t97 t97Var) {
        l97 c = t97Var.c();
        MediaRouter mediaRouter = this.s;
        if (c == this) {
            int o = o(mediaRouter.getSelectedRoute(8388611));
            if (o < 0 || !((iw8) this.K.get(o)).b.equals(t97Var.b)) {
                return;
            }
            t97Var.l();
            return;
        }
        MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
        jw8 jw8Var = new jw8(t97Var, createUserRoute);
        createUserRoute.setTag(jw8Var);
        createUserRoute.setVolumeCallback(this.x);
        C(jw8Var);
        this.L.add(jw8Var);
        mediaRouter.addUserRoute(createUserRoute);
    }

    public final void w(t97 t97Var) {
        int q;
        if (t97Var.c() == this || (q = q(t97Var)) < 0) {
            return;
        }
        MediaRouter.UserRouteInfo userRouteInfo = ((jw8) this.L.remove(q)).b;
        userRouteInfo.setTag(null);
        userRouteInfo.setVolumeCallback(null);
        try {
            this.s.removeUserRoute(userRouteInfo);
        } catch (IllegalArgumentException e) {
            Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
        }
    }

    public final void x(t97 t97Var) {
        if (t97Var.g()) {
            if (t97Var.c() != this) {
                int q = q(t97Var);
                if (q >= 0) {
                    z(((jw8) this.L.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(t97Var.b);
            if (p >= 0) {
                z(((iw8) this.K.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.K;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            o87 o87Var = ((iw8) arrayList2.get(i)).c;
            if (o87Var == null) {
                wo6.j("route must not be null");
                return;
            } else {
                if (arrayList.contains(o87Var)) {
                    wo6.j("route descriptor already added");
                    return;
                }
                arrayList.add(o87Var);
            }
        }
        g(new dx4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
