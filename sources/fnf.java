// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fnf implements ServiceConnection {
    public final ok0 a;
    public final rnf b;
    public final rnf c;
    public final /* synthetic */ nk0 d;

    public fnf(nk0 nk0Var, ok0 ok0Var) {
        this.d = nk0Var;
        ykf ykfVar = nk0Var.B;
        this.b = new rnf(ykfVar);
        this.c = new rnf(ykfVar);
        this.a = ok0Var;
    }

    public final Long a(boolean z) {
        if (z) {
            rnf rnfVar = this.b;
            if (rnfVar.b) {
                long a = rnfVar.a.a();
                if (!rnfVar.b) {
                    ujd.b("This stopwatch is already stopped.");
                    return null;
                }
                rnfVar.b = false;
                long j = (a - rnfVar.d) + rnfVar.c;
                rnfVar.c = j;
                return Long.valueOf(j / 1000000);
            }
        } else {
            rnf rnfVar2 = this.c;
            if (rnfVar2.b) {
                long a2 = rnfVar2.a.a();
                if (rnfVar2.b) {
                    rnfVar2.b = false;
                    long j2 = (a2 - rnfVar2.d) + rnfVar2.c;
                    rnfVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                ujd.b("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(yk0 yk0Var, int i, String str, boolean z) {
        try {
            rsg s = ktg.s();
            int i2 = yk0Var.a;
            s.b();
            ktg.r((ktg) s.b, i2);
            String str2 = yk0Var.c;
            s.b();
            ktg.o((ktg) s.b, str2);
            s.b();
            ktg.q((ktg) s.b, i);
            if (str != null) {
                s.b();
                ktg.n((ktg) s.b, str);
            }
            Long a = a(z);
            nk0 nk0Var = this.d;
            if (!z) {
                tzg p = e0h.p();
                p.b();
                e0h.n((e0h) p.b, (ktg) s.a());
                if (a != null) {
                    long longValue = a.longValue();
                    p.b();
                    e0h.o((e0h) p.b, longValue);
                }
                nk0Var.h.N((e0h) p.a());
                return;
            }
            a1h r = i1h.r();
            r.c(false);
            r.d();
            if (a != null) {
                long longValue2 = a.longValue();
                r.b();
                i1h.p((i1h) r.b, longValue2);
            }
            yqg u = krg.u();
            u.c(s);
            u.b();
            krg.t((krg) u.b, 6);
            u.d(r);
            nk0Var.h((krg) u.a());
        } catch (Throwable th) {
            grf.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(yk0 yk0Var) {
        nk0 nk0Var = this.d;
        synchronized (nk0Var.a) {
            if (nk0Var.b == 3) {
                return;
            }
            try {
                this.a.a(yk0Var);
            } catch (Throwable th) {
                grf.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        grf.h("BillingClient", "Billing service died.");
        try {
            nk0 nk0Var = this.d;
            boolean q = nk0.q(nk0Var);
            m7b m7bVar = nk0Var.h;
            if (q) {
                yqg u = krg.u();
                u.b();
                krg.t((krg) u.b, 6);
                rsg s = ktg.s();
                s.b();
                ktg.q((ktg) s.b, q28.u1);
                u.c(s);
                a1h r = i1h.r();
                r.c(false);
                r.d();
                u.d(r);
                m7bVar.I((krg) u.a());
            } else {
                m7bVar.M(aug.n());
            }
        } catch (Throwable th) {
            grf.i("BillingClient", "Unable to log.", th);
        }
        nk0 nk0Var2 = this.d;
        synchronized (nk0Var2.a) {
            if (nk0Var2.b == 3 || nk0Var2.b == 0) {
                return;
            }
            nk0Var2.k(0);
            nk0Var2.m();
            try {
                this.a.b();
            } catch (Throwable th2) {
                grf.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        rif gifVar;
        grf.g("BillingClient", "Billing service connected.");
        nk0 nk0Var = this.d;
        synchronized (nk0Var.a) {
            if (nk0Var.b == 3) {
                return;
            }
            int i = qif.b;
            if (iBinder == null) {
                gifVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                gifVar = queryLocalInterface instanceof rif ? (rif) queryLocalInterface : new gif(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
            }
            nk0Var.i = gifVar;
            if (nk0.f(new wt7(this, (byte) 3), 30000L, new xmf(this, (byte) 0), nk0Var.r(), nk0Var.e()) == null) {
                yk0 u = nk0Var.u();
                nk0Var.j(25, u);
                c(u);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        grf.h("BillingClient", "Billing service disconnected.");
        try {
            nk0 nk0Var = this.d;
            boolean q = nk0.q(nk0Var);
            m7b m7bVar = nk0Var.h;
            if (q) {
                yqg u = krg.u();
                u.b();
                krg.t((krg) u.b, 6);
                rsg s = ktg.s();
                s.b();
                ktg.q((ktg) s.b, q28.t1);
                u.c(s);
                a1h r = i1h.r();
                r.c(false);
                r.d();
                u.d(r);
                m7bVar.I((krg) u.a());
            } else {
                m7bVar.O(t0h.n());
            }
        } catch (Throwable th) {
            grf.i("BillingClient", "Unable to log.", th);
        }
        rnf rnfVar = this.c;
        rnfVar.c = 0L;
        rnfVar.b = false;
        rnfVar.a();
        nk0 nk0Var2 = this.d;
        synchronized (nk0Var2.a) {
            if (nk0Var2.b == 3) {
                return;
            }
            nk0Var2.k(0);
            try {
                this.a.b();
            } catch (Throwable th2) {
                grf.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }
}
