// default package

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class tg3 implements xg3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ tg3(wg3 wg3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = wg3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // xg3
    public final ScheduledFuture a(aj9 aj9Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        wg3 wg3Var = this.b;
        switch (b) {
            case 0:
                return wg3Var.b.scheduleAtFixedRate(new ug3(wg3Var, runnable, aj9Var, (byte) 0), this.d, this.e, this.f);
            default:
                return wg3Var.b.scheduleWithFixedDelay(new ug3(wg3Var, runnable, aj9Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
