// default package

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class mk3 implements qk3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ mk3(pk3 pk3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = pk3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // qk3
    public final ScheduledFuture b(ew6 ew6Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        pk3 pk3Var = this.b;
        switch (b) {
            case 0:
                return pk3Var.b.scheduleAtFixedRate(new nk3(pk3Var, runnable, ew6Var, (byte) 0), this.d, this.e, this.f);
            default:
                return pk3Var.b.scheduleWithFixedDelay(new nk3(pk3Var, runnable, ew6Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
