// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class noi {
    public static final noi d = new noi();
    public final Runnable a;
    public final Executor b;
    public noi c;

    public noi() {
        this.a = null;
        this.b = null;
    }

    public noi(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
