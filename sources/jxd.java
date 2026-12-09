// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jxd {
    public static final jxd d = new jxd();
    public final Runnable a;
    public final Executor b;
    public jxd c;

    public jxd() {
        this.a = null;
        this.b = null;
    }

    public jxd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
