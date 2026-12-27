// default package

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ck3 implements hk3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fk3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ ck3(fk3 fk3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = fk3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // hk3
    public final ScheduledFuture b(gk3 gk3Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        fk3 fk3Var = this.b;
        switch (b) {
            case 0:
                return fk3Var.b.scheduleAtFixedRate(new dk3(fk3Var, runnable, gk3Var, (byte) 0), this.d, this.e, this.f);
            default:
                return fk3Var.b.scheduleWithFixedDelay(new dk3(fk3Var, runnable, gk3Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
