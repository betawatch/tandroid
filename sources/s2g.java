// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class s2g {
    public static final s2g d = new s2g();
    public final Runnable a;
    public final Executor b;
    public s2g c;

    public s2g() {
        this.a = null;
        this.b = null;
    }

    public s2g(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
