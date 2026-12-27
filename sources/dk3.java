// default package

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class dk3 implements ik3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ dk3(gk3 gk3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = gk3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // ik3
    public final ScheduledFuture b(hk3 hk3Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                return gk3Var.b.scheduleAtFixedRate(new ek3(gk3Var, runnable, hk3Var, (byte) 0), this.d, this.e, this.f);
            default:
                return gk3Var.b.scheduleWithFixedDelay(new ek3(gk3Var, runnable, hk3Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
