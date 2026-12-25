// default package

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class kk3 implements ok3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nk3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ kk3(nk3 nk3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = nk3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // ok3
    public final ScheduledFuture b(bw6 bw6Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        nk3 nk3Var = this.b;
        switch (b) {
            case 0:
                return nk3Var.b.scheduleAtFixedRate(new lk3(nk3Var, runnable, bw6Var, (byte) 0), this.d, this.e, this.f);
            default:
                return nk3Var.b.scheduleWithFixedDelay(new lk3(nk3Var, runnable, bw6Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
