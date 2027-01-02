// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class tqh {
    public static final void a(uw2 uw2Var, Throwable th) {
        try {
            ml mlVar = (ml) uw2Var.get(qh7.b);
            if (mlVar != null) {
                mlVar.d(th);
            } else {
                pqh.a(uw2Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                ewh.a(runtimeException, th);
                th = runtimeException;
            }
            pqh.a(uw2Var, th);
        }
    }
}
