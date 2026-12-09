// default package

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ig3 implements mg3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lg3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ ig3(lg3 lg3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = lg3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // mg3
    public final ScheduledFuture a(xu9 xu9Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        lg3 lg3Var = this.b;
        switch (b) {
            case 0:
                return lg3Var.b.scheduleAtFixedRate(new jg3(lg3Var, runnable, xu9Var, (byte) 0), this.d, this.e, this.f);
            default:
                return lg3Var.b.scheduleWithFixedDelay(new jg3(lg3Var, runnable, xu9Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
