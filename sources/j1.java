// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
