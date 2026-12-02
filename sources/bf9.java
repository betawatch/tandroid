// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class bf9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ v95 b;

    public bf9(ExecutorService executorService, v95 v95Var) {
        this.a = executorService;
        this.b = v95Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
