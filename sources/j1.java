// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
