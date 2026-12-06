// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class j1 extends CancellationException {
    public final transient rp4 a;

    public j1(rp4 rp4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = rp4Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
