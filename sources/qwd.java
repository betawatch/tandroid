// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qwd {
    public static final qwd d = new qwd();
    public final Runnable a;
    public final Executor b;
    public qwd c;

    public qwd() {
        this.a = null;
        this.b = null;
    }

    public qwd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
