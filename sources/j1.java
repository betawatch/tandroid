// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class j1 extends CancellationException {
    public final transient no4 a;

    public j1(no4 no4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = no4Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
