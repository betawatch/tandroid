// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class k64 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ reb b;

    public /* synthetic */ k64(reb rebVar, byte b) {
        this.a = b;
        this.b = rebVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        this.b.f(runnable);
    }
}
