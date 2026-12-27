// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class slh {
    public static final slh d = new slh();
    public final Runnable a;
    public final Executor b;
    public slh c;

    public slh() {
        this.a = null;
        this.b = null;
    }

    public slh(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
