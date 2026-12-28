// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class slg {
    public static final slg d = new slg();
    public final Runnable a;
    public final Executor b;
    public slg c;

    public slg() {
        this.a = null;
        this.b = null;
    }

    public slg(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
