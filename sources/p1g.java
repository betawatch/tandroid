// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class p1g {
    public static final p1g d = new p1g();
    public final Runnable a;
    public final Executor b;
    public p1g c;

    public p1g() {
        this.a = null;
        this.b = null;
    }

    public p1g(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
