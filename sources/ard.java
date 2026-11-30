// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ard {
    public static final ard d = new ard();
    public final Runnable a;
    public final Executor b;
    public ard c;

    public ard() {
        this.a = null;
        this.b = null;
    }

    public ard(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
