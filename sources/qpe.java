// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class qpe {
    public static final void a(d03 d03Var, Throwable th) {
        try {
            yk ykVar = (yk) d03Var.get(zl5.b);
            if (ykVar != null) {
                ykVar.c(th);
            } else {
                ipe.a(d03Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                uve.a(runtimeException, th);
                th = runtimeException;
            }
            ipe.a(d03Var, th);
        }
    }
}
