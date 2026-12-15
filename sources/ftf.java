// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class ftf {
    public static def a;

    public static synchronized nsf a(qrf qrfVar) {
        nsf nsfVar;
        synchronized (ftf.class) {
            def defVar = a;
            if (defVar == null) {
                defVar = new def((byte) 3);
                a = defVar;
            }
            nsfVar = (nsf) defVar.c(qrfVar);
        }
        return nsfVar;
    }
}
