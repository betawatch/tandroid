// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class s2e {
    public static final s2e d = new s2e();
    public final Runnable a;
    public final Executor b;
    public s2e c;

    public s2e() {
        this.a = null;
        this.b = null;
    }

    public s2e(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
