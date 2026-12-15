// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class quf {
    public static nef a;

    public static synchronized iuf a(wtf wtfVar) {
        iuf iufVar;
        synchronized (quf.class) {
            nef nefVar = a;
            if (nefVar == null) {
                nefVar = new nef((byte) 4);
                a = nefVar;
            }
            iufVar = (iuf) nefVar.c(wtfVar);
        }
        return iufVar;
    }

    public static synchronized iuf b() {
        iuf a2;
        synchronized (quf.class) {
            a2 = a(new wtf());
        }
        return a2;
    }
}
