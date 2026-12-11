// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class cxd {
    public static final cxd d = new cxd();
    public final Runnable a;
    public final Executor b;
    public cxd c;

    public cxd() {
        this.a = null;
        this.b = null;
    }

    public cxd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
