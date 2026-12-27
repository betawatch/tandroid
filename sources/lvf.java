// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lvf {
    public static final lvf d = new lvf();
    public final Runnable a;
    public final Executor b;
    public lvf c;

    public lvf() {
        this.a = null;
        this.b = null;
    }

    public lvf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
