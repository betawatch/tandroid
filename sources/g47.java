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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class g47 {
    public static final pja B = new pja(1);
    public static final tpb C = bbf.a(new u50((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final e47 c;
    public final d47 d;
    public final wuf e;
    public final Context f;
    public final z57 g;
    public final x47 h;
    public final String i;
    public final tja j;
    public final f37 k;
    public final Handler l;
    public final il0 m;
    public final z37 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final li9 r;
    public hp8 s;
    public lp8 t;
    public su6 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final li9 y;
    public final li9 z;

    public g47(f37 f37Var, Context context, String str, ap8 ap8Var, li9 li9Var, li9 li9Var2, li9 li9Var3, wuf wufVar, Bundle bundle, Bundle bundle2, il0 il0Var) {
        nqd.e("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + smc.a + "]");
        this.k = f37Var;
        this.f = context;
        this.i = str;
        this.y = li9Var;
        this.z = li9Var2;
        this.r = li9Var3;
        this.e = wufVar;
        this.A = bundle2;
        this.m = il0Var;
        this.p = true;
        this.q = true;
        z57 z57Var = new z57(this);
        this.g = z57Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = ap8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = hp8.H;
        this.c = new e47(this, B0);
        this.d = new d47(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        x47 x47Var = new x47(this, build, handler, bundle, li9Var, li9Var2, b37.f, b37.h, bundle2);
        this.h = x47Var;
        this.j = new tja(Process.myUid(), context.getPackageName(), z57Var, bundle, ((n37) x47Var.p.b).c.b);
        lp8 lp8Var = new lp8(ap8Var);
        this.t = lp8Var;
        smc.X(handler, new qo6((Object) this, (Object) lp8Var, (byte) 16));
        this.w = (short) 3000;
        this.n = new z37(this, (byte) 1);
        smc.X(handler, new z37(this, (byte) 2));
    }

    public static boolean j(d37 d37Var) {
        return d37Var != null && Objects.equals(d37Var.a.a.a, "com.android.systemui");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(KeyEvent keyEvent, boolean z, boolean z2) {
        hv2 hv2Var;
        g47 g47Var;
        d37 e = this.k.a.e();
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
                hv2Var = new hv2(this, e, (byte) 9);
            } else if (keyCode != 127) {
                if (keyCode != 272) {
                    if (keyCode != 273) {
                        switch (keyCode) {
                            case uv7.V0 /* 85 */:
                                break;
                            case uv7.W0 /* 86 */:
                                hv2Var = new hv2(this, e, (byte) 6);
                                break;
                            case uv7.X0 /* 87 */:
                                break;
                            case uv7.Y0 /* 88 */:
                                break;
                            case uv7.Z0 /* 89 */:
                                hv2Var = new hv2(this, e, (byte) 5);
                                break;
                            case uv7.a1 /* 90 */:
                                hv2Var = new hv2(this, e, (byte) 4);
                                break;
                            default:
                                return false;
                        }
                    }
                    hv2Var = new hv2(this, e, (byte) 3);
                }
                hv2Var = new hv2(this, e, (byte) 2);
            } else {
                hv2Var = new hv2(this, e, b);
            }
            if (z2) {
                ws6 ws6Var = new ws6(new pia("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", Bundle.EMPTY));
                Handler handler = this.l;
                if (handler.getLooper() != Looper.myLooper()) {
                    g47Var = this;
                    smc.X(handler, new a47(g47Var, new pm9(), e, ws6Var, (byte) 0));
                    hv2Var.run();
                    g47Var.g.b.F(e);
                    return true;
                }
                b(e, ws6Var);
            }
            g47Var = this;
            hv2Var.run();
            g47Var.g.b.F(e);
            return true;
        }
        t();
        hv2Var = this.t.s() ? new hv2(this, e, (byte) 7) : new hv2(this, e, (byte) 8);
        if (z2) {
        }
        g47Var = this;
        hv2Var.run();
        g47Var.g.b.F(e);
        return true;
    }

    public final qe6 b(d37 d37Var, ws6 ws6Var) {
        int i;
        qe6 qe6Var;
        z57 z57Var = this.g;
        try {
            e01 Q = z57Var.b.Q(d37Var);
            if (Q != null) {
                mha a = Q.a(B);
                i = a.n;
                qe6Var = a;
            } else {
                if (!g(d37Var)) {
                    return rye.c(new pja(-100));
                }
                i = 0;
                qe6Var = rye.c(new pja(0));
            }
            c37 c37Var = d37Var.e;
            if (c37Var != null) {
                pia piaVar = (pia) ws6Var.b;
                Bundle bundle = Bundle.EMPTY;
                c37Var.a(i, piaVar);
            }
            return qe6Var;
        } catch (DeadObjectException unused) {
            z57Var.b.g0(d37Var);
            return rye.c(new pja(-100));
        } catch (RemoteException e) {
            nqd.g("MediaSessionImpl", "Exception in " + d37Var, e);
            return rye.c(new pja(-1));
        }
    }

    public final void c(d37 d37Var, f47 f47Var) {
        int i;
        z57 z57Var = this.g;
        try {
            e01 Q = z57Var.b.Q(d37Var);
            if (Q != null) {
                i = Q.d();
            } else if (!g(d37Var)) {
                return;
            } else {
                i = 0;
            }
            c37 c37Var = d37Var.e;
            if (c37Var != null) {
                f47Var.d(c37Var, i);
            }
        } catch (DeadObjectException unused) {
            z57Var.b.g0(d37Var);
        } catch (RemoteException e) {
            nqd.g("MediaSessionImpl", "Exception in " + d37Var, e);
        }
    }

    public final void d(f47 f47Var) {
        bv5 L = this.g.b.L();
        for (int i = 0; i < L.size(); i++) {
            c((d37) L.get(i), f47Var);
        }
        try {
            f47Var.d(this.h.l, 0);
        } catch (RemoteException e) {
            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final d37 e() {
        t();
        bv5 L = this.g.b.L();
        for (int i = 0; i < L.size(); i++) {
            d37 d37Var = (d37) L.get(i);
            if (h(d37Var)) {
                return d37Var;
            }
        }
        return null;
    }

    public final void f(wo8 wo8Var) {
        this.c.a(false, false);
        d(new ws6(wo8Var, (byte) 4));
        try {
            j80 j80Var = this.h.l;
            rh3 rh3Var = this.s.s;
            j80Var.n();
        } catch (RemoteException e) {
            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(d37 d37Var) {
        return this.g.b.X(d37Var) || this.h.g.X(d37Var);
    }

    public final boolean h(d37 d37Var) {
        return Objects.equals(d37Var.a.a.a, this.f.getPackageName()) && d37Var.b != 0 && new Bundle(d37Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false);
    }

    public final boolean i() {
        boolean z;
        synchronized (this.a) {
            z = this.v;
        }
        return z;
    }

    public final qe6 k(d37 d37Var, li9 li9Var) {
        q(d37Var);
        this.e.getClass();
        return wuf.I(li9Var);
    }

    public final qe6 l(d37 d37Var) {
        qia qiaVar;
        wo8 wo8Var;
        bv5 q;
        bv5 bv5Var;
        if (this.x && j(d37Var)) {
            x47 x47Var = this.h;
            x47Var.getClass();
            qia qiaVar2 = qia.b;
            wo8 wo8Var2 = wo8.b;
            qia qiaVar3 = x47Var.z;
            qiaVar3.getClass();
            wo8 wo8Var3 = x47Var.A;
            wo8Var3.getClass();
            if (x47Var.y.isEmpty()) {
                bv5 bv5Var2 = x47Var.x;
                q = bv5Var2 == null ? null : bv5.q(bv5Var2);
                bv5Var = null;
            } else {
                bv5 bv5Var3 = x47Var.y;
                bv5Var = bv5Var3 == null ? null : bv5.q(bv5Var3);
                q = null;
            }
            return rye.c(new b37(qiaVar3, wo8Var3, q, bv5Var, null));
        }
        this.e.getClass();
        Object obj = f37.c;
        f37 f37Var = this.k;
        b37 b37Var = f37Var.b;
        if (b37Var == null) {
            Bundle j = zu2.j("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            qia qiaVar4 = qia.b;
            wo8 wo8Var4 = wo8.b;
            qia qiaVar5 = qia.b;
            qiaVar5.getClass();
            wo8 wo8Var5 = wo8.b;
            wo8Var5.getClass();
            b37 b37Var2 = new b37(qiaVar5, wo8Var5, null, null, j);
            f37Var.b = b37Var2;
            b37Var = b37Var2;
        }
        Bundle bundle = b37Var.e;
        if (bundle == null || !bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            s(d37Var, b37Var);
            return rye.c(b37Var);
        }
        if (d37Var.d) {
            qiaVar = b37.f;
            wo8Var = b37.h;
        } else {
            qiaVar = b37.g;
            wo8Var = b37.i;
        }
        return smc.h0(rye.c(new b37(qiaVar, wo8Var, null, null, null)), new jt6(this, d37Var, (byte) 2));
    }

    public final pu5 m(d37 d37Var) {
        q(d37Var);
        this.e.getClass();
        return rye.c(new pja(-6));
    }

    public final void n(d37 d37Var) {
        q(d37Var);
        this.e.getClass();
    }

    public final pka o(d37 d37Var, li9 li9Var, final int i, final long j) {
        q(d37Var);
        this.e.getClass();
        return smc.h0(wuf.I(li9Var), new ky() { // from class: a37
            @Override // ky
            public final qe6 apply(Object obj) {
                return rye.c(new e37((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        nqd.e("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + smc.a + "] [" + oz6.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            d47 d47Var = this.d;
            wn6 wn6Var = d47Var.a;
            if (wn6Var != null) {
                d47Var.removeCallbacks(wn6Var);
                d47Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                nqd.g("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                smc.X(this.l, new wn6((Object) this, (Object) atomicBoolean, (Object) countDownLatch, (byte) 11));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        nqd.g("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final d37 q(d37 d37Var) {
        d37 e;
        return (this.x && j(d37Var) && (e = e()) != null) ? e : d37Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        z37 z37Var = this.n;
        handler.removeCallbacks(z37Var);
        if (!this.q || j <= 0) {
            return;
        }
        if (this.t.k() || this.t.d()) {
            handler.postDelayed(z37Var, j);
        }
    }

    public final void s(d37 d37Var, b37 b37Var) {
        if (h(d37Var)) {
            b37Var.getClass();
            this.x = true;
            bv5 bv5Var = b37Var.d;
            f37 f37Var = this.k;
            if (bv5Var == null) {
                g47 g47Var = f37Var.a;
                g47Var.t();
                bv5Var = g47Var.z;
            }
            boolean isEmpty = bv5Var.isEmpty();
            x47 x47Var = this.h;
            if (isEmpty) {
                bv5 bv5Var2 = b37Var.c;
                if (bv5Var2 == null) {
                    g47 g47Var2 = f37Var.a;
                    g47Var2.t();
                    bv5Var2 = g47Var2.y;
                }
                x47Var.x = bv5Var2;
            } else {
                x47Var.y = bv5Var;
                x47Var.p0();
            }
            qia qiaVar = b37Var.a;
            wo8 wo8Var = b37Var.b;
            byte b = 0;
            boolean z = x47Var.A.a(17) != wo8Var.a(17);
            x47Var.z = qiaVar;
            x47Var.A = wo8Var;
            if (!x47Var.y.isEmpty()) {
                x47Var.p0();
            }
            g47 g47Var3 = x47Var.j;
            if (z) {
                g47Var3.t();
                x47Var.m0(new s47(x47Var, g47Var3.t, b));
            } else {
                g47Var3.t();
                x47Var.q0(g47Var3.t);
            }
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        vrb.b("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
