// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class j1 extends CancellationException {
    public final transient qn4 a;

    public j1(qn4 qn4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = qn4Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
