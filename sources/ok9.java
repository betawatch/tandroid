// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
