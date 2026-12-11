// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class j1 extends CancellationException {
    public final transient vp4 a;

    public j1(vp4 vp4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = vp4Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
