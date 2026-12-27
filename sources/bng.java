// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class bng {
    public static final void a(c23 c23Var, Throwable th) {
        try {
            xl xlVar = (xl) c23Var.get(ju7.a);
            if (xlVar != null) {
                xlVar.d(th);
            } else {
                wmg.a(c23Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                qsg.a(runtimeException, th);
                th = runtimeException;
            }
            wmg.a(c23Var, th);
        }
    }
}
