// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class j1 extends CancellationException {
    public final transient pp4 a;

    public j1(pp4 pp4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = pp4Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
