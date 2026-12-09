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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class q37 {
    public static final gia B = new gia(1);
    public static final znb C = b9f.a(new t50((byte) 5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final o37 c;
    public final n37 d;
    public final xsf e;
    public final Context f;
    public final k57 g;
    public final i47 h;
    public final String i;
    public final kia j;
    public final r27 k;
    public final Handler l;
    public final hl0 m;
    public final k37 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final mh9 r;
    public lo8 s;
    public po8 t;
    public eu6 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final mh9 y;
    public final mh9 z;

    public q37(r27 r27Var, Context context, String str, eo8 eo8Var, mh9 mh9Var, mh9 mh9Var2, mh9 mh9Var3, xsf xsfVar, Bundle bundle, Bundle bundle2, hl0 hl0Var) {
        ood.e("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + wkc.a + "]");
        this.k = r27Var;
        this.f = context;
        this.i = str;
        this.y = mh9Var;
        this.z = mh9Var2;
        this.r = mh9Var3;
        this.e = xsfVar;
        this.A = bundle2;
        this.m = hl0Var;
        this.p = true;
        this.q = true;
        k57 k57Var = new k57(this);
        this.g = k57Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = eo8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = lo8.H;
        this.c = new o37(this, B0);
        this.d = new n37(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        i47 i47Var = new i47(this, build, handler, bundle, mh9Var, mh9Var2, n27.f, n27.h, bundle2);
        this.h = i47Var;
        this.j = new kia(Process.myUid(), context.getPackageName(), k57Var, bundle, ((y27) i47Var.p.b).c.b);
        po8 po8Var = new po8(eo8Var);
        this.t = po8Var;
        wkc.X(handler, new qn6((Object) this, (Object) po8Var, (byte) 17));
        this.w = (short) 3000;
        this.n = new k37(this, (byte) 1);
        wkc.X(handler, new k37(this, (byte) 2));
    }

    public static boolean j(p27 p27Var) {
        return p27Var != null && Objects.equals(p27Var.a.a.a, "com.android.systemui");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(KeyEvent keyEvent, boolean z, boolean z2) {
        wu2 wu2Var;
        q37 q37Var;
        p27 e = this.k.a.e();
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
                wu2Var = new wu2(this, e, (byte) 9);
            } else if (keyCode != 127) {
                if (keyCode != 272) {
                    if (keyCode != 273) {
                        switch (keyCode) {
                            case dv7.V0 /* 85 */:
                                break;
                            case dv7.W0 /* 86 */:
                                wu2Var = new wu2(this, e, (byte) 6);
                                break;
                            case dv7.X0 /* 87 */:
                                break;
                            case dv7.Y0 /* 88 */:
                                break;
                            case dv7.Z0 /* 89 */:
                                wu2Var = new wu2(this, e, (byte) 5);
                                break;
                            case dv7.a1 /* 90 */:
                                wu2Var = new wu2(this, e, (byte) 4);
                                break;
                            default:
                                return false;
                        }
                    }
                    wu2Var = new wu2(this, e, (byte) 3);
                }
                wu2Var = new wu2(this, e, (byte) 2);
            } else {
                wu2Var = new wu2(this, e, b);
            }
            if (z2) {
                dp6 dp6Var = new dp6(new hha("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", Bundle.EMPTY));
                Handler handler = this.l;
                if (handler.getLooper() != Looper.myLooper()) {
                    q37Var = this;
                    wkc.X(handler, new tb5(q37Var, new ol9(), e, dp6Var, (byte) 29));
                    wu2Var.run();
                    q37Var.g.b.G(e);
                    return true;
                }
                b(e, dp6Var);
            }
            q37Var = this;
            wu2Var.run();
            q37Var.g.b.G(e);
            return true;
        }
        t();
        wu2Var = this.t.s() ? new wu2(this, e, (byte) 7) : new wu2(this, e, (byte) 8);
        if (z2) {
        }
        q37Var = this;
        wu2Var.run();
        q37Var.g.b.G(e);
        return true;
    }

    public final qd6 b(p27 p27Var, dp6 dp6Var) {
        int i;
        qd6 qd6Var;
        k57 k57Var = this.g;
        try {
            e01 U = k57Var.b.U(p27Var);
            if (U != null) {
                jga a = U.a(B);
                i = a.n;
                qd6Var = a;
            } else {
                if (!g(p27Var)) {
                    return rwe.c(new gia(-100));
                }
                i = 0;
                qd6Var = rwe.c(new gia(0));
            }
            o27 o27Var = p27Var.e;
            if (o27Var != null) {
                hha hhaVar = (hha) dp6Var.b;
                Bundle bundle = Bundle.EMPTY;
                o27Var.a(i, hhaVar);
            }
            return qd6Var;
        } catch (DeadObjectException unused) {
            k57Var.b.l0(p27Var);
            return rwe.c(new gia(-100));
        } catch (RemoteException e) {
            ood.g("MediaSessionImpl", "Exception in " + p27Var, e);
            return rwe.c(new gia(-1));
        }
    }

    public final void c(p27 p27Var, p37 p37Var) {
        int i;
        k57 k57Var = this.g;
        try {
            e01 U = k57Var.b.U(p27Var);
            if (U != null) {
                i = U.d();
            } else if (!g(p27Var)) {
                return;
            } else {
                i = 0;
            }
            o27 o27Var = p27Var.e;
            if (o27Var != null) {
                p37Var.e(o27Var, i);
            }
        } catch (DeadObjectException unused) {
            k57Var.b.l0(p27Var);
        } catch (RemoteException e) {
            ood.g("MediaSessionImpl", "Exception in " + p27Var, e);
        }
    }

    public final void d(p37 p37Var) {
        cu5 P = this.g.b.P();
        for (int i = 0; i < P.size(); i++) {
            c((p27) P.get(i), p37Var);
        }
        try {
            p37Var.e(this.h.l, 0);
        } catch (RemoteException e) {
            ood.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final p27 e() {
        t();
        cu5 P = this.g.b.P();
        for (int i = 0; i < P.size(); i++) {
            p27 p27Var = (p27) P.get(i);
            if (h(p27Var)) {
                return p27Var;
            }
        }
        return null;
    }

    public final void f(ao8 ao8Var) {
        this.c.a(false, false);
        d(new dp6(ao8Var, (byte) 5));
        try {
            i80 i80Var = this.h.l;
            gh3 gh3Var = this.s.s;
            i80Var.n();
        } catch (RemoteException e) {
            ood.d("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(p27 p27Var) {
        return this.g.b.b0(p27Var) || this.h.g.b0(p27Var);
    }

    public final boolean h(p27 p27Var) {
        return Objects.equals(p27Var.a.a.a, this.f.getPackageName()) && p27Var.b != 0 && new Bundle(p27Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false);
    }

    public final boolean i() {
        boolean z;
        synchronized (this.a) {
            z = this.v;
        }
        return z;
    }

    public final qd6 k(p27 p27Var, mh9 mh9Var) {
        q(p27Var);
        this.e.getClass();
        return xsf.L(mh9Var);
    }

    public final qd6 l(p27 p27Var) {
        iha ihaVar;
        ao8 ao8Var;
        cu5 q;
        cu5 cu5Var;
        if (this.x && j(p27Var)) {
            i47 i47Var = this.h;
            i47Var.getClass();
            iha ihaVar2 = iha.b;
            ao8 ao8Var2 = ao8.b;
            iha ihaVar3 = i47Var.z;
            ihaVar3.getClass();
            ao8 ao8Var3 = i47Var.A;
            ao8Var3.getClass();
            if (i47Var.y.isEmpty()) {
                cu5 cu5Var2 = i47Var.x;
                q = cu5Var2 == null ? null : cu5.q(cu5Var2);
                cu5Var = null;
            } else {
                cu5 cu5Var3 = i47Var.y;
                cu5Var = cu5Var3 == null ? null : cu5.q(cu5Var3);
                q = null;
            }
            return rwe.c(new n27(ihaVar3, ao8Var3, q, cu5Var, null));
        }
        this.e.getClass();
        Object obj = r27.c;
        r27 r27Var = this.k;
        n27 n27Var = r27Var.b;
        byte b = 1;
        if (n27Var == null) {
            Bundle k = lu2.k("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            iha ihaVar4 = iha.b;
            ao8 ao8Var4 = ao8.b;
            iha ihaVar5 = iha.b;
            ihaVar5.getClass();
            ao8 ao8Var5 = ao8.b;
            ao8Var5.getClass();
            n27 n27Var2 = new n27(ihaVar5, ao8Var5, null, null, k);
            r27Var.b = n27Var2;
            n27Var = n27Var2;
        }
        Bundle bundle = n27Var.e;
        if (bundle == null || !bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            s(p27Var, n27Var);
            return rwe.c(n27Var);
        }
        if (p27Var.d) {
            ihaVar = n27.f;
            ao8Var = n27.h;
        } else {
            ihaVar = n27.g;
            ao8Var = n27.i;
        }
        return wkc.h0(rwe.c(new n27(ihaVar, ao8Var, null, null, null)), new ns6(this, p27Var, b));
    }

    public final qt5 m(p27 p27Var) {
        q(p27Var);
        this.e.getClass();
        return rwe.c(new gia(-6));
    }

    public final void n(p27 p27Var) {
        q(p27Var);
        this.e.getClass();
    }

    public final gja o(p27 p27Var, mh9 mh9Var, final int i, final long j) {
        q(p27Var);
        this.e.getClass();
        return wkc.h0(xsf.L(mh9Var), new ky() { // from class: m27
            @Override // ky
            public final qd6 apply(Object obj) {
                return rwe.c(new q27((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        ood.e("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + wkc.a + "] [" + zy6.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            n37 n37Var = this.d;
            fn6 fn6Var = n37Var.a;
            if (fn6Var != null) {
                n37Var.removeCallbacks(fn6Var);
                n37Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                ood.g("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                wkc.X(this.l, new fn6((Object) this, (Object) atomicBoolean, (Object) countDownLatch, (byte) 9));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        ood.g("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final p27 q(p27 p27Var) {
        p27 e;
        return (this.x && j(p27Var) && (e = e()) != null) ? e : p27Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        k37 k37Var = this.n;
        handler.removeCallbacks(k37Var);
        if (!this.q || j <= 0) {
            return;
        }
        if (this.t.g() || this.t.e()) {
            handler.postDelayed(k37Var, j);
        }
    }

    public final void s(p27 p27Var, n27 n27Var) {
        if (h(p27Var)) {
            n27Var.getClass();
            this.x = true;
            cu5 cu5Var = n27Var.d;
            r27 r27Var = this.k;
            if (cu5Var == null) {
                q37 q37Var = r27Var.a;
                q37Var.t();
                cu5Var = q37Var.z;
            }
            boolean isEmpty = cu5Var.isEmpty();
            i47 i47Var = this.h;
            if (isEmpty) {
                cu5 cu5Var2 = n27Var.c;
                if (cu5Var2 == null) {
                    q37 q37Var2 = r27Var.a;
                    q37Var2.t();
                    cu5Var2 = q37Var2.y;
                }
                i47Var.x = cu5Var2;
            } else {
                i47Var.y = cu5Var;
                i47Var.p0();
            }
            iha ihaVar = n27Var.a;
            ao8 ao8Var = n27Var.b;
            byte b = 0;
            boolean z = i47Var.A.a(17) != ao8Var.a(17);
            i47Var.z = ihaVar;
            i47Var.A = ao8Var;
            if (!i47Var.y.isEmpty()) {
                i47Var.p0();
            }
            q37 q37Var3 = i47Var.j;
            if (z) {
                q37Var3.t();
                i47Var.m0(new c47(i47Var, q37Var3.t, b));
            } else {
                q37Var3.t();
                i47Var.q0(q37Var3.t);
            }
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        bqb.d("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
