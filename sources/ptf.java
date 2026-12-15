// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class ptf {
    public static nef a;

    public static synchronized xsf a(asf asfVar) {
        xsf xsfVar;
        synchronized (ptf.class) {
            nef nefVar = a;
            if (nefVar == null) {
                nefVar = new nef((byte) 3);
                a = nefVar;
            }
            xsfVar = (xsf) nefVar.c(asfVar);
        }
        return xsfVar;
    }
}
