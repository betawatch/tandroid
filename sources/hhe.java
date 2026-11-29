// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class hhe {
    public static final void a(sy2 sy2Var, Throwable th) {
        try {
            el elVar = (el) sy2Var.get(jh5.b);
            if (elVar != null) {
                elVar.c(th);
            } else {
                che.a(sy2Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                une.a(runtimeException, th);
                th = runtimeException;
            }
            che.a(sy2Var, th);
        }
    }
}
