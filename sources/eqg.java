// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class eqg implements ServiceConnection {
    public final oj0 a;
    public final qqg b;
    public final qqg c;
    public final /* synthetic */ nj0 d;

    public eqg(nj0 nj0Var, oj0 oj0Var) {
        this.d = nj0Var;
        zng zngVar = nj0Var.B;
        this.b = new qqg(zngVar);
        this.c = new qqg(zngVar);
        this.a = oj0Var;
    }

    public final Long a(boolean z) {
        if (z) {
            qqg qqgVar = this.b;
            if (qqgVar.b) {
                long a = qqgVar.a.a();
                if (!qqgVar.b) {
                    fce.b("This stopwatch is already stopped.");
                    return null;
                }
                qqgVar.b = false;
                long j = (a - qqgVar.d) + qqgVar.c;
                qqgVar.c = j;
                return Long.valueOf(j / 1000000);
            }
        } else {
            qqg qqgVar2 = this.c;
            if (qqgVar2.b) {
                long a2 = qqgVar2.a.a();
                if (qqgVar2.b) {
                    qqgVar2.b = false;
                    long j2 = (a2 - qqgVar2.d) + qqgVar2.c;
                    qqgVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                fce.b("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(yj0 yj0Var, int i, String str, boolean z) {
        try {
            ovh s = hwh.s();
            int i2 = yj0Var.a;
            s.b();
            hwh.r((hwh) s.b, i2);
            String str2 = yj0Var.c;
            s.b();
            hwh.o((hwh) s.b, str2);
            s.b();
            hwh.q((hwh) s.b, i);
            if (str != null) {
                s.b();
                hwh.n((hwh) s.b, str);
            }
            Long a = a(z);
            nj0 nj0Var = this.d;
            if (!z) {
                r2i p = c3i.p();
                p.b();
                c3i.n((c3i) p.b, (hwh) s.a());
                if (a != null) {
                    long longValue = a.longValue();
                    p.b();
                    c3i.o((c3i) p.b, longValue);
                }
                nj0Var.h.n((c3i) p.a());
                return;
            }
            x3i r = f4i.r();
            r.c(false);
            r.d();
            if (a != null) {
                long longValue2 = a.longValue();
                r.b();
                f4i.p((f4i) r.b, longValue2);
            }
            vth u = huh.u();
            u.c(s);
            u.b();
            huh.t((huh) u.b, 6);
            u.d(r);
            nj0Var.h((huh) u.a());
        } catch (Throwable th) {
            fug.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(yj0 yj0Var) {
        nj0 nj0Var = this.d;
        synchronized (nj0Var.a) {
            if (nj0Var.b == 3) {
                return;
            }
            try {
                this.a.a(yj0Var);
            } catch (Throwable th) {
                fug.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        fug.h("BillingClient", "Billing service died.");
        try {
            nj0 nj0Var = this.d;
            boolean q = nj0.q(nj0Var);
            ubg ubgVar = nj0Var.h;
            if (q) {
                vth u = huh.u();
                u.b();
                huh.t((huh) u.b, 6);
                ovh s = hwh.s();
                s.b();
                hwh.q((hwh) s.b, jq7.u1);
                u.c(s);
                x3i r = f4i.r();
                r.c(false);
                r.d();
                u.d(r);
                ubgVar.h((huh) u.a());
            } else {
                ubgVar.l(xwh.n());
            }
        } catch (Throwable th) {
            fug.i("BillingClient", "Unable to log.", th);
        }
        nj0 nj0Var2 = this.d;
        synchronized (nj0Var2.a) {
            if (nj0Var2.b == 3 || nj0Var2.b == 0) {
                return;
            }
            nj0Var2.k(0);
            nj0Var2.m();
            try {
                this.a.b();
            } catch (Throwable th2) {
                fug.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        qlg flgVar;
        fug.g("BillingClient", "Billing service connected.");
        nj0 nj0Var = this.d;
        synchronized (nj0Var.a) {
            if (nj0Var.b == 3) {
                return;
            }
            int i = plg.b;
            if (iBinder == null) {
                flgVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                flgVar = queryLocalInterface instanceof qlg ? (qlg) queryLocalInterface : new flg(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
            }
            nj0Var.i = flgVar;
            if (nj0.f(new rh7(this, (byte) 3), 30000L, new g9g(this, (byte) 10), nj0Var.r(), nj0Var.e()) == null) {
                yj0 u = nj0Var.u();
                nj0Var.j(25, u);
                c(u);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        fug.h("BillingClient", "Billing service disconnected.");
        try {
            nj0 nj0Var = this.d;
            boolean q = nj0.q(nj0Var);
            ubg ubgVar = nj0Var.h;
            if (q) {
                vth u = huh.u();
                u.b();
                huh.t((huh) u.b, 6);
                ovh s = hwh.s();
                s.b();
                hwh.q((hwh) s.b, jq7.t1);
                u.c(s);
                x3i r = f4i.r();
                r.c(false);
                r.d();
                u.d(r);
                ubgVar.h((huh) u.a());
            } else {
                ubgVar.o(q3i.n());
            }
        } catch (Throwable th) {
            fug.i("BillingClient", "Unable to log.", th);
        }
        qqg qqgVar = this.c;
        qqgVar.c = 0L;
        qqgVar.b = false;
        qqgVar.a();
        nj0 nj0Var2 = this.d;
        synchronized (nj0Var2.a) {
            if (nj0Var2.b == 3) {
                return;
            }
            nj0Var2.k(0);
            try {
                this.a.b();
            } catch (Throwable th2) {
                fug.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }
}
