// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class j1 extends CancellationException {
    public final transient mo4 a;

    public j1(mo4 mo4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = mo4Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
