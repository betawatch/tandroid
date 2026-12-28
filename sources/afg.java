// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class afg implements ServiceConnection {
    public final vj0 a;
    public final mfg b;
    public final mfg c;
    public final /* synthetic */ uj0 d;

    public afg(uj0 uj0Var, vj0 vj0Var) {
        this.d = uj0Var;
        vcg vcgVar = uj0Var.B;
        this.b = new mfg(vcgVar);
        this.c = new mfg(vcgVar);
        this.a = vj0Var;
    }

    public final Long a(boolean z) {
        if (z) {
            mfg mfgVar = this.b;
            if (mfgVar.b) {
                long a = mfgVar.a.a();
                if (!mfgVar.b) {
                    vce.b("This stopwatch is already stopped.");
                    return null;
                }
                mfgVar.b = false;
                long j = (a - mfgVar.d) + mfgVar.c;
                mfgVar.c = j;
                return Long.valueOf(j / 1000000);
            }
        } else {
            mfg mfgVar2 = this.c;
            if (mfgVar2.b) {
                long a2 = mfgVar2.a.a();
                if (mfgVar2.b) {
                    mfgVar2.b = false;
                    long j2 = (a2 - mfgVar2.d) + mfgVar2.c;
                    mfgVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                vce.b("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(fk0 fk0Var, int i, String str, boolean z) {
        try {
            nkh s = glh.s();
            int i2 = fk0Var.a;
            s.b();
            glh.r((glh) s.b, i2);
            String str2 = fk0Var.c;
            s.b();
            glh.o((glh) s.b, str2);
            s.b();
            glh.q((glh) s.b, i);
            if (str != null) {
                s.b();
                glh.n((glh) s.b, str);
            }
            Long a = a(z);
            uj0 uj0Var = this.d;
            if (!z) {
                prh p = ash.p();
                p.b();
                ash.n((ash) p.b, (glh) s.a());
                if (a != null) {
                    long longValue = a.longValue();
                    p.b();
                    ash.o((ash) p.b, longValue);
                }
                uj0Var.h.r1((ash) p.a());
                return;
            }
            wsh r = eth.r();
            r.c(false);
            r.d();
            if (a != null) {
                long longValue2 = a.longValue();
                r.b();
                eth.p((eth) r.b, longValue2);
            }
            uih u = gjh.u();
            u.c(s);
            u.b();
            gjh.t((gjh) u.b, 6);
            u.d(r);
            uj0Var.h((gjh) u.a());
        } catch (Throwable th) {
            djg.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(fk0 fk0Var) {
        uj0 uj0Var = this.d;
        synchronized (uj0Var.a) {
            if (uj0Var.b == 3) {
                return;
            }
            try {
                this.a.a(fk0Var);
            } catch (Throwable th) {
                djg.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        djg.h("BillingClient", "Billing service died.");
        try {
            uj0 uj0Var = this.d;
            boolean q = uj0.q(uj0Var);
            cj9 cj9Var = uj0Var.h;
            if (q) {
                uih u = gjh.u();
                u.b();
                gjh.t((gjh) u.b, 6);
                nkh s = glh.s();
                s.b();
                glh.q((glh) s.b, yv7.u1);
                u.c(s);
                wsh r = eth.r();
                r.c(false);
                r.d();
                u.d(r);
                cj9Var.X0((gjh) u.a());
            } else {
                cj9Var.q1(wlh.n());
            }
        } catch (Throwable th) {
            djg.i("BillingClient", "Unable to log.", th);
        }
        uj0 uj0Var2 = this.d;
        synchronized (uj0Var2.a) {
            if (uj0Var2.b == 3 || uj0Var2.b == 0) {
                return;
            }
            uj0Var2.k(0);
            uj0Var2.m();
            try {
                this.a.b();
            } catch (Throwable th2) {
                djg.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        nag cagVar;
        djg.g("BillingClient", "Billing service connected.");
        uj0 uj0Var = this.d;
        synchronized (uj0Var.a) {
            if (uj0Var.b == 3) {
                return;
            }
            int i = mag.b;
            if (iBinder == null) {
                cagVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                cagVar = queryLocalInterface instanceof nag ? (nag) queryLocalInterface : new cag(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
            }
            uj0Var.i = cagVar;
            if (uj0.f(new hn7(this, (byte) 3), 30000L, new u5g(this, (byte) 4), uj0Var.r(), uj0Var.e()) == null) {
                fk0 u = uj0Var.u();
                uj0Var.j(25, u);
                c(u);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        djg.h("BillingClient", "Billing service disconnected.");
        try {
            uj0 uj0Var = this.d;
            boolean q = uj0.q(uj0Var);
            cj9 cj9Var = uj0Var.h;
            if (q) {
                uih u = gjh.u();
                u.b();
                gjh.t((gjh) u.b, 6);
                nkh s = glh.s();
                s.b();
                glh.q((glh) s.b, yv7.t1);
                u.c(s);
                wsh r = eth.r();
                r.c(false);
                r.d();
                u.d(r);
                cj9Var.X0((gjh) u.a());
            } else {
                cj9Var.u1(psh.n());
            }
        } catch (Throwable th) {
            djg.i("BillingClient", "Unable to log.", th);
        }
        mfg mfgVar = this.c;
        mfgVar.c = 0L;
        mfgVar.b = false;
        mfgVar.a();
        uj0 uj0Var2 = this.d;
        synchronized (uj0Var2.a) {
            if (uj0Var2.b == 3) {
                return;
            }
            uj0Var2.k(0);
            try {
                this.a.b();
            } catch (Throwable th2) {
                djg.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }
}
