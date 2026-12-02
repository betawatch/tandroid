// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class bke {
    public static final void a(qy2 qy2Var, Throwable th) {
        try {
            dk dkVar = (dk) qy2Var.get(pi5.b);
            if (dkVar != null) {
                dkVar.c(th);
            } else {
                wje.a(qy2Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                iqe.a(runtimeException, th);
                th = runtimeException;
            }
            wje.a(qy2Var, th);
        }
    }
}
