// default package

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class ef3 implements if3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ ef3(hf3 hf3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = hf3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // if3
    public final ScheduledFuture a(l25 l25Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        hf3 hf3Var = this.b;
        switch (b) {
            case 0:
                return hf3Var.b.scheduleAtFixedRate(new ff3(hf3Var, runnable, l25Var, (byte) 0), this.d, this.e, this.f);
            default:
                return hf3Var.b.scheduleWithFixedDelay(new ff3(hf3Var, runnable, l25Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
