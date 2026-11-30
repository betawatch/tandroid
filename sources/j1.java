// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class j1 extends CancellationException {
    public final transient pn4 a;

    public j1(pn4 pn4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = pn4Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
