// default package

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ij3 implements mj3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ ij3(lj3 lj3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = lj3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // mj3
    public final ScheduledFuture b(uu6 uu6Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        lj3 lj3Var = this.b;
        switch (b) {
            case 0:
                return lj3Var.b.scheduleAtFixedRate(new jj3(lj3Var, runnable, uu6Var, (byte) 0), this.d, this.e, this.f);
            default:
                return lj3Var.b.scheduleWithFixedDelay(new jj3(lj3Var, runnable, uu6Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
