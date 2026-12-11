// default package

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class hg3 implements lg3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ hg3(kg3 kg3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = kg3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // lg3
    public final ScheduledFuture a(a55 a55Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        kg3 kg3Var = this.b;
        switch (b) {
            case 0:
                return kg3Var.b.scheduleAtFixedRate(new ig3(kg3Var, runnable, a55Var, (byte) 0), this.d, this.e, this.f);
            default:
                return kg3Var.b.scheduleWithFixedDelay(new ig3(kg3Var, runnable, a55Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
