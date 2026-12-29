// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class iih {
    public static final void a(jz2 jz2Var, Throwable th) {
        try {
            kl klVar = (kl) jz2Var.get(lo7.a);
            if (klVar != null) {
                klVar.d(th);
            } else {
                rhh.a(jz2Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                unh.a(runtimeException, th);
                th = runtimeException;
            }
            rhh.a(jz2Var, th);
        }
    }
}
