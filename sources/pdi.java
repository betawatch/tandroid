// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class pdi {
    public static final pdi d = new pdi();
    public final Runnable a;
    public final Executor b;
    public pdi c;

    public pdi() {
        this.a = null;
        this.b = null;
    }

    public pdi(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
