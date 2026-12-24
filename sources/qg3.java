// default package

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class qg3 implements ug3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ qg3(tg3 tg3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = tg3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // ug3
    public final ScheduledFuture a(mnd mndVar) {
        byte b = this.a;
        Runnable runnable = this.c;
        tg3 tg3Var = this.b;
        switch (b) {
            case 0:
                return tg3Var.b.scheduleAtFixedRate(new rg3(tg3Var, runnable, mndVar, (byte) 0), this.d, this.e, this.f);
            default:
                return tg3Var.b.scheduleWithFixedDelay(new rg3(tg3Var, runnable, mndVar, (byte) 2), this.d, this.e, this.f);
        }
    }
}
