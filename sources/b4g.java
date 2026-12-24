// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class b4g {
    public static final b4g d = new b4g();
    public final Runnable a;
    public final Executor b;
    public b4g c;

    public b4g() {
        this.a = null;
        this.b = null;
    }

    public b4g(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
