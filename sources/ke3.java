// default package

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ke3 implements oe3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ne3 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ ke3(ne3 ne3Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = ne3Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // oe3
    public final ScheduledFuture a(pdd pddVar) {
        byte b = this.a;
        Runnable runnable = this.c;
        ne3 ne3Var = this.b;
        switch (b) {
            case 0:
                return ne3Var.b.scheduleAtFixedRate(new le3(ne3Var, runnable, pddVar, (byte) 0), this.d, this.e, this.f);
            default:
                return ne3Var.b.scheduleWithFixedDelay(new le3(ne3Var, runnable, pddVar, (byte) 2), this.d, this.e, this.f);
        }
    }
}
