// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class j1 extends CancellationException {
    public final transient fp4 a;

    public j1(fp4 fp4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = fp4Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
