// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class i1 extends CancellationException {
    public final transient eu4 a;

    public i1(eu4 eu4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = eu4Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
