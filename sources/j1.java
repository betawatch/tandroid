// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
