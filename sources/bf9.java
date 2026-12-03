// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class bf9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ w95 b;

    public bf9(ExecutorService executorService, w95 w95Var) {
        this.a = executorService;
        this.b = w95Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
