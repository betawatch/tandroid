// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class ale {
    public static final void a(jz2 jz2Var, Throwable th) {
        try {
            lk lkVar = (lk) jz2Var.get(kj5.b);
            if (lkVar != null) {
                lkVar.c(th);
            } else {
                vke.a(jz2Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                hre.a(runtimeException, th);
                th = runtimeException;
            }
            vke.a(jz2Var, th);
        }
    }
}
