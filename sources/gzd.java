// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gzd {
    public static final gzd d = new gzd();
    public final Runnable a;
    public final Executor b;
    public gzd c;

    public gzd() {
        this.a = null;
        this.b = null;
    }

    public gzd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
