// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class ome {
    public static final void a(jz2 jz2Var, Throwable th) {
        try {
            mk mkVar = (mk) jz2Var.get(tj5.b);
            if (mkVar != null) {
                mkVar.c(th);
            } else {
                jme.a(jz2Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                wse.a(runtimeException, th);
                th = runtimeException;
            }
            jme.a(jz2Var, th);
        }
    }
}
