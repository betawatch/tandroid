// default package

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class hf3 implements lf3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kf3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ hf3(kf3 kf3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = kf3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // lf3
    public final ScheduledFuture a(jcd jcdVar) {
        byte b = this.a;
        Runnable runnable = this.c;
        kf3 kf3Var = this.b;
        switch (b) {
            case 0:
                return kf3Var.b.scheduleAtFixedRate(new if3(kf3Var, runnable, jcdVar, (byte) 0), this.d, this.e, this.f);
            default:
                return kf3Var.b.scheduleWithFixedDelay(new if3(kf3Var, runnable, jcdVar, (byte) 2), this.d, this.e, this.f);
        }
    }
}
