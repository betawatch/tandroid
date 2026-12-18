// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pp9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ wd5 b;

    public pp9(ExecutorService executorService, wd5 wd5Var) {
        this.a = executorService;
        this.b = wd5Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
