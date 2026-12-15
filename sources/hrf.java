// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hrf {
    public static final hrf d = new hrf();
    public final Runnable a;
    public final Executor b;
    public hrf c;

    public hrf() {
        this.a = null;
        this.b = null;
    }

    public hrf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
