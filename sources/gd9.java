// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gd9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ d85 b;

    public gd9(ExecutorService executorService, d85 d85Var) {
        this.a = executorService;
        this.b = d85Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
