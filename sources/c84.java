// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class c84 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zjb b;

    public /* synthetic */ c84(zjb zjbVar, byte b) {
        this.a = b;
        this.b = zjbVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        this.b.f(runnable);
    }
}
