// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class guf {
    public static def a;

    public static synchronized ytf a(mtf mtfVar) {
        ytf ytfVar;
        synchronized (guf.class) {
            def defVar = a;
            if (defVar == null) {
                defVar = new def((byte) 4);
                a = defVar;
            }
            ytfVar = (ytf) defVar.c(mtfVar);
        }
        return ytfVar;
    }

    public static synchronized ytf b() {
        ytf a2;
        synchronized (guf.class) {
            a2 = a(new mtf());
        }
        return a2;
    }
}
