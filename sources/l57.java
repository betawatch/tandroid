// default package

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.view.KeyEvent;
import j$.util.Objects;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class l57 {
    public static final gka B = new gka(1);
    public static final ypb C = t2i.a(new o60(5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final j57 c;
    public final i57 d;
    public final fm5 e;
    public final Context f;
    public final f77 g;
    public final d67 h;
    public final String i;
    public final kka j;
    public final l47 k;
    public final Handler l;
    public final ul0 m;
    public final e57 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final gj9 r;
    public oq8 s;
    public sq8 t;
    public s94 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final gj9 y;
    public final gj9 z;

    public l57(l47 l47Var, Context context, String str, hq8 hq8Var, gj9 gj9Var, gj9 gj9Var2, gj9 gj9Var3, fm5 fm5Var, Bundle bundle, Bundle bundle2, ul0 ul0Var) {
        tgg.f("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + lbf.a + "]");
        this.k = l47Var;
        this.f = context;
        this.i = str;
        this.y = gj9Var;
        this.z = gj9Var2;
        this.r = gj9Var3;
        this.e = fm5Var;
        this.A = bundle2;
        this.m = ul0Var;
        this.p = true;
        this.q = true;
        f77 f77Var = new f77(this);
        this.g = f77Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = hq8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = oq8.H;
        this.c = new j57(this, B0);
        this.d = new i57(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        d67 d67Var = new d67(this, build, handler, bundle, gj9Var, gj9Var2, h47.f, h47.h, bundle2);
        this.h = d67Var;
        this.j = new kka(Process.myUid(), context.getPackageName(), f77Var, bundle, ((s47) d67Var.p.b).c.b);
        sq8 sq8Var = new sq8(hq8Var);
        this.t = sq8Var;
        lbf.c0(handler, new dn6((Object) this, (Object) sq8Var, (byte) 29));
        this.w = (short) 3000;
        this.n = new e57(this, (byte) 1);
        lbf.c0(handler, new e57(this, (byte) 2));
    }

    public static boolean j(j47 j47Var) {
        return j47Var != null && Objects.equals(j47Var.a.a.a, "com.android.systemui");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(KeyEvent keyEvent, boolean z, boolean z2) {
        ru2 ru2Var;
        l57 l57Var;
        j47 e = this.k.a.e();
        if (e == null) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if ((keyCode == 85 || keyCode == 79) && z) {
            keyCode = 87;
        }
        byte b = 1;
        if (keyCode != 79) {
            if (keyCode == 126) {
                ru2Var = new ru2(this, e, (byte) 9);
            } else if (keyCode != 127) {
                if (keyCode != 272) {
                    if (keyCode != 273) {
                        switch (keyCode) {
                            case ex7.V0 /* 85 */:
                                break;
                            case ex7.W0 /* 86 */:
                                ru2Var = new ru2(this, e, (byte) 6);
                                break;
                            case ex7.X0 /* 87 */:
                                break;
                            case ex7.Y0 /* 88 */:
                                break;
                            case ex7.Z0 /* 89 */:
                                ru2Var = new ru2(this, e, (byte) 5);
                                break;
                            case ex7.a1 /* 90 */:
                                ru2Var = new ru2(this, e, (byte) 4);
                                break;
                            default:
                                return false;
                        }
                    }
                    ru2Var = new ru2(this, e, (byte) 3);
                }
                ru2Var = new ru2(this, e, (byte) 2);
            } else {
                ru2Var = new ru2(this, e, b);
            }
            if (z2) {
                b96 b96Var = new b96(new hja("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", Bundle.EMPTY));
                Handler handler = this.l;
                if (handler.getLooper() != Looper.myLooper()) {
                    l57Var = this;
                    lbf.c0(handler, new f57(l57Var, new mn9(), e, b96Var, (byte) 0));
                    ru2Var.run();
                    l57Var.g.b.q(e);
                    return true;
                }
                b(e, b96Var);
            }
            l57Var = this;
            ru2Var.run();
            l57Var.g.b.q(e);
            return true;
        }
        t();
        ru2Var = this.t.s() ? new ru2(this, e, (byte) 7) : new ru2(this, e, (byte) 8);
        if (z2) {
        }
        l57Var = this;
        ru2Var.run();
        l57Var.g.b.q(e);
        return true;
    }

    public final we6 b(j47 j47Var, b96 b96Var) {
        int i;
        we6 we6Var;
        f77 f77Var = this.g;
        try {
            l01 x = f77Var.b.x(j47Var);
            if (x != null) {
                jia b = x.b(B);
                i = b.n;
                we6Var = b;
            } else {
                if (!g(j47Var)) {
                    return uph.c(new gka(-100));
                }
                i = 0;
                we6Var = uph.c(new gka(0));
            }
            i47 i47Var = j47Var.e;
            if (i47Var != null) {
                hja hjaVar = (hja) b96Var.b;
                Bundle bundle = Bundle.EMPTY;
                i47Var.a(i, hjaVar);
            }
            return we6Var;
        } catch (DeadObjectException unused) {
            f77Var.b.H(j47Var);
            return uph.c(new gka(-100));
        } catch (RemoteException e) {
            tgg.h("MediaSessionImpl", "Exception in " + j47Var, e);
            return uph.c(new gka(-1));
        }
    }

    public final void c(j47 j47Var, k57 k57Var) {
        int i;
        f77 f77Var = this.g;
        try {
            l01 x = f77Var.b.x(j47Var);
            if (x != null) {
                i = x.l();
            } else if (!g(j47Var)) {
                return;
            } else {
                i = 0;
            }
            i47 i47Var = j47Var.e;
            if (i47Var != null) {
                k57Var.c(i47Var, i);
            }
        } catch (DeadObjectException unused) {
            f77Var.b.H(j47Var);
        } catch (RemoteException e) {
            tgg.h("MediaSessionImpl", "Exception in " + j47Var, e);
        }
    }

    public final void d(k57 k57Var) {
        fv5 t = this.g.b.t();
        for (int i = 0; i < t.size(); i++) {
            c((j47) t.get(i), k57Var);
        }
        try {
            k57Var.c(this.h.l, 0);
        } catch (RemoteException e) {
            tgg.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final j47 e() {
        t();
        fv5 t = this.g.b.t();
        for (int i = 0; i < t.size(); i++) {
            j47 j47Var = (j47) t.get(i);
            if (h(j47Var)) {
                return j47Var;
            }
        }
        return null;
    }

    public final void f(dq8 dq8Var) {
        this.c.a(false, false);
        d(new b96(dq8Var, (byte) 11));
        try {
            c90 c90Var = this.h.l;
            ii3 ii3Var = this.s.s;
            c90Var.w();
        } catch (RemoteException e) {
            tgg.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(j47 j47Var) {
        return this.g.b.B(j47Var) || this.h.g.B(j47Var);
    }

    public final boolean h(j47 j47Var) {
        return Objects.equals(j47Var.a.a.a, this.f.getPackageName()) && j47Var.b != 0 && new Bundle(j47Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false);
    }

    public final boolean i() {
        boolean z;
        synchronized (this.a) {
            z = this.v;
        }
        return z;
    }

    public final we6 k(j47 j47Var, gj9 gj9Var) {
        q(j47Var);
        this.e.getClass();
        return fm5.n(gj9Var);
    }

    public final we6 l(j47 j47Var) {
        ija ijaVar;
        dq8 dq8Var;
        fv5 q;
        fv5 fv5Var;
        if (this.x && j(j47Var)) {
            d67 d67Var = this.h;
            d67Var.getClass();
            ija ijaVar2 = ija.b;
            dq8 dq8Var2 = dq8.b;
            ija ijaVar3 = d67Var.z;
            ijaVar3.getClass();
            dq8 dq8Var3 = d67Var.A;
            dq8Var3.getClass();
            if (d67Var.y.isEmpty()) {
                fv5 fv5Var2 = d67Var.x;
                q = fv5Var2 == null ? null : fv5.q(fv5Var2);
                fv5Var = null;
            } else {
                fv5 fv5Var3 = d67Var.y;
                fv5Var = fv5Var3 == null ? null : fv5.q(fv5Var3);
                q = null;
            }
            return uph.c(new h47(ijaVar3, dq8Var3, q, fv5Var, null));
        }
        this.e.getClass();
        Object obj = l47.c;
        l47 l47Var = this.k;
        h47 h47Var = l47Var.b;
        if (h47Var == null) {
            Bundle m = eu2.m("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            ija ijaVar4 = ija.b;
            dq8 dq8Var4 = dq8.b;
            ija ijaVar5 = ija.b;
            ijaVar5.getClass();
            dq8 dq8Var5 = dq8.b;
            dq8Var5.getClass();
            h47 h47Var2 = new h47(ijaVar5, dq8Var5, null, null, m);
            l47Var.b = h47Var2;
            h47Var = h47Var2;
        }
        Bundle bundle = h47Var.e;
        if (bundle == null || !bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            s(j47Var, h47Var);
            return uph.c(h47Var);
        }
        if (j47Var.d) {
            ijaVar = h47.f;
            dq8Var = h47.h;
        } else {
            ijaVar = h47.g;
            dq8Var = h47.i;
        }
        return lbf.m0(uph.c(new h47(ijaVar, dq8Var, null, null, null)), new ao6(this, j47Var, (byte) 6));
    }

    public final uu5 m(j47 j47Var) {
        q(j47Var);
        this.e.getClass();
        return uph.c(new gka(-6));
    }

    public final void n(j47 j47Var) {
        q(j47Var);
        this.e.getClass();
    }

    public final hla o(j47 j47Var, gj9 gj9Var, final int i, final long j) {
        q(j47Var);
        this.e.getClass();
        return lbf.m0(fm5.n(gj9Var), new yy() { // from class: g47
            @Override // yy
            public final we6 apply(Object obj) {
                return uph.c(new k47((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        tgg.f("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + lbf.a + "] [" + v07.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            i57 i57Var = this.d;
            un6 un6Var = i57Var.a;
            if (un6Var != null) {
                i57Var.removeCallbacks(un6Var);
                i57Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                tgg.h("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                lbf.c0(this.l, new un6(this, atomicBoolean, countDownLatch, (byte) 16));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        tgg.h("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final j47 q(j47 j47Var) {
        j47 e;
        return (this.x && j(j47Var) && (e = e()) != null) ? e : j47Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        e57 e57Var = this.n;
        handler.removeCallbacks(e57Var);
        if (!this.q || j <= 0) {
            return;
        }
        if (this.t.g() || this.t.f()) {
            handler.postDelayed(e57Var, j);
        }
    }

    public final void s(j47 j47Var, h47 h47Var) {
        if (h(j47Var)) {
            h47Var.getClass();
            this.x = true;
            fv5 fv5Var = h47Var.d;
            l47 l47Var = this.k;
            if (fv5Var == null) {
                l57 l57Var = l47Var.a;
                l57Var.t();
                fv5Var = l57Var.z;
            }
            boolean isEmpty = fv5Var.isEmpty();
            d67 d67Var = this.h;
            if (isEmpty) {
                fv5 fv5Var2 = h47Var.c;
                if (fv5Var2 == null) {
                    l57 l57Var2 = l47Var.a;
                    l57Var2.t();
                    fv5Var2 = l57Var2.y;
                }
                d67Var.x = fv5Var2;
            } else {
                d67Var.y = fv5Var;
                d67Var.p0();
            }
            ija ijaVar = h47Var.a;
            dq8 dq8Var = h47Var.b;
            byte b = 0;
            boolean z = d67Var.A.a(17) != dq8Var.a(17);
            d67Var.z = ijaVar;
            d67Var.A = dq8Var;
            if (!d67Var.y.isEmpty()) {
                d67Var.p0();
            }
            l57 l57Var3 = d67Var.j;
            if (z) {
                l57Var3.t();
                d67Var.m0(new x57(d67Var, l57Var3.t, b));
            } else {
                l57Var3.t();
                d67Var.q0(l57Var3.t);
            }
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        rfe.b("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
