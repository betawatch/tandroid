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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gz6 {
    public static final l9a B = new l9a(1);
    public static final fdb C = wbi.a(new i60(5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final ez6 c;
    public final dz6 d;
    public final qh7 e;
    public final Context f;
    public final a17 g;
    public final yz6 h;
    public final String i;
    public final p9a j;
    public final gy6 k;
    public final Handler l;
    public final ll0 m;
    public final zy6 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final da9 r;
    public aj8 s;
    public ej8 t;
    public z54 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final da9 y;
    public final da9 z;

    public gz6(gy6 gy6Var, Context context, String str, ti8 ti8Var, da9 da9Var, da9 da9Var2, da9 da9Var3, qh7 qh7Var, Bundle bundle, Bundle bundle2, ll0 ll0Var) {
        dog.f("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ojf.a + "]");
        this.k = gy6Var;
        this.f = context;
        this.i = str;
        this.y = da9Var;
        this.z = da9Var2;
        this.r = da9Var3;
        this.e = qh7Var;
        this.A = bundle2;
        this.m = ll0Var;
        this.p = true;
        this.q = true;
        a17 a17Var = new a17(this);
        this.g = a17Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = ti8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = aj8.H;
        this.c = new ez6(this, B0);
        this.d = new dz6(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        yz6 yz6Var = new yz6(this, build, handler, bundle, da9Var, da9Var2, cy6.f, cy6.h, bundle2);
        this.h = yz6Var;
        this.j = new p9a(Process.myUid(), context.getPackageName(), a17Var, bundle, ((ny6) yz6Var.p.b).c.b);
        ej8 ej8Var = new ej8(ti8Var);
        this.t = ej8Var;
        ojf.c0(handler, new hh6((Object) this, (Object) ej8Var, (byte) 29));
        this.w = (short) 3000;
        this.n = new zy6(this, (byte) 1);
        ojf.c0(handler, new zy6(this, (byte) 2));
    }

    public static boolean j(ey6 ey6Var) {
        return ey6Var != null && Objects.equals(ey6Var.a.a.a, "com.android.systemui");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(KeyEvent keyEvent, boolean z, boolean z2) {
        fs2 fs2Var;
        gz6 gz6Var;
        ey6 e = this.k.a.e();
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
                fs2Var = new fs2(this, e, (byte) 9);
            } else if (keyCode != 127) {
                if (keyCode != 272) {
                    if (keyCode != 273) {
                        switch (keyCode) {
                            case jq7.V0 /* 85 */:
                                break;
                            case jq7.W0 /* 86 */:
                                fs2Var = new fs2(this, e, (byte) 6);
                                break;
                            case jq7.X0 /* 87 */:
                                break;
                            case jq7.Y0 /* 88 */:
                                break;
                            case jq7.Z0 /* 89 */:
                                fs2Var = new fs2(this, e, (byte) 5);
                                break;
                            case jq7.a1 /* 90 */:
                                fs2Var = new fs2(this, e, (byte) 4);
                                break;
                            default:
                                return false;
                        }
                    }
                    fs2Var = new fs2(this, e, (byte) 3);
                }
                fs2Var = new fs2(this, e, (byte) 2);
            } else {
                fs2Var = new fs2(this, e, b);
            }
            if (z2) {
                l36 l36Var = new l36(new m8a("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", Bundle.EMPTY));
                Handler handler = this.l;
                if (handler.getLooper() != Looper.myLooper()) {
                    gz6Var = this;
                    ojf.c0(handler, new az6(gz6Var, new ee9(), e, l36Var, (byte) 0));
                    fs2Var.run();
                    gz6Var.g.b.p(e);
                    return true;
                }
                b(e, l36Var);
            }
            gz6Var = this;
            fs2Var.run();
            gz6Var.g.b.p(e);
            return true;
        }
        t();
        fs2Var = this.t.s() ? new fs2(this, e, (byte) 7) : new fs2(this, e, (byte) 8);
        if (z2) {
        }
        gz6Var = this;
        fs2Var.run();
        gz6Var.g.b.p(e);
        return true;
    }

    public final f96 b(ey6 ey6Var, l36 l36Var) {
        int i;
        f96 f96Var;
        a17 a17Var = this.g;
        try {
            vz0 w = a17Var.b.w(ey6Var);
            if (w != null) {
                p7a b = w.b(B);
                i = b.n;
                f96Var = b;
            } else {
                if (!g(ey6Var)) {
                    return fyh.c(new l9a(-100));
                }
                i = 0;
                f96Var = fyh.c(new l9a(0));
            }
            dy6 dy6Var = ey6Var.e;
            if (dy6Var != null) {
                m8a m8aVar = (m8a) l36Var.b;
                Bundle bundle = Bundle.EMPTY;
                dy6Var.a(i, m8aVar);
            }
            return f96Var;
        } catch (DeadObjectException unused) {
            a17Var.b.I(ey6Var);
            return fyh.c(new l9a(-100));
        } catch (RemoteException e) {
            dog.h("MediaSessionImpl", "Exception in " + ey6Var, e);
            return fyh.c(new l9a(-1));
        }
    }

    public final void c(ey6 ey6Var, fz6 fz6Var) {
        int i;
        a17 a17Var = this.g;
        try {
            vz0 w = a17Var.b.w(ey6Var);
            if (w != null) {
                i = w.l();
            } else if (!g(ey6Var)) {
                return;
            } else {
                i = 0;
            }
            dy6 dy6Var = ey6Var.e;
            if (dy6Var != null) {
                fz6Var.c(dy6Var, i);
            }
        } catch (DeadObjectException unused) {
            a17Var.b.I(ey6Var);
        } catch (RemoteException e) {
            dog.h("MediaSessionImpl", "Exception in " + ey6Var, e);
        }
    }

    public final void d(fz6 fz6Var) {
        xp5 s = this.g.b.s();
        for (int i = 0; i < s.size(); i++) {
            c((ey6) s.get(i), fz6Var);
        }
        try {
            fz6Var.c(this.h.l, 0);
        } catch (RemoteException e) {
            dog.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final ey6 e() {
        t();
        xp5 s = this.g.b.s();
        for (int i = 0; i < s.size(); i++) {
            ey6 ey6Var = (ey6) s.get(i);
            if (h(ey6Var)) {
                return ey6Var;
            }
        }
        return null;
    }

    public final void f(pi8 pi8Var) {
        this.c.a(false, false);
        d(new l36(pi8Var, (byte) 12));
        try {
            w80 w80Var = this.h.l;
            of3 of3Var = this.s.s;
            w80Var.q();
        } catch (RemoteException e) {
            dog.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(ey6 ey6Var) {
        return this.g.b.A(ey6Var) || this.h.g.A(ey6Var);
    }

    public final boolean h(ey6 ey6Var) {
        return Objects.equals(ey6Var.a.a.a, this.f.getPackageName()) && ey6Var.b != 0 && new Bundle(ey6Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false);
    }

    public final boolean i() {
        boolean z;
        synchronized (this.a) {
            z = this.v;
        }
        return z;
    }

    public final f96 k(ey6 ey6Var, da9 da9Var) {
        q(ey6Var);
        this.e.getClass();
        return qh7.C(da9Var);
    }

    public final f96 l(ey6 ey6Var) {
        n8a n8aVar;
        pi8 pi8Var;
        xp5 q;
        xp5 xp5Var;
        if (this.x && j(ey6Var)) {
            yz6 yz6Var = this.h;
            yz6Var.getClass();
            n8a n8aVar2 = n8a.b;
            pi8 pi8Var2 = pi8.b;
            n8a n8aVar3 = yz6Var.z;
            n8aVar3.getClass();
            pi8 pi8Var3 = yz6Var.A;
            pi8Var3.getClass();
            if (yz6Var.y.isEmpty()) {
                xp5 xp5Var2 = yz6Var.x;
                q = xp5Var2 == null ? null : xp5.q(xp5Var2);
                xp5Var = null;
            } else {
                xp5 xp5Var3 = yz6Var.y;
                xp5Var = xp5Var3 == null ? null : xp5.q(xp5Var3);
                q = null;
            }
            return fyh.c(new cy6(n8aVar3, pi8Var3, q, xp5Var, null));
        }
        this.e.getClass();
        Object obj = gy6.c;
        gy6 gy6Var = this.k;
        cy6 cy6Var = gy6Var.b;
        if (cy6Var == null) {
            Bundle m = sr2.m("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            n8a n8aVar4 = n8a.b;
            pi8 pi8Var4 = pi8.b;
            n8a n8aVar5 = n8a.b;
            n8aVar5.getClass();
            pi8 pi8Var5 = pi8.b;
            pi8Var5.getClass();
            cy6 cy6Var2 = new cy6(n8aVar5, pi8Var5, null, null, m);
            gy6Var.b = cy6Var2;
            cy6Var = cy6Var2;
        }
        Bundle bundle = cy6Var.e;
        if (bundle == null || !bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            s(ey6Var, cy6Var);
            return fyh.c(cy6Var);
        }
        if (ey6Var.d) {
            n8aVar = cy6.f;
            pi8Var = cy6.h;
        } else {
            n8aVar = cy6.g;
            pi8Var = cy6.i;
        }
        return ojf.m0(fyh.c(new cy6(n8aVar, pi8Var, null, null, null)), new fi6(this, ey6Var, (byte) 5));
    }

    public final np5 m(ey6 ey6Var) {
        q(ey6Var);
        this.e.getClass();
        return fyh.c(new l9a(-6));
    }

    public final void n(ey6 ey6Var) {
        q(ey6Var);
        this.e.getClass();
    }

    public final kaa o(ey6 ey6Var, da9 da9Var, final int i, final long j) {
        q(ey6Var);
        this.e.getClass();
        return ojf.m0(qh7.C(da9Var), new ty() { // from class: by6
            @Override // ty
            public final f96 apply(Object obj) {
                return fyh.c(new fy6((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        dog.f("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ojf.a + "] [" + qu6.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            dz6 dz6Var = this.d;
            yh6 yh6Var = dz6Var.a;
            if (yh6Var != null) {
                dz6Var.removeCallbacks(yh6Var);
                dz6Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                dog.h("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                ojf.c0(this.l, new yh6(this, atomicBoolean, countDownLatch, (byte) 16));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        dog.h("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final ey6 q(ey6 ey6Var) {
        ey6 e;
        return (this.x && j(ey6Var) && (e = e()) != null) ? e : ey6Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        zy6 zy6Var = this.n;
        handler.removeCallbacks(zy6Var);
        if (!this.q || j <= 0) {
            return;
        }
        if (this.t.j() || this.t.d()) {
            handler.postDelayed(zy6Var, j);
        }
    }

    public final void s(ey6 ey6Var, cy6 cy6Var) {
        if (h(ey6Var)) {
            cy6Var.getClass();
            this.x = true;
            xp5 xp5Var = cy6Var.d;
            gy6 gy6Var = this.k;
            if (xp5Var == null) {
                gz6 gz6Var = gy6Var.a;
                gz6Var.t();
                xp5Var = gz6Var.z;
            }
            boolean isEmpty = xp5Var.isEmpty();
            yz6 yz6Var = this.h;
            if (isEmpty) {
                xp5 xp5Var2 = cy6Var.c;
                if (xp5Var2 == null) {
                    gz6 gz6Var2 = gy6Var.a;
                    gz6Var2.t();
                    xp5Var2 = gz6Var2.y;
                }
                yz6Var.x = xp5Var2;
            } else {
                yz6Var.y = xp5Var;
                yz6Var.p0();
            }
            n8a n8aVar = cy6Var.a;
            pi8 pi8Var = cy6Var.b;
            byte b = 0;
            boolean z = yz6Var.A.a(17) != pi8Var.a(17);
            yz6Var.z = n8aVar;
            yz6Var.A = pi8Var;
            if (!yz6Var.y.isEmpty()) {
                yz6Var.p0();
            }
            gz6 gz6Var3 = yz6Var.j;
            if (z) {
                gz6Var3.t();
                yz6Var.m0(new sz6(yz6Var, gz6Var3.t, b));
            } else {
                gz6Var3.t();
                yz6Var.q0(gz6Var3.t);
            }
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        fce.b("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
