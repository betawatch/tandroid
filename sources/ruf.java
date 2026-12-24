// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
