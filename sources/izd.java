// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class izd {
    public static final izd d = new izd();
    public final Runnable a;
    public final Executor b;
    public izd c;

    public izd() {
        this.a = null;
        this.b = null;
    }

    public izd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
