// default package

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class he3 implements le3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ke3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ he3(ke3 ke3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = ke3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // le3
    public final ScheduledFuture a(wbd wbdVar) {
        byte b = this.a;
        Runnable runnable = this.c;
        ke3 ke3Var = this.b;
        switch (b) {
            case 0:
                return ke3Var.b.scheduleAtFixedRate(new ie3(ke3Var, runnable, wbdVar, (byte) 0), this.d, this.e, this.f);
            default:
                return ke3Var.b.scheduleWithFixedDelay(new ie3(ke3Var, runnable, wbdVar, (byte) 2), this.d, this.e, this.f);
        }
    }
}
