// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ssd {
    public static final ssd d = new ssd();
    public final Runnable a;
    public final Executor b;
    public ssd c;

    public ssd() {
        this.a = null;
        this.b = null;
    }

    public ssd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
