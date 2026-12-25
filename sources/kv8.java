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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class kv8 extends w87 implements k97 {
    public static final ArrayList M;
    public static final ArrayList N;
    public int H;
    public boolean I;
    public boolean J;
    public final ArrayList K;
    public final ArrayList L;
    public final sb5 r;
    public final MediaRouter s;
    public final j97 w;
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

    public kv8(Context context, sb5 sb5Var) {
        super(context, new jo4((Object) new ComponentName("android", kv8.class.getName()), (byte) 19));
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.r = sb5Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new j97(this);
        this.x = m97.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(R.string.mr_user_route_category_name), false);
        B();
    }

    public static jv8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof jv8) {
            return (jv8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.J;
        j97 j97Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(j97Var);
        }
        this.J = true;
        mediaRouter.addCallback(this.H, j97Var, (this.I ? 1 : 0) | 2);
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

    public void C(jv8 jv8Var) {
        MediaRouter.UserRouteInfo userRouteInfo = jv8Var.b;
        e97 e97Var = jv8Var.a;
        userRouteInfo.setName(e97Var.d);
        userRouteInfo.setPlaybackType(e97Var.l);
        userRouteInfo.setPlaybackStream(e97Var.m);
        userRouteInfo.setVolume(e97Var.p);
        userRouteInfo.setVolumeMax(e97Var.q);
        userRouteInfo.setVolumeHandling((!e97Var.e() || g97.g()) ? e97Var.o : 0);
        userRouteInfo.setDescription(e97Var.e);
    }

    @Override // k97
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        jv8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override // k97
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        jv8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override // w87
    public final v87 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new hv8(((iv8) this.K.get(p)).a);
        }
        return null;
    }

    @Override // w87
    public final void f(b87 b87Var) {
        boolean z;
        int i = 0;
        if (b87Var != null) {
            b87Var.a();
            ArrayList c = b87Var.b.c();
            int size = c.size();
            int i2 = 0;
            while (i < size) {
                String str = (String) c.get(i);
                i2 = str.equals("android.media.intent.category.LIVE_AUDIO") ? i2 | 1 : str.equals("android.media.intent.category.LIVE_VIDEO") ? i2 | 2 : i2 | TLObject.FLAG_23;
                i++;
            }
            z = b87Var.b();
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
        iv8 iv8Var = new iv8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        y77 y77Var = new y77(format, name2 != null ? name2.toString() : "");
        u(iv8Var, y77Var);
        iv8Var.c = y77Var.b();
        this.K.add(iv8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((iv8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((iv8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(e97 e97Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((jv8) arrayList.get(i)).a == e97Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(iv8 iv8Var) {
        return iv8Var.a.isConnecting();
    }

    public void u(iv8 iv8Var, y77 y77Var) {
        MediaRouter.RouteInfo routeInfo = iv8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            y77Var.a(M);
        }
        if ((supportedTypes & 2) != 0) {
            y77Var.a(N);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = y77Var.a;
        Bundle bundle2 = y77Var.a;
        bundle.putInt("playbackType", playbackType);
        bundle2.putInt("playbackStream", routeInfo.getPlaybackStream());
        bundle2.putInt("volume", routeInfo.getVolume());
        bundle2.putInt("volumeMax", routeInfo.getVolumeMax());
        bundle2.putInt("volumeHandling", routeInfo.getVolumeHandling());
        bundle2.putBoolean("isSystemRoute", (supportedTypes & TLObject.FLAG_23) == 0);
        if (!routeInfo.isEnabled()) {
            bundle2.putBoolean("enabled", false);
        }
        if (t(iv8Var)) {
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

    public final void v(e97 e97Var) {
        w87 c = e97Var.c();
        MediaRouter mediaRouter = this.s;
        if (c == this) {
            int o = o(mediaRouter.getSelectedRoute(8388611));
            if (o < 0 || !((iv8) this.K.get(o)).b.equals(e97Var.b)) {
                return;
            }
            e97Var.l();
            return;
        }
        MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
        jv8 jv8Var = new jv8(e97Var, createUserRoute);
        createUserRoute.setTag(jv8Var);
        createUserRoute.setVolumeCallback(this.x);
        C(jv8Var);
        this.L.add(jv8Var);
        mediaRouter.addUserRoute(createUserRoute);
    }

    public final void w(e97 e97Var) {
        int q;
        if (e97Var.c() == this || (q = q(e97Var)) < 0) {
            return;
        }
        MediaRouter.UserRouteInfo userRouteInfo = ((jv8) this.L.remove(q)).b;
        userRouteInfo.setTag(null);
        userRouteInfo.setVolumeCallback(null);
        try {
            this.s.removeUserRoute(userRouteInfo);
        } catch (IllegalArgumentException e) {
            Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
        }
    }

    public final void x(e97 e97Var) {
        if (e97Var.g()) {
            if (e97Var.c() != this) {
                int q = q(e97Var);
                if (q >= 0) {
                    z(((jv8) this.L.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(e97Var.b);
            if (p >= 0) {
                z(((iv8) this.K.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.K;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            z77 z77Var = ((iv8) arrayList2.get(i)).c;
            if (z77Var == null) {
                to6.k("route must not be null");
                return;
            } else {
                if (arrayList.contains(z77Var)) {
                    to6.k("route descriptor already added");
                    return;
                }
                arrayList.add(z77Var);
            }
        }
        g(new bx4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
