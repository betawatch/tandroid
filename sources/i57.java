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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class i57 {
    public static final mla B = new mla(1);
    public static final zrb C = hef.a(new u50((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final g57 c;
    public final f57 d;
    public final eyf e;
    public final Context f;
    public final c77 g;
    public final z57 h;
    public final String i;
    public final qla j;
    public final i47 k;
    public final Handler l;
    public final hl0 m;
    public final c57 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final gk9 r;
    public xq8 s;
    public br8 t;
    public tv6 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final gk9 y;
    public final gk9 z;

    public i57(i47 i47Var, Context context, String str, qq8 qq8Var, gk9 gk9Var, gk9 gk9Var2, gk9 gk9Var3, eyf eyfVar, Bundle bundle, Bundle bundle2, hl0 hl0Var) {
        rtd.e("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + spc.a + "]");
        this.k = i47Var;
        this.f = context;
        this.i = str;
        this.y = gk9Var;
        this.z = gk9Var2;
        this.r = gk9Var3;
        this.e = eyfVar;
        this.A = bundle2;
        this.m = hl0Var;
        this.p = true;
        this.q = true;
        c77 c77Var = new c77(this);
        this.g = c77Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = qq8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = xq8.H;
        this.c = new g57(this, B0);
        this.d = new f57(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        z57 z57Var = new z57(this, build, handler, bundle, gk9Var, gk9Var2, e47.f, e47.h, bundle2);
        this.h = z57Var;
        this.j = new qla(Process.myUid(), context.getPackageName(), c77Var, bundle, ((q47) z57Var.p.b).c.b);
        br8 br8Var = new br8(qq8Var);
        this.t = br8Var;
        spc.X(handler, new xo6((Object) this, (Object) br8Var, (byte) 18));
        this.w = (short) 3000;
        this.n = new c57(this, (byte) 1);
        spc.X(handler, new c57(this, (byte) 2));
    }

    public static boolean j(g47 g47Var) {
        return g47Var != null && Objects.equals(g47Var.a.a.a, "com.android.systemui");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(KeyEvent keyEvent, boolean z, boolean z2) {
        fv2 fv2Var;
        i57 i57Var;
        g47 e = this.k.a.e();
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
                fv2Var = new fv2(this, e, (byte) 9);
            } else if (keyCode != 127) {
                if (keyCode != 272) {
                    if (keyCode != 273) {
                        switch (keyCode) {
                            case xw7.V0 /* 85 */:
                                break;
                            case xw7.W0 /* 86 */:
                                fv2Var = new fv2(this, e, (byte) 6);
                                break;
                            case xw7.X0 /* 87 */:
                                break;
                            case xw7.Y0 /* 88 */:
                                break;
                            case xw7.Z0 /* 89 */:
                                fv2Var = new fv2(this, e, (byte) 5);
                                break;
                            case xw7.a1 /* 90 */:
                                fv2Var = new fv2(this, e, (byte) 4);
                                break;
                            default:
                                return false;
                        }
                    }
                    fv2Var = new fv2(this, e, (byte) 3);
                }
                fv2Var = new fv2(this, e, (byte) 2);
            } else {
                fv2Var = new fv2(this, e, b);
            }
            if (z2) {
                rq6 rq6Var = new rq6(new lka("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", Bundle.EMPTY));
                Handler handler = this.l;
                if (handler.getLooper() != Looper.myLooper()) {
                    i57Var = this;
                    spc.X(handler, new hd5((Object) i57Var, (Object) new mo9(), (Object) e, (Object) rq6Var, (byte) 28));
                    fv2Var.run();
                    i57Var.g.b.F(e);
                    return true;
                }
                b(e, rq6Var);
            }
            i57Var = this;
            fv2Var.run();
            i57Var.g.b.F(e);
            return true;
        }
        t();
        fv2Var = this.t.s() ? new fv2(this, e, (byte) 7) : new fv2(this, e, (byte) 8);
        if (z2) {
        }
        i57Var = this;
        fv2Var.run();
        i57Var.g.b.F(e);
        return true;
    }

    public final cf6 b(g47 g47Var, rq6 rq6Var) {
        int i;
        cf6 cf6Var;
        c77 c77Var = this.g;
        try {
            a01 S = c77Var.b.S(g47Var);
            if (S != null) {
                ija a = S.a(B);
                i = a.n;
                cf6Var = a;
            } else {
                if (!g(g47Var)) {
                    return v1f.c(new mla(-100));
                }
                i = 0;
                cf6Var = v1f.c(new mla(0));
            }
            f47 f47Var = g47Var.e;
            if (f47Var != null) {
                lka lkaVar = (lka) rq6Var.b;
                Bundle bundle = Bundle.EMPTY;
                f47Var.a(i, lkaVar);
            }
            return cf6Var;
        } catch (DeadObjectException unused) {
            c77Var.b.i0(g47Var);
            return v1f.c(new mla(-100));
        } catch (RemoteException e) {
            rtd.g("MediaSessionImpl", "Exception in " + g47Var, e);
            return v1f.c(new mla(-1));
        }
    }

    public final void c(g47 g47Var, h57 h57Var) {
        int i;
        c77 c77Var = this.g;
        try {
            a01 S = c77Var.b.S(g47Var);
            if (S != null) {
                i = S.d();
            } else if (!g(g47Var)) {
                return;
            } else {
                i = 0;
            }
            f47 f47Var = g47Var.e;
            if (f47Var != null) {
                h57Var.d(f47Var, i);
            }
        } catch (DeadObjectException unused) {
            c77Var.b.i0(g47Var);
        } catch (RemoteException e) {
            rtd.g("MediaSessionImpl", "Exception in " + g47Var, e);
        }
    }

    public final void d(h57 h57Var) {
        lv5 M = this.g.b.M();
        for (int i = 0; i < M.size(); i++) {
            c((g47) M.get(i), h57Var);
        }
        try {
            h57Var.d(this.h.l, 0);
        } catch (RemoteException e) {
            rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final g47 e() {
        t();
        lv5 M = this.g.b.M();
        for (int i = 0; i < M.size(); i++) {
            g47 g47Var = (g47) M.get(i);
            if (h(g47Var)) {
                return g47Var;
            }
        }
        return null;
    }

    public final void f(mq8 mq8Var) {
        this.c.a(false, false);
        d(new rq6(mq8Var, (byte) 6));
        try {
            j80 j80Var = this.h.l;
            ph3 ph3Var = this.s.s;
            j80Var.n();
        } catch (RemoteException e) {
            rtd.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(g47 g47Var) {
        return this.g.b.Z(g47Var) || this.h.g.Z(g47Var);
    }

    public final boolean h(g47 g47Var) {
        return Objects.equals(g47Var.a.a.a, this.f.getPackageName()) && g47Var.b != 0 && new Bundle(g47Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false);
    }

    public final boolean i() {
        boolean z;
        synchronized (this.a) {
            z = this.v;
        }
        return z;
    }

    public final cf6 k(g47 g47Var, gk9 gk9Var) {
        q(g47Var);
        this.e.getClass();
        return eyf.H(gk9Var);
    }

    public final cf6 l(g47 g47Var) {
        mka mkaVar;
        mq8 mq8Var;
        lv5 q;
        lv5 lv5Var;
        if (this.x && j(g47Var)) {
            z57 z57Var = this.h;
            z57Var.getClass();
            mka mkaVar2 = mka.b;
            mq8 mq8Var2 = mq8.b;
            mka mkaVar3 = z57Var.z;
            mkaVar3.getClass();
            mq8 mq8Var3 = z57Var.A;
            mq8Var3.getClass();
            if (z57Var.y.isEmpty()) {
                lv5 lv5Var2 = z57Var.x;
                q = lv5Var2 == null ? null : lv5.q(lv5Var2);
                lv5Var = null;
            } else {
                lv5 lv5Var3 = z57Var.y;
                lv5Var = lv5Var3 == null ? null : lv5.q(lv5Var3);
                q = null;
            }
            return v1f.c(new e47(mkaVar3, mq8Var3, q, lv5Var, null));
        }
        this.e.getClass();
        Object obj = i47.c;
        i47 i47Var = this.k;
        e47 e47Var = i47Var.b;
        if (e47Var == null) {
            Bundle j = xu2.j("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            mka mkaVar4 = mka.b;
            mq8 mq8Var4 = mq8.b;
            mka mkaVar5 = mka.b;
            mkaVar5.getClass();
            mq8 mq8Var5 = mq8.b;
            mq8Var5.getClass();
            e47 e47Var2 = new e47(mkaVar5, mq8Var5, null, null, j);
            i47Var.b = e47Var2;
            e47Var = e47Var2;
        }
        Bundle bundle = e47Var.e;
        if (bundle == null || !bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            s(g47Var, e47Var);
            return v1f.c(e47Var);
        }
        if (g47Var.d) {
            mkaVar = e47.f;
            mq8Var = e47.h;
        } else {
            mkaVar = e47.g;
            mq8Var = e47.i;
        }
        return spc.h0(v1f.c(new e47(mkaVar, mq8Var, null, null, null)), new yo6(this, g47Var, (byte) 3));
    }

    public final zu5 m(g47 g47Var) {
        q(g47Var);
        this.e.getClass();
        return v1f.c(new mla(-6));
    }

    public final void n(g47 g47Var) {
        q(g47Var);
        this.e.getClass();
    }

    public final mma o(g47 g47Var, gk9 gk9Var, final int i, final long j) {
        q(g47Var);
        this.e.getClass();
        return spc.h0(eyf.H(gk9Var), new ky() { // from class: d47
            @Override // ky
            public final cf6 apply(Object obj) {
                return v1f.c(new h47((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        rtd.e("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + spc.a + "] [" + q07.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            f57 f57Var = this.d;
            vn6 vn6Var = f57Var.a;
            if (vn6Var != null) {
                f57Var.removeCallbacks(vn6Var);
                f57Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                rtd.g("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                spc.X(this.l, new vn6(this, atomicBoolean, countDownLatch, (byte) 14));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        rtd.g("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final g47 q(g47 g47Var) {
        g47 e;
        return (this.x && j(g47Var) && (e = e()) != null) ? e : g47Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        c57 c57Var = this.n;
        handler.removeCallbacks(c57Var);
        if (!this.q || j <= 0) {
            return;
        }
        if (this.t.i() || this.t.g()) {
            handler.postDelayed(c57Var, j);
        }
    }

    public final void s(g47 g47Var, e47 e47Var) {
        if (h(g47Var)) {
            e47Var.getClass();
            this.x = true;
            lv5 lv5Var = e47Var.d;
            i47 i47Var = this.k;
            if (lv5Var == null) {
                i57 i57Var = i47Var.a;
                i57Var.t();
                lv5Var = i57Var.z;
            }
            boolean isEmpty = lv5Var.isEmpty();
            z57 z57Var = this.h;
            if (isEmpty) {
                lv5 lv5Var2 = e47Var.c;
                if (lv5Var2 == null) {
                    i57 i57Var2 = i47Var.a;
                    i57Var2.t();
                    lv5Var2 = i57Var2.y;
                }
                z57Var.x = lv5Var2;
            } else {
                z57Var.y = lv5Var;
                z57Var.p0();
            }
            mka mkaVar = e47Var.a;
            mq8 mq8Var = e47Var.b;
            byte b = 0;
            boolean z = z57Var.A.a(17) != mq8Var.a(17);
            z57Var.z = mkaVar;
            z57Var.A = mq8Var;
            if (!z57Var.y.isEmpty()) {
                z57Var.p0();
            }
            i57 i57Var3 = z57Var.j;
            if (z) {
                i57Var3.t();
                z57Var.m0(new u57(z57Var, i57Var3.t, b));
            } else {
                i57Var3.t();
                z57Var.q0(i57Var3.t);
            }
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        cub.b("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
