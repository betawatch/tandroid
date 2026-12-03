// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class god implements ServiceConnection {
    public final ui0 a;
    public final sod b;
    public final sod c;
    public final int d;
    public final /* synthetic */ ti0 e;

    public god(ti0 ti0Var, ui0 ui0Var, int i) {
        this.e = ti0Var;
        xld xldVar = ti0Var.B;
        this.b = new sod(xldVar);
        this.c = new sod(xldVar);
        this.a = ui0Var;
        this.d = i;
    }

    public final Long a(boolean z) {
        if (z) {
            sod sodVar = this.b;
            if (sodVar.b) {
                long a = sodVar.a.a();
                if (!sodVar.b) {
                    knb.g("This stopwatch is already stopped.");
                    return null;
                }
                sodVar.b = false;
                long j = (a - sodVar.d) + sodVar.c;
                sodVar.c = j;
                return Long.valueOf(j / 1000000);
            }
        } else {
            sod sodVar2 = this.c;
            if (sodVar2.b) {
                long a2 = sodVar2.a.a();
                if (sodVar2.b) {
                    sodVar2.b = false;
                    long j2 = (a2 - sodVar2.d) + sodVar2.c;
                    sodVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                knb.g("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(fj0 fj0Var, int i, String str, boolean z) {
        try {
            tte s = mue.s();
            int i2 = fj0Var.a;
            s.b();
            mue.r((mue) s.b, i2);
            String str2 = fj0Var.c;
            s.b();
            mue.o((mue) s.b, str2);
            s.b();
            mue.q((mue) s.b, i);
            if (str != null) {
                s.b();
                mue.n((mue) s.b, str);
            }
            Long a = a(z);
            ti0 ti0Var = this.e;
            if (!z) {
                v0f p = g1f.p();
                p.b();
                g1f.n((g1f) p.b, (mue) s.a());
                if (a != null) {
                    long longValue = a.longValue();
                    p.b();
                    g1f.o((g1f) p.b, longValue);
                }
                ti0Var.h.F((g1f) p.a());
                return;
            }
            c2f r = k2f.r();
            int i3 = this.d;
            r.c(i3 > 0);
            r.d(i3);
            if (a != null) {
                long longValue2 = a.longValue();
                r.b();
                k2f.p((k2f) r.b, longValue2);
            }
            ase u = mse.u();
            u.c(s);
            u.b();
            mse.t((mse) u.b, 6);
            u.d(r);
            ti0Var.h((mse) u.a());
        } catch (Throwable th) {
            gsd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(fj0 fj0Var) {
        ti0 ti0Var = this.e;
        synchronized (ti0Var.a) {
            if (ti0Var.b == 3) {
                return;
            }
            try {
                this.a.a(fj0Var);
            } catch (Throwable th) {
                gsd.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        gsd.h("BillingClient", "Billing service died.");
        try {
            ti0 ti0Var = this.e;
            boolean q = ti0.q(ti0Var);
            qib qibVar = ti0Var.h;
            if (q) {
                ase u = mse.u();
                u.b();
                mse.t((mse) u.b, 6);
                tte s = mue.s();
                s.b();
                mue.q((mue) s.b, es7.u1);
                u.c(s);
                c2f r = k2f.r();
                int i = this.d;
                r.c(i > 0);
                r.d(i);
                u.d(r);
                qibVar.y((mse) u.a());
            } else {
                qibVar.C(cve.n());
            }
        } catch (Throwable th) {
            gsd.i("BillingClient", "Unable to log.", th);
        }
        ti0 ti0Var2 = this.e;
        synchronized (ti0Var2.a) {
            if (ti0Var2.b == 3 || ti0Var2.b == 0) {
                return;
            }
            ti0Var2.k(0);
            ti0Var2.m();
            try {
                this.a.b();
            } catch (Throwable th2) {
                gsd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ojd djdVar;
        gsd.g("BillingClient", "Billing service connected.");
        ti0 ti0Var = this.e;
        synchronized (ti0Var.a) {
            if (ti0Var.b == 3) {
                return;
            }
            int i = njd.b;
            if (iBinder == null) {
                djdVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                djdVar = queryLocalInterface instanceof ojd ? (ojd) queryLocalInterface : new djd(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
            }
            ti0Var.i = djdVar;
            if (ti0.f(new yk7(this, (byte) 3), 30000L, new znd(this, (byte) 0), ti0Var.r(), ti0Var.e()) == null) {
                int i2 = this.d;
                fj0 u = ti0Var.u();
                ti0Var.j(25, i2, u);
                c(u);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        gsd.h("BillingClient", "Billing service disconnected.");
        try {
            ti0 ti0Var = this.e;
            boolean q = ti0.q(ti0Var);
            qib qibVar = ti0Var.h;
            if (q) {
                ase u = mse.u();
                u.b();
                mse.t((mse) u.b, 6);
                tte s = mue.s();
                s.b();
                mue.q((mue) s.b, es7.t1);
                u.c(s);
                c2f r = k2f.r();
                int i = this.d;
                r.c(i > 0);
                r.d(i);
                u.d(r);
                qibVar.y((mse) u.a());
            } else {
                qibVar.H(v1f.n());
            }
        } catch (Throwable th) {
            gsd.i("BillingClient", "Unable to log.", th);
        }
        sod sodVar = this.c;
        sodVar.c = 0L;
        sodVar.b = false;
        sodVar.a();
        ti0 ti0Var2 = this.e;
        synchronized (ti0Var2.a) {
            if (ti0Var2.b == 3) {
                return;
            }
            ti0Var2.k(0);
            try {
                this.a.b();
            } catch (Throwable th2) {
                gsd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }
}
