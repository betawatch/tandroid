// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class j1 extends CancellationException {
    public final transient hp4 a;

    public j1(hp4 hp4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = hp4Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
