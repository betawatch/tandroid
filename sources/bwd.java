// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class bwd implements ServiceConnection {
    public final fj0 a;
    public final nwd b;
    public final nwd c;
    public final /* synthetic */ ej0 d;

    public bwd(ej0 ej0Var, fj0 fj0Var) {
        this.d = ej0Var;
        std stdVar = ej0Var.B;
        this.b = new nwd(stdVar);
        this.c = new nwd(stdVar);
        this.a = fj0Var;
    }

    public final Long a(boolean z) {
        if (z) {
            nwd nwdVar = this.b;
            if (nwdVar.b) {
                long a = nwdVar.a.a();
                if (!nwdVar.b) {
                    cub.b("This stopwatch is already stopped.");
                    return null;
                }
                nwdVar.b = false;
                long j = (a - nwdVar.d) + nwdVar.c;
                nwdVar.c = j;
                return Long.valueOf(j / 1000000);
            }
        } else {
            nwd nwdVar2 = this.c;
            if (nwdVar2.b) {
                long a2 = nwdVar2.a.a();
                if (nwdVar2.b) {
                    nwdVar2.b = false;
                    long j2 = (a2 - nwdVar2.d) + nwdVar2.c;
                    nwdVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                cub.b("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(pj0 pj0Var, int i, String str, boolean z) {
        try {
            o1f s = h2f.s();
            int i2 = pj0Var.a;
            s.b();
            h2f.r((h2f) s.b, i2);
            String str2 = pj0Var.c;
            s.b();
            h2f.o((h2f) s.b, str2);
            s.b();
            h2f.q((h2f) s.b, i);
            if (str != null) {
                s.b();
                h2f.n((h2f) s.b, str);
            }
            Long a = a(z);
            ej0 ej0Var = this.d;
            if (!z) {
                r8f p = c9f.p();
                p.b();
                c9f.n((c9f) p.b, (h2f) s.a());
                if (a != null) {
                    long longValue = a.longValue();
                    p.b();
                    c9f.o((c9f) p.b, longValue);
                }
                ej0Var.h.I((c9f) p.a());
                return;
            }
            y9f r = gaf.r();
            r.c(false);
            r.d();
            if (a != null) {
                long longValue2 = a.longValue();
                r.b();
                gaf.p((gaf) r.b, longValue2);
            }
            vze u = h0f.u();
            u.c(s);
            u.b();
            h0f.t((h0f) u.b, 6);
            u.d(r);
            ej0Var.h((h0f) u.a());
        } catch (Throwable th) {
            d0e.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(pj0 pj0Var) {
        ej0 ej0Var = this.d;
        synchronized (ej0Var.a) {
            if (ej0Var.b == 3) {
                return;
            }
            try {
                this.a.a(pj0Var);
            } catch (Throwable th) {
                d0e.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        d0e.h("BillingClient", "Billing service died.");
        try {
            ej0 ej0Var = this.d;
            boolean q = ej0.q(ej0Var);
            zob zobVar = ej0Var.h;
            if (q) {
                vze u = h0f.u();
                u.b();
                h0f.t((h0f) u.b, 6);
                o1f s = h2f.s();
                s.b();
                h2f.q((h2f) s.b, xw7.u1);
                u.c(s);
                y9f r = gaf.r();
                r.c(false);
                r.d();
                u.d(r);
                zobVar.D((h0f) u.a());
            } else {
                zobVar.H(x2f.n());
            }
        } catch (Throwable th) {
            d0e.i("BillingClient", "Unable to log.", th);
        }
        ej0 ej0Var2 = this.d;
        synchronized (ej0Var2.a) {
            if (ej0Var2.b == 3 || ej0Var2.b == 0) {
                return;
            }
            ej0Var2.k(0);
            ej0Var2.m();
            try {
                this.a.b();
            } catch (Throwable th2) {
                d0e.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        jrd yqdVar;
        d0e.g("BillingClient", "Billing service connected.");
        ej0 ej0Var = this.d;
        synchronized (ej0Var.a) {
            if (ej0Var.b == 3) {
                return;
            }
            int i = ird.b;
            if (iBinder == null) {
                yqdVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                yqdVar = queryLocalInterface instanceof jrd ? (jrd) queryLocalInterface : new yqd(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
            }
            ej0Var.i = yqdVar;
            if (ej0.f(new no7(this, (byte) 3), 30000L, new uvd(this, (byte) 0), ej0Var.r(), ej0Var.e()) == null) {
                pj0 u = ej0Var.u();
                ej0Var.j(25, u);
                c(u);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        d0e.h("BillingClient", "Billing service disconnected.");
        try {
            ej0 ej0Var = this.d;
            boolean q = ej0.q(ej0Var);
            zob zobVar = ej0Var.h;
            if (q) {
                vze u = h0f.u();
                u.b();
                h0f.t((h0f) u.b, 6);
                o1f s = h2f.s();
                s.b();
                h2f.q((h2f) s.b, xw7.t1);
                u.c(s);
                y9f r = gaf.r();
                r.c(false);
                r.d();
                u.d(r);
                zobVar.D((h0f) u.a());
            } else {
                zobVar.J(r9f.n());
            }
        } catch (Throwable th) {
            d0e.i("BillingClient", "Unable to log.", th);
        }
        nwd nwdVar = this.c;
        nwdVar.c = 0L;
        nwdVar.b = false;
        nwdVar.a();
        ej0 ej0Var2 = this.d;
        synchronized (ej0Var2.a) {
            if (ej0Var2.b == 3) {
                return;
            }
            ej0Var2.k(0);
            try {
                this.a.b();
            } catch (Throwable th2) {
                d0e.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }
}
