// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ca4 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cpb b;

    public /* synthetic */ ca4(cpb cpbVar, byte b) {
        this.a = b;
        this.b = cpbVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        this.b.f(runnable);
    }
}
