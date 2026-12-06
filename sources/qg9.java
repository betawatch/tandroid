// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qg9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ ka5 b;

    public qg9(ExecutorService executorService, ka5 ka5Var) {
        this.a = executorService;
        this.b = ka5Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
