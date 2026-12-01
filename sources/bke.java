// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
