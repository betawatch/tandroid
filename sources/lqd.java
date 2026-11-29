// default package

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import j$.util.Objects;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lqd extends vi0 {
    public final Context C;
    public volatile byte D;
    public volatile bid E;
    public volatile mba F;
    public volatile ScheduledExecutorService G;

    public lqd(dee deeVar, Context context, tk tkVar) {
        super(deeVar, context, tkVar);
        this.D = (byte) 0;
        this.C = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final yud D(int i) {
        if (!I()) {
            xod.h("BillingClientTesting", "Billing Override Service is not ready.");
            E(94, 28, qrd.a(-1, "Billing Override Service connection is disconnected."));
            return new nud(0);
        }
        nnd nndVar = new nnd();
        nndVar.b = this;
        nndVar.a = i;
        hff hffVar = new hff();
        hffVar.c = new eof();
        hmf hmfVar = new hmf(hffVar);
        hffVar.b = hmfVar;
        hffVar.a = nnd.class;
        try {
            nndVar.a(hffVar);
            hffVar.a = "billingOverrideService.getBillingOverride";
            return hmfVar;
        } catch (Exception e) {
            aee aeeVar = new aee(e);
            h9f h9fVar = ycf.f;
            tkf tkfVar = hmfVar.b;
            if (h9fVar.d(tkfVar, null, aeeVar)) {
                ycf.d(tkfVar);
            }
            return hmfVar;
        }
    }

    public final void E(int i, int i2, gj0 gj0Var) {
        int i3 = yqd.a;
        fpe b = yqd.b(i, i2, gj0Var, null, dse.b);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.r(b);
    }

    public final void F(int i, uu2 uu2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        yud D = D(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            if (this.G == null) {
                this.G = Executors.newSingleThreadScheduledExecutor();
            }
            scheduledExecutorService = this.G;
        }
        if (!D.isDone()) {
            twd twdVar = new twd();
            twdVar.n = D;
            mpa mpaVar = new mpa();
            mpaVar.b = twdVar;
            twdVar.r = scheduledExecutorService.schedule(mpaVar, 28500L, timeUnit);
            D.c(mpaVar, atd.a);
            D = twdVar;
        }
        d08 d08Var = new d08(this, i, uu2Var, runnable);
        D.c(new ttd(D, d08Var, (byte) 0), e());
    }

    public final synchronized boolean I() {
        if (this.D == 2 && this.E != null) {
            if (this.F != null) {
                return true;
            }
        }
        return false;
    }

    @Override // vi0
    public final void a(ru2 ru2Var, su2 su2Var) {
        F(4, new bp4(ru2Var, su2Var), new uz1(this, ru2Var, su2Var, false, (byte) 8));
    }

    @Override // vi0
    public final gj0 b(Activity activity, fj0 fj0Var) {
        int i = 0;
        try {
            i = ((Integer) D(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            E(op7.m1, 28, qrd.p);
            xod.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            E(95, 28, qrd.p);
            xod.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            gj0 a = qrd.a(i, "Billing override value was set by a license tester.");
            E(93, 2, a);
            C(a);
            return a;
        }
        try {
            return super.b(activity, fj0Var);
        } catch (Exception e3) {
            gj0 gj0Var = qrd.f;
            E(op7.n1, 2, gj0Var);
            xod.i("BillingClientTesting", "An internal error occurred.", e3);
            return gj0Var;
        }
    }

    @Override // vi0
    public final void c(e29 e29Var, zg0 zg0Var) {
        F(7, new bp4((Object) zg0Var, (byte) 2), new uz1(this, e29Var, zg0Var, false, (byte) 7));
    }

    @Override // vi0
    public final void d(dj0 dj0Var) {
        synchronized (this) {
            if (I()) {
                xod.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = yqd.a;
                fqe c = yqd.c(26, dse.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                nmb nmbVar = this.h;
                nmbVar.getClass();
                try {
                    nmbVar.I(c, (lte) nmbVar.b);
                } catch (Throwable th) {
                    xod.i("BillingLogger", "Unable to log.", th);
                }
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    xod.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    xod.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    E(38, 26, qrd.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    xod.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new mba(this, (byte) 2);
                    Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
                    intent.setPackage("com.google.android.apps.play.billingtestcompanion");
                    Context context = this.C;
                    List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
                    if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                        i2 = 41;
                    } else {
                        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                                xod.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (context.bindService(intent2, this.F, 1)) {
                                    xod.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    xod.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            i2 = 39;
                        }
                    }
                    this.D = (byte) 0;
                    xod.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    E(i2, 26, qrd.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(dj0Var);
    }

    public lqd(dee deeVar, Context context, dj0 dj0Var, tk tkVar) {
        super(deeVar, context, dj0Var, tkVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
