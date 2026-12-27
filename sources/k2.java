// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class k2 {
    public static final k2 d = new k2();
    public final Runnable a;
    public final Executor b;
    public k2 c;

    public k2() {
        this.a = null;
        this.b = null;
    }

    public k2(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
