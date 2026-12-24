// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ok9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ ad5 b;

    public ok9(ExecutorService executorService, ad5 ad5Var) {
        this.a = executorService;
        this.b = ad5Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
