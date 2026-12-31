// default package

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class sf3 implements wf3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ sf3(vf3 vf3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = vf3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // wf3
    public final ScheduledFuture a(b93 b93Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        vf3 vf3Var = this.b;
        switch (b) {
            case 0:
                return vf3Var.b.scheduleAtFixedRate(new tf3(vf3Var, runnable, b93Var, (byte) 0), this.d, this.e, this.f);
            default:
                return vf3Var.b.scheduleWithFixedDelay(new tf3(vf3Var, runnable, b93Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
