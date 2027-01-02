// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class i1 extends CancellationException {
    public final transient an4 a;

    public i1(an4 an4Var) {
        super("Flow was aborted, no more elements needed");
        this.a = an4Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
