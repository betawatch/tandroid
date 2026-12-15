// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ezd {
    public static final ezd d = new ezd();
    public final Runnable a;
    public final Executor b;
    public ezd c;

    public ezd() {
        this.a = null;
        this.b = null;
    }

    public ezd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
