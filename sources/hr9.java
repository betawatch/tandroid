// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class hr9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ ff5 b;

    public hr9(ExecutorService executorService, ff5 ff5Var) {
        this.a = executorService;
        this.b = ff5Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
