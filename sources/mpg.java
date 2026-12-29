// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mpg {
    public static final mpg d = new mpg();
    public final Runnable a;
    public final Executor b;
    public mpg c;

    public mpg() {
        this.a = null;
        this.b = null;
    }

    public mpg(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
