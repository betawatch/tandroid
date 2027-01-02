// default package

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class oe3 implements te3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ oe3(re3 re3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = re3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // te3
    public final ScheduledFuture b(se3 se3Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        re3 re3Var = this.b;
        switch (b) {
            case 0:
                return re3Var.b.scheduleAtFixedRate(new pe3(re3Var, runnable, se3Var, (byte) 0), this.d, this.e, this.f);
            default:
                return re3Var.b.scheduleWithFixedDelay(new pe3(re3Var, runnable, se3Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
