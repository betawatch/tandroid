// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class esd implements ServiceConnection {
    public final fj0 a;
    public final qsd b;
    public final qsd c;
    public final int d;
    public final /* synthetic */ ej0 e;

    public esd(ej0 ej0Var, fj0 fj0Var, int i) {
        this.e = ej0Var;
        wpd wpdVar = ej0Var.B;
        this.b = new qsd(wpdVar);
        this.c = new qsd(wpdVar);
        this.a = fj0Var;
        this.d = i;
    }

    public final Long a(boolean z) {
        if (z) {
            qsd qsdVar = this.b;
            if (qsdVar.b) {
                long a = qsdVar.a.a();
                if (!qsdVar.b) {
                    irb.b("This stopwatch is already stopped.");
                    return null;
                }
                qsdVar.b = false;
                long j = (a - qsdVar.d) + qsdVar.c;
                qsdVar.c = j;
                return Long.valueOf(j / 1000000);
            }
        } else {
            qsd qsdVar2 = this.c;
            if (qsdVar2.b) {
                long a2 = qsdVar2.a.a();
                if (qsdVar2.b) {
                    qsdVar2.b = false;
                    long j2 = (a2 - qsdVar2.d) + qsdVar2.c;
                    qsdVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                irb.b("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(qj0 qj0Var, int i, String str, boolean z) {
        try {
            sxe s = lye.s();
            int i2 = qj0Var.a;
            s.b();
            lye.r((lye) s.b, i2);
            String str2 = qj0Var.c;
            s.b();
            lye.o((lye) s.b, str2);
            s.b();
            lye.q((lye) s.b, i);
            if (str != null) {
                s.b();
                lye.n((lye) s.b, str);
            }
            Long a = a(z);
            ej0 ej0Var = this.e;
            if (!z) {
                u4f p = f5f.p();
                p.b();
                f5f.n((f5f) p.b, (lye) s.a());
                if (a != null) {
                    long longValue = a.longValue();
                    p.b();
                    f5f.o((f5f) p.b, longValue);
                }
                ej0Var.h.L((f5f) p.a());
                return;
            }
            b6f r = j6f.r();
            int i3 = this.d;
            r.c(i3 > 0);
            r.d(i3);
            if (a != null) {
                long longValue2 = a.longValue();
                r.b();
                j6f.p((j6f) r.b, longValue2);
            }
            zve u = lwe.u();
            u.c(s);
            u.b();
            lwe.t((lwe) u.b, 6);
            u.d(r);
            ej0Var.h((lwe) u.a());
        } catch (Throwable th) {
            ewd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(qj0 qj0Var) {
        ej0 ej0Var = this.e;
        synchronized (ej0Var.a) {
            if (ej0Var.b == 3) {
                return;
            }
            try {
                this.a.a(qj0Var);
            } catch (Throwable th) {
                ewd.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        ewd.h("BillingClient", "Billing service died.");
        try {
            ej0 ej0Var = this.e;
            boolean q = ej0.q(ej0Var);
            bza bzaVar = ej0Var.h;
            if (q) {
                zve u = lwe.u();
                u.b();
                lwe.t((lwe) u.b, 6);
                sxe s = lye.s();
                s.b();
                lye.q((lye) s.b, ov7.u1);
                u.c(s);
                b6f r = j6f.r();
                int i = this.d;
                r.c(i > 0);
                r.d(i);
                u.d(r);
                bzaVar.z((lwe) u.a());
            } else {
                bzaVar.I(bze.n());
            }
        } catch (Throwable th) {
            ewd.i("BillingClient", "Unable to log.", th);
        }
        ej0 ej0Var2 = this.e;
        synchronized (ej0Var2.a) {
            if (ej0Var2.b == 3 || ej0Var2.b == 0) {
                return;
            }
            ej0Var2.k(0);
            ej0Var2.m();
            try {
                this.a.b();
            } catch (Throwable th2) {
                ewd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ond dndVar;
        ewd.g("BillingClient", "Billing service connected.");
        ej0 ej0Var = this.e;
        synchronized (ej0Var.a) {
            if (ej0Var.b == 3) {
                return;
            }
            int i = nnd.b;
            if (iBinder == null) {
                dndVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                dndVar = queryLocalInterface instanceof ond ? (ond) queryLocalInterface : new dnd(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
            }
            ej0Var.i = dndVar;
            if (ej0.f(new fn7(this, (byte) 3), 30000L, new xta(this, (byte) 28), ej0Var.r(), ej0Var.e()) == null) {
                int i2 = this.d;
                qj0 u = ej0Var.u();
                ej0Var.j(25, i2, u);
                c(u);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ewd.h("BillingClient", "Billing service disconnected.");
        try {
            ej0 ej0Var = this.e;
            boolean q = ej0.q(ej0Var);
            bza bzaVar = ej0Var.h;
            if (q) {
                zve u = lwe.u();
                u.b();
                lwe.t((lwe) u.b, 6);
                sxe s = lye.s();
                s.b();
                lye.q((lye) s.b, ov7.t1);
                u.c(s);
                b6f r = j6f.r();
                int i = this.d;
                r.c(i > 0);
                r.d(i);
                u.d(r);
                bzaVar.z((lwe) u.a());
            } else {
                bzaVar.M(u5f.n());
            }
        } catch (Throwable th) {
            ewd.i("BillingClient", "Unable to log.", th);
        }
        qsd qsdVar = this.c;
        qsdVar.c = 0L;
        qsdVar.b = false;
        qsdVar.a();
        ej0 ej0Var2 = this.e;
        synchronized (ej0Var2.a) {
            if (ej0Var2.b == 3) {
                return;
            }
            ej0Var2.k(0);
            try {
                this.a.b();
            } catch (Throwable th2) {
                ewd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }
}
