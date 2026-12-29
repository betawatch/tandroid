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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class log extends uj0 {
    public final Context C;
    public volatile byte D;
    public volatile cgg E;
    public volatile wia F;
    public volatile ScheduledExecutorService G;

    public log(d8i d8iVar, Context context, zk zkVar) {
        super(d8iVar, context, zkVar);
        this.D = (byte) 0;
        this.C = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final xsg D(int i) {
        if (!I()) {
            xmg.h("BillingClientTesting", "Billing Override Service is not ready.");
            E(94, 28, qpg.a(-1, "Billing Override Service connection is disconnected."));
            return new nsg(0);
        }
        nlg nlgVar = new nlg();
        nlgVar.b = this;
        nlgVar.a = i;
        bdi bdiVar = new bdi();
        bdiVar.c = new zli();
        cki ckiVar = new cki(bdiVar);
        bdiVar.b = ckiVar;
        bdiVar.a = nlg.class;
        try {
            nlgVar.a(bdiVar);
            bdiVar.a = "billingOverrideService.getBillingOverride";
            return ckiVar;
        } catch (Exception e) {
            xbh xbhVar = new xbh(e);
            h8i h8iVar = tai.f;
            oii oiiVar = ckiVar.b;
            if (h8iVar.d(oiiVar, null, xbhVar)) {
                tai.d(oiiVar);
            }
            return ckiVar;
        }
    }

    public final void E(int i, int i2, fk0 fk0Var) {
        int i3 = yog.a;
        anh b = yog.b(i, i2, fk0Var, null, yph.b);
        Objects.requireNonNull(b, "ApiFailure should not be null");
        this.h.X0(b);
    }

    public final void F(int i, pv2 pv2Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        xsg D = D(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            if (this.G == null) {
                this.G = Executors.newSingleThreadScheduledExecutor();
            }
            scheduledExecutorService = this.G;
        }
        if (!D.isDone()) {
            rug rugVar = new rug();
            rugVar.n = D;
            o9g o9gVar = new o9g();
            o9gVar.b = rugVar;
            rugVar.r = scheduledExecutorService.schedule(o9gVar, 28500L, timeUnit);
            D.c(o9gVar, arg.a);
            D = rugVar;
        }
        h88 h88Var = new h88(this, i, pv2Var, runnable);
        D.c(new trg((Object) D, (Object) h88Var, (byte) 0), e());
    }

    public final synchronized boolean I() {
        if (this.D == 2 && this.E != null) {
            if (this.F != null) {
                return true;
            }
        }
        return false;
    }

    @Override // uj0
    public final void a(mv2 mv2Var, nv2 nv2Var) {
        F(4, new ss4(mv2Var, nv2Var), new wz1(this, mv2Var, nv2Var, false, (byte) 7));
    }

    @Override // uj0
    public final fk0 b(Activity activity, ek0 ek0Var) {
        int i = 0;
        try {
            i = ((Integer) D(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            E(ex7.m1, 28, qpg.p);
            xmg.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            E(95, 28, qpg.p);
            xmg.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (i > 0) {
            fk0 a = qpg.a(i, "Billing override value was set by a license tester.");
            E(93, 2, a);
            C(a);
            return a;
        }
        try {
            return super.b(activity, ek0Var);
        } catch (Exception e3) {
            fk0 fk0Var = qpg.f;
            E(ex7.n1, 2, fk0Var);
            xmg.i("BillingClientTesting", "An internal error occurred.", e3);
            return fk0Var;
        }
    }

    @Override // uj0
    public final void c(h39 h39Var, ag0 ag0Var) {
        F(7, new ss4((Object) ag0Var, (byte) 2), new wz1(this, h39Var, ag0Var, false, (byte) 6));
    }

    @Override // uj0
    public final void d(ck0 ck0Var) {
        synchronized (this) {
            if (I()) {
                xmg.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                int i = yog.a;
                aoh c = yog.c(26, yph.b);
                Objects.requireNonNull(c, "ApiSuccess should not be null");
                uk9 uk9Var = this.h;
                uk9Var.getClass();
                try {
                    uk9Var.w1(c, (grh) uk9Var.b);
                } catch (Throwable th) {
                    xmg.i("BillingLogger", "Unable to log.", th);
                }
            } else {
                int i2 = 1;
                if (this.D == 1) {
                    xmg.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.D == 3) {
                    xmg.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    E(38, 26, qpg.a(-1, "Billing Override Service connection is disconnected."));
                } else {
                    this.D = (byte) 1;
                    xmg.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.F = new wia(this, (byte) 2);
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
                                xmg.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (context.bindService(intent2, this.F, 1)) {
                                    xmg.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    xmg.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            i2 = 39;
                        }
                    }
                    this.D = (byte) 0;
                    xmg.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    E(i2, 26, qpg.a(2, "Billing Override Service unavailable on device."));
                }
            }
        }
        l(ck0Var);
    }

    public log(d8i d8iVar, Context context, ck0 ck0Var, zk zkVar) {
        super(d8iVar, context, ck0Var, zkVar);
        this.D = (byte) 0;
        this.C = context;
    }
}
