// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
