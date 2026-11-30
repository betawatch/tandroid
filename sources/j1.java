// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class j1 extends CancellationException {
    public final transient kn4 a;

    public j1(kn4 kn4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = kn4Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
