// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class lof {
    public static final lof d = new lof();
    public final Runnable a;
    public final Executor b;
    public lof c;

    public lof() {
        this.a = null;
        this.b = null;
    }

    public lof(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
