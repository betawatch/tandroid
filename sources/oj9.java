// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class oj9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ wa5 b;

    public oj9(ExecutorService executorService, wa5 wa5Var) {
        this.a = executorService;
        this.b = wa5Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
