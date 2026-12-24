// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class j1 extends CancellationException {
    public final transient kq4 a;

    public j1(kq4 kq4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = kq4Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
