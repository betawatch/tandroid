// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class cjf {
    public static final cjf d = new cjf();
    public final Runnable a;
    public final Executor b;
    public cjf c;

    public cjf() {
        this.a = null;
        this.b = null;
    }

    public cjf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
