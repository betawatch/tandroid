// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class fne {
    public static final void a(qz2 qz2Var, Throwable th) {
        try {
            xk xkVar = (xk) qz2Var.get(cl5.b);
            if (xkVar != null) {
                xkVar.c(th);
            } else {
                ane.a(qz2Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                mte.a(runtimeException, th);
                th = runtimeException;
            }
            ane.a(qz2Var, th);
        }
    }
}
