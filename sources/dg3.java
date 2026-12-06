// default package

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class dg3 implements hg3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ dg3(gg3 gg3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = gg3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // hg3
    public final ScheduledFuture a(bu9 bu9Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        gg3 gg3Var = this.b;
        switch (b) {
            case 0:
                return gg3Var.b.scheduleAtFixedRate(new eg3(gg3Var, runnable, bu9Var, (byte) 0), this.d, this.e, this.f);
            default:
                return gg3Var.b.scheduleWithFixedDelay(new eg3(gg3Var, runnable, bu9Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
