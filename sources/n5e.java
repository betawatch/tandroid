// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class n5e implements ServiceConnection {
    public final rk0 a;
    public final z5e b;
    public final z5e c;
    public final /* synthetic */ qk0 d;

    public n5e(qk0 qk0Var, rk0 rk0Var) {
        this.d = qk0Var;
        g3e g3eVar = qk0Var.B;
        this.b = new z5e(g3eVar);
        this.c = new z5e(g3eVar);
        this.a = rk0Var;
    }

    public final Long a(boolean z) {
        if (z) {
            z5e z5eVar = this.b;
            if (z5eVar.b) {
                long a = z5eVar.a.a();
                if (!z5eVar.b) {
                    w5c.h("This stopwatch is already stopped.");
                    return null;
                }
                z5eVar.b = false;
                long j = (a - z5eVar.d) + z5eVar.c;
                z5eVar.c = j;
                return Long.valueOf(j / 1000000);
            }
        } else {
            z5e z5eVar2 = this.c;
            if (z5eVar2.b) {
                long a2 = z5eVar2.a.a();
                if (z5eVar2.b) {
                    z5eVar2.b = false;
                    long j2 = (a2 - z5eVar2.d) + z5eVar2.c;
                    z5eVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                w5c.h("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(bl0 bl0Var, int i, String str, boolean z) {
        try {
            abf s = tbf.s();
            int i2 = bl0Var.a;
            s.b();
            tbf.r((tbf) s.b, i2);
            String str2 = bl0Var.c;
            s.b();
            tbf.o((tbf) s.b, str2);
            s.b();
            tbf.q((tbf) s.b, i);
            if (str != null) {
                s.b();
                tbf.n((tbf) s.b, str);
            }
            Long a = a(z);
            qk0 qk0Var = this.d;
            if (!z) {
                cif p = nif.p();
                p.b();
                nif.n((nif) p.b, (tbf) s.a());
                if (a != null) {
                    long longValue = a.longValue();
                    p.b();
                    nif.o((nif) p.b, longValue);
                }
                qk0Var.h.O((nif) p.a());
                return;
            }
            jjf r = rjf.r();
            r.c(false);
            r.d();
            if (a != null) {
                long longValue2 = a.longValue();
                r.b();
                rjf.p((rjf) r.b, longValue2);
            }
            h9f u = t9f.u();
            u.c(s);
            u.b();
            t9f.t((t9f) u.b, 6);
            u.d(r);
            qk0Var.h((t9f) u.a());
        } catch (Throwable th) {
            o9e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(bl0 bl0Var) {
        qk0 qk0Var = this.d;
        synchronized (qk0Var.a) {
            if (qk0Var.b == 3) {
                return;
            }
            try {
                this.a.a(bl0Var);
            } catch (Throwable th) {
                o9e.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        o9e.h("BillingClient", "Billing service died.");
        try {
            qk0 qk0Var = this.d;
            boolean q = qk0.q(qk0Var);
            s8b s8bVar = qk0Var.h;
            if (q) {
                h9f u = t9f.u();
                u.b();
                t9f.t((t9f) u.b, 6);
                abf s = tbf.s();
                s.b();
                tbf.q((tbf) s.b, j38.u1);
                u.c(s);
                jjf r = rjf.r();
                r.c(false);
                r.d();
                u.d(r);
                s8bVar.J((t9f) u.a());
            } else {
                s8bVar.N(jcf.n());
            }
        } catch (Throwable th) {
            o9e.i("BillingClient", "Unable to log.", th);
        }
        qk0 qk0Var2 = this.d;
        synchronized (qk0Var2.a) {
            if (qk0Var2.b == 3 || qk0Var2.b == 0) {
                return;
            }
            qk0Var2.k(0);
            qk0Var2.m();
            try {
                this.a.b();
            } catch (Throwable th2) {
                o9e.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        z0e o0eVar;
        o9e.g("BillingClient", "Billing service connected.");
        qk0 qk0Var = this.d;
        synchronized (qk0Var.a) {
            if (qk0Var.b == 3) {
                return;
            }
            int i = y0e.b;
            if (iBinder == null) {
                o0eVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                o0eVar = queryLocalInterface instanceof z0e ? (z0e) queryLocalInterface : new o0e(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
            }
            qk0Var.i = o0eVar;
            if (qk0.f(new ou7(this, (byte) 3), 30000L, new f5e(this, (byte) 0), qk0Var.r(), qk0Var.e()) == null) {
                bl0 u = qk0Var.u();
                qk0Var.j(25, u);
                c(u);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        o9e.h("BillingClient", "Billing service disconnected.");
        try {
            qk0 qk0Var = this.d;
            boolean q = qk0.q(qk0Var);
            s8b s8bVar = qk0Var.h;
            if (q) {
                h9f u = t9f.u();
                u.b();
                t9f.t((t9f) u.b, 6);
                abf s = tbf.s();
                s.b();
                tbf.q((tbf) s.b, j38.t1);
                u.c(s);
                jjf r = rjf.r();
                r.c(false);
                r.d();
                u.d(r);
                s8bVar.J((t9f) u.a());
            } else {
                s8bVar.P(cjf.n());
            }
        } catch (Throwable th) {
            o9e.i("BillingClient", "Unable to log.", th);
        }
        z5e z5eVar = this.c;
        z5eVar.c = 0L;
        z5eVar.b = false;
        z5eVar.a();
        qk0 qk0Var2 = this.d;
        synchronized (qk0Var2.a) {
            if (qk0Var2.b == 3) {
                return;
            }
            qk0Var2.k(0);
            try {
                this.a.b();
            } catch (Throwable th2) {
                o9e.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }
}
