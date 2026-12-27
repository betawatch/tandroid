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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ma7 {
    public static final vra B = new vra(1);
    public static final hyb C = e6h.a(new d70(5));
    public final Bundle A;
    public final Object a = new Object();
    public final Uri b;
    public final ka7 c;
    public final ja7 d;
    public final hoh e;
    public final Context f;
    public final gc7 g;
    public final eb7 h;
    public final String i;
    public final zra j;
    public final n97 k;
    public final Handler l;
    public final qm0 m;
    public final ga7 n;
    public final Handler o;
    public final boolean p;
    public final boolean q;
    public final up9 r;
    public gw8 s;
    public kw8 t;
    public fd4 u;
    public boolean v;
    public final short w;
    public boolean x;
    public final up9 y;
    public final up9 z;

    public ma7(n97 n97Var, Context context, String str, zv8 zv8Var, up9 up9Var, up9 up9Var2, up9 up9Var3, hoh hohVar, Bundle bundle, Bundle bundle2, qm0 qm0Var) {
        flf.f("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ufe.a + "]");
        this.k = n97Var;
        this.f = context;
        this.i = str;
        this.y = up9Var;
        this.z = up9Var2;
        this.r = up9Var3;
        this.e = hohVar;
        this.A = bundle2;
        this.m = qm0Var;
        this.p = true;
        this.q = true;
        gc7 gc7Var = new gc7(this);
        this.g = gc7Var;
        this.o = new Handler(Looper.getMainLooper());
        Looper B0 = zv8Var.B0();
        Handler handler = new Handler(B0);
        this.l = handler;
        this.s = gw8.H;
        this.c = new ka7(this, B0);
        this.d = new ja7(this, B0);
        Uri build = new Uri.Builder().scheme("androidx").authority("media3.session").appendPath(str).build();
        this.b = build;
        eb7 eb7Var = new eb7(this, build, handler, bundle, up9Var, up9Var2, j97.f, j97.h, bundle2);
        this.h = eb7Var;
        this.j = new zra(Process.myUid(), context.getPackageName(), gc7Var, bundle, ((u97) eb7Var.p.b).c.b);
        kw8 kw8Var = new kw8(zv8Var);
        this.t = kw8Var;
        ufe.c0(handler, new bt6((Object) this, (Object) kw8Var, (byte) 26));
        this.w = (short) 3000;
        this.n = new ga7(this, (byte) 1);
        ufe.c0(handler, new ga7(this, (byte) 2));
    }

    public static boolean j(l97 l97Var) {
        return l97Var != null && Objects.equals(l97Var.a.a.a, "com.android.systemui");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(KeyEvent keyEvent, boolean z, boolean z2) {
        hx2 hx2Var;
        ma7 ma7Var;
        l97 e = this.k.a.e();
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
                hx2Var = new hx2(this, e, (byte) 9);
            } else if (keyCode != 127) {
                if (keyCode != 272) {
                    if (keyCode != 273) {
                        switch (keyCode) {
                            case q28.V0 /* 85 */:
                                break;
                            case q28.W0 /* 86 */:
                                hx2Var = new hx2(this, e, (byte) 6);
                                break;
                            case q28.X0 /* 87 */:
                                break;
                            case q28.Y0 /* 88 */:
                                break;
                            case q28.Z0 /* 89 */:
                                hx2Var = new hx2(this, e, (byte) 5);
                                break;
                            case q28.a1 /* 90 */:
                                hx2Var = new hx2(this, e, (byte) 4);
                                break;
                            default:
                                return false;
                        }
                    }
                    hx2Var = new hx2(this, e, (byte) 3);
                }
                hx2Var = new hx2(this, e, (byte) 2);
            } else {
                hx2Var = new hx2(this, e, b);
            }
            if (z2) {
                as6 as6Var = new as6(new wqa("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", Bundle.EMPTY));
                Handler handler = this.l;
                if (handler.getLooper() != Looper.myLooper()) {
                    ma7Var = this;
                    ufe.c0(handler, new mi5((Object) ma7Var, (Object) new au9(), (Object) e, (Object) as6Var, (byte) 29));
                    hx2Var.run();
                    ma7Var.g.b.E(e);
                    return true;
                }
                b(e, as6Var);
            }
            ma7Var = this;
            hx2Var.run();
            ma7Var.g.b.E(e);
            return true;
        }
        t();
        hx2Var = this.t.s() ? new hx2(this, e, (byte) 7) : new hx2(this, e, (byte) 8);
        if (z2) {
        }
        ma7Var = this;
        hx2Var.run();
        ma7Var.g.b.E(e);
        return true;
    }

    public final vk6 b(l97 l97Var, as6 as6Var) {
        int i;
        vk6 vk6Var;
        gc7 gc7Var = this.g;
        try {
            m11 T = gc7Var.b.T(l97Var);
            if (T != null) {
                tpa a = T.a(B);
                i = a.n;
                vk6Var = a;
            } else {
                if (!g(l97Var)) {
                    return wtg.c(new vra(-100));
                }
                i = 0;
                vk6Var = wtg.c(new vra(0));
            }
            k97 k97Var = l97Var.e;
            if (k97Var != null) {
                wqa wqaVar = (wqa) as6Var.b;
                Bundle bundle = Bundle.EMPTY;
                k97Var.a(i, wqaVar);
            }
            return vk6Var;
        } catch (DeadObjectException unused) {
            gc7Var.b.k0(l97Var);
            return wtg.c(new vra(-100));
        } catch (RemoteException e) {
            flf.h("MediaSessionImpl", "Exception in " + l97Var, e);
            return wtg.c(new vra(-1));
        }
    }

    public final void c(l97 l97Var, la7 la7Var) {
        int i;
        gc7 gc7Var = this.g;
        try {
            m11 T = gc7Var.b.T(l97Var);
            if (T != null) {
                i = T.d();
            } else if (!g(l97Var)) {
                return;
            } else {
                i = 0;
            }
            k97 k97Var = l97Var.e;
            if (k97Var != null) {
                la7Var.d(k97Var, i);
            }
        } catch (DeadObjectException unused) {
            gc7Var.b.k0(l97Var);
        } catch (RemoteException e) {
            flf.h("MediaSessionImpl", "Exception in " + l97Var, e);
        }
    }

    public final void d(la7 la7Var) {
        r06 K = this.g.b.K();
        for (int i = 0; i < K.size(); i++) {
            c((l97) K.get(i), la7Var);
        }
        try {
            la7Var.d(this.h.l, 0);
        } catch (RemoteException e) {
            flf.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final l97 e() {
        t();
        r06 K = this.g.b.K();
        for (int i = 0; i < K.size(); i++) {
            l97 l97Var = (l97) K.get(i);
            if (h(l97Var)) {
                return l97Var;
            }
        }
        return null;
    }

    public final void f(vv8 vv8Var) {
        this.c.a(false, false);
        d(new as6(vv8Var, (byte) 8));
        try {
            s90 s90Var = this.h.l;
            dl3 dl3Var = this.s.s;
            s90Var.n();
        } catch (RemoteException e) {
            flf.e("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    public final boolean g(l97 l97Var) {
        return this.g.b.a0(l97Var) || this.h.g.a0(l97Var);
    }

    public final boolean h(l97 l97Var) {
        return Objects.equals(l97Var.a.a.a, this.f.getPackageName()) && l97Var.b != 0 && new Bundle(l97Var.f).getBoolean("androidx.media3.session.MediaNotificationManager", false);
    }

    public final boolean i() {
        boolean z;
        synchronized (this.a) {
            z = this.v;
        }
        return z;
    }

    public final vk6 k(l97 l97Var, up9 up9Var) {
        q(l97Var);
        this.e.getClass();
        return hoh.p(up9Var);
    }

    public final vk6 l(l97 l97Var) {
        xqa xqaVar;
        vv8 vv8Var;
        r06 q;
        r06 r06Var;
        if (this.x && j(l97Var)) {
            eb7 eb7Var = this.h;
            eb7Var.getClass();
            xqa xqaVar2 = xqa.b;
            vv8 vv8Var2 = vv8.b;
            xqa xqaVar3 = eb7Var.z;
            xqaVar3.getClass();
            vv8 vv8Var3 = eb7Var.A;
            vv8Var3.getClass();
            if (eb7Var.y.isEmpty()) {
                r06 r06Var2 = eb7Var.x;
                q = r06Var2 == null ? null : r06.q(r06Var2);
                r06Var = null;
            } else {
                r06 r06Var3 = eb7Var.y;
                r06Var = r06Var3 == null ? null : r06.q(r06Var3);
                q = null;
            }
            return wtg.c(new j97(xqaVar3, vv8Var3, q, r06Var, null));
        }
        this.e.getClass();
        Object obj = n97.c;
        n97 n97Var = this.k;
        j97 j97Var = n97Var.b;
        if (j97Var == null) {
            Bundle m = rw2.m("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", true);
            xqa xqaVar4 = xqa.b;
            vv8 vv8Var4 = vv8.b;
            xqa xqaVar5 = xqa.b;
            xqaVar5.getClass();
            vv8 vv8Var5 = vv8.b;
            vv8Var5.getClass();
            j97 j97Var2 = new j97(xqaVar5, vv8Var5, null, null, m);
            n97Var.b = j97Var2;
            j97Var = j97Var2;
        }
        Bundle bundle = j97Var.e;
        if (bundle == null || !bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
            s(l97Var, j97Var);
            return wtg.c(j97Var);
        }
        if (l97Var.d) {
            xqaVar = j97.f;
            vv8Var = j97.h;
        } else {
            xqaVar = j97.g;
            vv8Var = j97.i;
        }
        return ufe.m0(wtg.c(new j97(xqaVar, vv8Var, null, null, null)), new rt6(this, l97Var, (byte) 5));
    }

    public final g06 m(l97 l97Var) {
        q(l97Var);
        this.e.getClass();
        return wtg.c(new vra(-6));
    }

    public final void n(l97 l97Var) {
        q(l97Var);
        this.e.getClass();
    }

    public final wsa o(l97 l97Var, up9 up9Var, final int i, final long j) {
        q(l97Var);
        this.e.getClass();
        return ufe.m0(hoh.p(up9Var), new nz() { // from class: i97
            @Override // nz
            public final vk6 apply(Object obj) {
                return wtg.c(new m97((List) obj, i, j));
            }
        });
    }

    public final void p() {
        boolean z;
        flf.f("MediaSessionImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + ufe.a + "] [" + y57.b() + "]");
        synchronized (this.a) {
            if (this.v) {
                return;
            }
            this.v = true;
            ja7 ja7Var = this.d;
            pt6 pt6Var = ja7Var.a;
            if (pt6Var != null) {
                ja7Var.removeCallbacks(pt6Var);
                ja7Var.a = null;
            }
            this.l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
            } catch (Exception e) {
                flf.h("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (this.l.getLooper().getThread().isAlive()) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                ufe.c0(this.l, new pt6((Object) this, (Object) atomicBoolean, (Object) countDownLatch, (byte) 15));
                z = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                if (z && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        this.h.n0();
                        this.g.T();
                        return;
                    } catch (RuntimeException e2) {
                        flf.h("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
                        return;
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
    }

    public final l97 q(l97 l97Var) {
        l97 e;
        return (this.x && j(l97Var) && (e = e()) != null) ? e : l97Var;
    }

    public final void r() {
        long j = this.w;
        Handler handler = this.l;
        ga7 ga7Var = this.n;
        handler.removeCallbacks(ga7Var);
        if (!this.q || j <= 0) {
            return;
        }
        if (this.t.g() || this.t.f()) {
            handler.postDelayed(ga7Var, j);
        }
    }

    public final void s(l97 l97Var, j97 j97Var) {
        if (h(l97Var)) {
            j97Var.getClass();
            this.x = true;
            r06 r06Var = j97Var.d;
            n97 n97Var = this.k;
            if (r06Var == null) {
                ma7 ma7Var = n97Var.a;
                ma7Var.t();
                r06Var = ma7Var.z;
            }
            boolean isEmpty = r06Var.isEmpty();
            eb7 eb7Var = this.h;
            if (isEmpty) {
                r06 r06Var2 = j97Var.c;
                if (r06Var2 == null) {
                    ma7 ma7Var2 = n97Var.a;
                    ma7Var2.t();
                    r06Var2 = ma7Var2.y;
                }
                eb7Var.x = r06Var2;
            } else {
                eb7Var.y = r06Var;
                eb7Var.p0();
            }
            xqa xqaVar = j97Var.a;
            vv8 vv8Var = j97Var.b;
            byte b = 0;
            boolean z = eb7Var.A.a(17) != vv8Var.a(17);
            eb7Var.z = xqaVar;
            eb7Var.A = vv8Var;
            if (!eb7Var.y.isEmpty()) {
                eb7Var.p0();
            }
            ma7 ma7Var3 = eb7Var.j;
            if (z) {
                ma7Var3.t();
                eb7Var.m0(new ya7(eb7Var, ma7Var3.t, b));
            } else {
                ma7Var3.t();
                eb7Var.q0(ma7Var3.t);
            }
        }
    }

    public final void t() {
        if (Looper.myLooper() == this.l.getLooper()) {
            return;
        }
        ujd.b("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
