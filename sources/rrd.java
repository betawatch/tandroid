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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rrd extends vh0 {
    public final Context C;
    public volatile byte D;
    public volatile hjd E;
    public volatile mca F;
    public volatile ScheduledExecutorService G;

    public rrd(jfe jfeVar, Context context, tj tjVar) {
        super(jfeVar, context, tjVar);
        this.D = (byte) 0;
        this.C = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ewd D(int i) {
        if (!I()) {
            dqd.h("BillingClientTesting", "Billing Override Service is not ready.");
            E(94, 28, wsd.a(-1, "Billing Override Service connection is disconnected."));
            return new tvd(0);
        }
        tod todVar = new tod();
        todVar.b = this;
        todVar.a = i;
        ngf ngfVar = new ngf();
        ngfVar.c = new kpf();
        nnf nnfVar = new nnf(ngfVar);
        ngfVar.b = nnfVar;
        ngfVar.a = tod.class;
        try {
            todVar.a(ngfVar);
            ngfVar.a = "billingOverrideService.getBillingOverride";
            return nnfVar;
        } catch (Exception e) {
            gfe gfeVar = new gfe(e);
            oaf oafVar = eef.f;
            zlf zlfVar = nnfVar.b;
            if (oafVar.d(zlfVar, null, gfeVar)) {
                eef.d(zlfVar);
            }
            return nnfVar;
        }
    }

    public final void E(int i, int i2, gi0 gi0Var) {
        int i3 = esd.a;
        lqe b = esd.b(i, i2, gi0Var, null, kte.b);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.i(b);
    }

    public final void F(int i, yt2 yt2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        ewd D = D(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            if (this.G == null) {
                this.G = Executors.newSingleThreadScheduledExecutor();
            }
            scheduledExecutorService = this.G;
        }
        if (!D.isDone()) {
            zxd zxdVar = new zxd();
            zxdVar.n = D;
            mqa mqaVar = new mqa();
            mqaVar.b = zxdVar;
            zxdVar.r = scheduledExecutorService.schedule(mqaVar, 28500L, timeUnit);
            D.c(mqaVar, gud.a);
            D = zxdVar;
        }
        y08 y08Var = new y08(this, i, yt2Var, runnable);
        D.c(new avd(D, y08Var, (byte) 0), e());
    }

    public final synchronized boolean I() {
        if (this.D == 2 && this.E != null) {
            if (this.F != null) {
                return true;
            }
        }
        return false;
    }

    @Override // vh0
    public final void a(vt2 vt2Var, wt2 wt2Var) {
        F(4, new bp4(vt2Var, wt2Var), new xy1(this, vt2Var, wt2Var, false, (byte) 8));
    }

    @Override // vh0
    public final gi0 b(Activity activity, fi0 fi0Var) {
        int i = 0;
        try {
            i = ((Integer) D(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            E(lq7.m1, 28, wsd.p);
            dqd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            E(95, 28, wsd.p);
            dqd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            gi0 a = wsd.a(i, "Billing override value was set by a license tester.");
            E(93, 2, a);
            C(a);
            return a;
        }
        try {
            return super.b(activity, fi0Var);
        } catch (Exception e3) {
            gi0 gi0Var = wsd.f;
            E(lq7.n1, 2, gi0Var);
            dqd.i("BillingClientTesting", "An internal error occurred.", e3);
            return gi0Var;
        }
    }

    @Override // vh0
    public final void c(d39 d39Var, tg0 tg0Var) {
        F(7, new bp4((Object) tg0Var, (byte) 2), new xy1(this, d39Var, tg0Var, false, (byte) 7));
    }

    @Override // vh0
    public final void d(di0 di0Var) {
        synchronized (this) {
            if (I()) {
                dqd.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = esd.a;
                lre c = esd.c(26, kte.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                ylc ylcVar = this.h;
                ylcVar.getClass();
                try {
                    ylcVar.s(c, (sue) ylcVar.b);
                } catch (Throwable th) {
                    dqd.i("BillingLogger", "Unable to log.", th);
                }
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    dqd.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    dqd.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    E(38, 26, wsd.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    dqd.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new mca(this, (byte) 2);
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
                                dqd.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (context.bindService(intent2, this.F, 1)) {
                                    dqd.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    dqd.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            i2 = 39;
                        }
                    }
                    this.D = (byte) 0;
                    dqd.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    E(i2, 26, wsd.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(di0Var);
    }

    public rrd(jfe jfeVar, Context context, di0 di0Var, tj tjVar) {
        super(jfeVar, context, di0Var, tjVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
