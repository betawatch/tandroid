// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tc4 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fzb b;

    public /* synthetic */ tc4(fzb fzbVar, byte b) {
        this.a = b;
        this.b = fzbVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        this.b.f(runnable);
    }
}
