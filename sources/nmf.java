// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class nmf {
    public static l6f a;

    public static synchronized fmf a(tlf tlfVar) {
        fmf fmfVar;
        synchronized (nmf.class) {
            l6f l6fVar = a;
            if (l6fVar == null) {
                l6fVar = new l6f((byte) 4);
                a = l6fVar;
            }
            fmfVar = (fmf) l6fVar.c(tlfVar);
        }
        return fmfVar;
    }

    public static synchronized fmf b() {
        fmf a2;
        synchronized (nmf.class) {
            a2 = a(new tlf());
        }
        return a2;
    }
}
