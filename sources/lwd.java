// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class lwd {
    public static final lwd d = new lwd();
    public final Runnable a;
    public final Executor b;
    public lwd c;

    public lwd() {
        this.a = null;
        this.b = null;
    }

    public lwd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
