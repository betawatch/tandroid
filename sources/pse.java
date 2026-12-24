// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class pse {
    public static final void a(a03 a03Var, Throwable th) {
        try {
            yk ykVar = (yk) a03Var.get(nm5.b);
            if (ykVar != null) {
                ykVar.d(th);
            } else {
                jse.a(a03Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                aze.a(runtimeException, th);
                th = runtimeException;
            }
            jse.a(a03Var, th);
        }
    }
}
