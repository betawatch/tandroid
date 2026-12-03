// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
