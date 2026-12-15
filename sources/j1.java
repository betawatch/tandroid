// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class j1 extends CancellationException {
    public final transient lq4 a;

    public j1(lq4 lq4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = lq4Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
