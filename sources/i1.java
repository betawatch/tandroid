// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class i1 extends CancellationException {
    public final transient dv4 a;

    public i1(dv4 dv4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = dv4Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
