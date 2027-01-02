// default package

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class la9 implements Executor {
    public final /* synthetic */ ExecutorService a;
    public final /* synthetic */ g65 b;

    public la9(ExecutorService executorService, g65 g65Var) {
        this.a = executorService;
        this.b = g65Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
