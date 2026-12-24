// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ruf {
    public static final ruf d = new ruf();
    public final Runnable a;
    public final Executor b;
    public ruf c;

    public ruf() {
        this.a = null;
        this.b = null;
    }

    public ruf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
