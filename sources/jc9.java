// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jc9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ no5 b;

    public jc9(ExecutorService executorService, no5 no5Var) {
        this.a = executorService;
        this.b = no5Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
