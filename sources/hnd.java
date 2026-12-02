// default package

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class hnd implements ServiceConnection {
    public final gi0 a;
    public final tnd b;
    public final tnd c;
    public final int d;
    public final /* synthetic */ fi0 e;

    public hnd(fi0 fi0Var, gi0 gi0Var, int i) {
        this.e = fi0Var;
        ykd ykdVar = fi0Var.B;
        this.b = new tnd(ykdVar);
        this.c = new tnd(ykdVar);
        this.a = gi0Var;
        this.d = i;
    }

    public final Long a(boolean z) {
        if (z) {
            tnd tndVar = this.b;
            if (tndVar.b) {
                long a = tndVar.a.a();
                if (!tndVar.b) {
                    rmb.g("This stopwatch is already stopped.");
                    return null;
                }
                tndVar.b = false;
                long j = (a - tndVar.d) + tndVar.c;
                tndVar.c = j;
                return Long.valueOf(j / 1000000);
            }
        } else {
            tnd tndVar2 = this.c;
            if (tndVar2.b) {
                long a2 = tndVar2.a.a();
                if (tndVar2.b) {
                    tndVar2.b = false;
                    long j2 = (a2 - tndVar2.d) + tndVar2.c;
                    tndVar2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                }
                rmb.g("This stopwatch is already stopped.");
            }
        }
        return null;
    }

    public final void b(ri0 ri0Var, int i, String str, boolean z) {
        try {
            vse s = ote.s();
            int i2 = ri0Var.a;
            s.b();
            ote.r((ote) s.b, i2);
            String str2 = ri0Var.c;
            s.b();
            ote.o((ote) s.b, str2);
            s.b();
            ote.q((ote) s.b, i);
            if (str != null) {
                s.b();
                ote.n((ote) s.b, str);
            }
            Long a = a(z);
            fi0 fi0Var = this.e;
            if (!z) {
                yze p = j0f.p();
                p.b();
                j0f.n((j0f) p.b, (ote) s.a());
                if (a != null) {
                    long longValue = a.longValue();
                    p.b();
                    j0f.o((j0f) p.b, longValue);
                }
                fi0Var.h.C((j0f) p.a());
                return;
            }
            f1f r = n1f.r();
            int i3 = this.d;
            r.c(i3 > 0);
            r.d(i3);
            if (a != null) {
                long longValue2 = a.longValue();
                r.b();
                n1f.p((n1f) r.b, longValue2);
            }
            cre u = ore.u();
            u.c(s);
            u.b();
            ore.t((ore) u.b, 6);
            u.d(r);
            fi0Var.h((ore) u.a());
        } catch (Throwable th) {
            hrd.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(ri0 ri0Var) {
        fi0 fi0Var = this.e;
        synchronized (fi0Var.a) {
            if (fi0Var.b == 3) {
                return;
            }
            try {
                this.a.a(ri0Var);
            } catch (Throwable th) {
                hrd.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        hrd.h("BillingClient", "Billing service died.");
        try {
            fi0 fi0Var = this.e;
            boolean q = fi0.q(fi0Var);
            qob qobVar = fi0Var.h;
            if (q) {
                cre u = ore.u();
                u.b();
                ore.t((ore) u.b, 6);
                vse s = ote.s();
                s.b();
                ote.q((ote) s.b, or7.u1);
                u.c(s);
                f1f r = n1f.r();
                int i = this.d;
                r.c(i > 0);
                r.d(i);
                u.d(r);
                qobVar.p((ore) u.a());
            } else {
                qobVar.y(fue.n());
            }
        } catch (Throwable th) {
            hrd.i("BillingClient", "Unable to log.", th);
        }
        fi0 fi0Var2 = this.e;
        synchronized (fi0Var2.a) {
            if (fi0Var2.b == 3 || fi0Var2.b == 0) {
                return;
            }
            fi0Var2.k(0);
            fi0Var2.m();
            try {
                this.a.b();
            } catch (Throwable th2) {
                hrd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        qid fidVar;
        hrd.g("BillingClient", "Billing service connected.");
        fi0 fi0Var = this.e;
        synchronized (fi0Var.a) {
            if (fi0Var.b == 3) {
                return;
            }
            int i = pid.b;
            if (iBinder == null) {
                fidVar = null;
            } else {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                fidVar = queryLocalInterface instanceof qid ? (qid) queryLocalInterface : new fid(iBinder, "com.android.vending.billing.IInAppBillingService", (byte) 10);
            }
            fi0Var.i = fidVar;
            if (fi0.f(new fk7(this, (byte) 3), 30000L, new and(this, (byte) 0), fi0Var.r(), fi0Var.e()) == null) {
                int i2 = this.d;
                ri0 u = fi0Var.u();
                fi0Var.j(25, i2, u);
                c(u);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        hrd.h("BillingClient", "Billing service disconnected.");
        try {
            fi0 fi0Var = this.e;
            boolean q = fi0.q(fi0Var);
            qob qobVar = fi0Var.h;
            if (q) {
                cre u = ore.u();
                u.b();
                ore.t((ore) u.b, 6);
                vse s = ote.s();
                s.b();
                ote.q((ote) s.b, or7.t1);
                u.c(s);
                f1f r = n1f.r();
                int i = this.d;
                r.c(i > 0);
                r.d(i);
                u.d(r);
                qobVar.p((ore) u.a());
            } else {
                qobVar.I(y0f.n());
            }
        } catch (Throwable th) {
            hrd.i("BillingClient", "Unable to log.", th);
        }
        tnd tndVar = this.c;
        tndVar.c = 0L;
        tndVar.b = false;
        tndVar.a();
        fi0 fi0Var2 = this.e;
        synchronized (fi0Var2.a) {
            if (fi0Var2.b == 3) {
                return;
            }
            fi0Var2.k(0);
            try {
                this.a.b();
            } catch (Throwable th2) {
                hrd.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
            }
        }
    }
}
