// default package

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ih3 implements mh3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lh3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ ih3(lh3 lh3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = lh3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // mh3
    public final ScheduledFuture a(ae3 ae3Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        lh3 lh3Var = this.b;
        switch (b) {
            case 0:
                return lh3Var.b.scheduleAtFixedRate(new jh3(lh3Var, runnable, ae3Var, (byte) 0), this.d, this.e, this.f);
            default:
                return lh3Var.b.scheduleWithFixedDelay(new jh3(lh3Var, runnable, ae3Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
