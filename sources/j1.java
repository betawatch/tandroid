// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class j1 extends CancellationException {
    public final transient gp4 a;

    public j1(gp4 gp4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = gp4Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
