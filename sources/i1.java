// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class i1 extends CancellationException {
    public final transient gr4 a;

    public i1(gr4 gr4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = gr4Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
