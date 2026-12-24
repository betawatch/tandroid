// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class q3f {
    public static final void a(k23 k23Var, Throwable th) {
        try {
            zl zlVar = (zl) k23Var.get(nu7.a);
            if (zlVar != null) {
                zlVar.d(th);
            } else {
                f3f.a(k23Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                i9f.a(runtimeException, th);
                th = runtimeException;
            }
            f3f.a(k23Var, th);
        }
    }
}
