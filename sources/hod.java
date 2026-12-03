// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class hod implements ServiceConnection {
    public final ti0 a;
    public final tod b;
    public final tod c;
    public final int d;
    public final /* synthetic */ si0 e;

    public hod(si0 si0Var, ti0 ti0Var, int i) {
        this.e = si0Var;
        yld yldVar = si0Var.B;
        this.b = new tod(yldVar);
        this.c = new tod(yldVar);
        this.a = ti0Var;
        this.d = i;
    }

    public final Long a(boolean z) {
        if (z) {
            tod todVar = this.b;
            if (todVar.b) {
                long a = todVar.a.a();
                if (!todVar.b) {
                    knb.g("This stopwatch is already stopped.");
                    return null;
                }
                todVar.b = false;
                long j = (a - todVar.d) + todVar.c;
                todVar.c = j;
                return Long.valueOf(j / 1000000);
            }
        } else {
            tod todVar2 = this.c;
            if (todVar2.b) {
                long a2 = todVar2.a.a();
                if (todVar2.b) {
                    todVar2.b = false;
                    long j2 = (a2 - todVar2.d) + todVar2.c;
                    todVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                knb.g("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(ej0 ej0Var, int i, String str, boolean z) {
        try {
            ute s = nue.s();
            int i2 = ej0Var.a;
            s.b();
            nue.r((nue) s.b, i2);
            String str2 = ej0Var.c;
            s.b();
            nue.o((nue) s.b, str2);
            s.b();
            nue.q((nue) s.b, i);
            if (str != null) {
                s.b();
                nue.n((nue) s.b, str);
            }
            Long a = a(z);
            si0 si0Var = this.e;
            if (!z) {
                w0f p = h1f.p();
                p.b();
                h1f.n((h1f) p.b, (nue) s.a());
                if (a != null) {
                    long longValue = a.longValue();
                    p.b();
                    h1f.o((h1f) p.b, longValue);
                }
                si0Var.h.F((h1f) p.a());
                return;
            }
            d2f r = l2f.r();
            int i3 = this.d;
            r.c(i3 > 0);
            r.d(i3);
            if (a != null) {
                long longValue2 = a.longValue();
                r.b();
                l2f.p((l2f) r.b, longValue2);
            }
            bse u = nse.u();
            u.c(s);
            u.b();
            nse.t((nse) u.b, 6);
            u.d(r);
            si0Var.h((nse) u.a());
        } catch (Throwable th) {
            hsd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(ej0 ej0Var) {
        si0 si0Var = this.e;
        synchronized (si0Var.a) {
            if (si0Var.b == 3) {
                return;
            }
            try {
                this.a.a(ej0Var);
            } catch (Throwable th) {
                hsd.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        hsd.h("BillingClient", "Billing service died.");
        try {
            si0 si0Var = this.e;
            boolean q = si0.q(si0Var);
            qib qibVar = si0Var.h;
            if (q) {
                bse u = nse.u();
                u.b();
                nse.t((nse) u.b, 6);
                ute s = nue.s();
                s.b();
                nue.q((nue) s.b, es7.u1);
                u.c(s);
                d2f r = l2f.r();
                int i = this.d;
                r.c(i > 0);
                r.d(i);
                u.d(r);
                qibVar.y((nse) u.a());
            } else {
                qibVar.C(dve.n());
            }
        } catch (Throwable th) {
            hsd.i("BillingClient", "Unable to log.", th);
        }
        si0 si0Var2 = this.e;
        synchronized (si0Var2.a) {
            if (si0Var2.b == 3 || si0Var2.b == 0) {
                return;
            }
            si0Var2.k(0);
            si0Var2.m();
            try {
                this.a.b();
            } catch (Throwable th2) {
                hsd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        pjd ejdVar;
        hsd.g("BillingClient", "Billing service connected.");
        si0 si0Var = this.e;
        synchronized (si0Var.a) {
            if (si0Var.b == 3) {
                return;
            }
            int i = ojd.b;
            if (iBinder == null) {
                ejdVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                ejdVar = queryLocalInterface instanceof pjd ? (pjd) queryLocalInterface : new ejd(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
            }
            si0Var.i = ejdVar;
            if (si0.f(new yk7(this, (byte) 3), 30000L, new aod(this, (byte) 0), si0Var.r(), si0Var.e()) == null) {
                int i2 = this.d;
                ej0 u = si0Var.u();
                si0Var.j(25, i2, u);
                c(u);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        hsd.h("BillingClient", "Billing service disconnected.");
        try {
            si0 si0Var = this.e;
            boolean q = si0.q(si0Var);
            qib qibVar = si0Var.h;
            if (q) {
                bse u = nse.u();
                u.b();
                nse.t((nse) u.b, 6);
                ute s = nue.s();
                s.b();
                nue.q((nue) s.b, es7.t1);
                u.c(s);
                d2f r = l2f.r();
                int i = this.d;
                r.c(i > 0);
                r.d(i);
                u.d(r);
                qibVar.y((nse) u.a());
            } else {
                qibVar.H(w1f.n());
            }
        } catch (Throwable th) {
            hsd.i("BillingClient", "Unable to log.", th);
        }
        tod todVar = this.c;
        todVar.c = 0L;
        todVar.b = false;
        todVar.a();
        si0 si0Var2 = this.e;
        synchronized (si0Var2.a) {
            if (si0Var2.b == 3) {
                return;
            }
            si0Var2.k(0);
            try {
                this.a.b();
            } catch (Throwable th2) {
                hsd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }
}
