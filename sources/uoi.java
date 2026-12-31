// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class uoi {
    public static final uoi d = new uoi();
    public final Runnable a;
    public final Executor b;
    public uoi c;

    public uoi() {
        this.a = null;
        this.b = null;
    }

    public uoi(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
