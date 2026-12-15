// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class uyd {
    public static final uyd d = new uyd();
    public final Runnable a;
    public final Executor b;
    public uyd c;

    public uyd() {
        this.a = null;
        this.b = null;
    }

    public uyd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
