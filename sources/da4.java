// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class da4 implements Executor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ krb b;

    public /* synthetic */ da4(krb krbVar, byte b) {
        this.a = b;
        this.b = krbVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.a;
        this.b.f(runnable);
    }
}
