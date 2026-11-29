// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class mrd {
    public static final mrd d = new mrd();
    public final Runnable a;
    public final Executor b;
    public mrd c;

    public mrd() {
        this.a = null;
        this.b = null;
    }

    public mrd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
