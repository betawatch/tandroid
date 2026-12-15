// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class j1 extends CancellationException {
    public final transient lq4 a;

    public j1(lq4 lq4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = lq4Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
