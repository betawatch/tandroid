// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class mlf {
    public static l6f a;

    public static synchronized ukf a(xjf xjfVar) {
        ukf ukfVar;
        synchronized (mlf.class) {
            l6f l6fVar = a;
            if (l6fVar == null) {
                l6fVar = new l6f((byte) 3);
                a = l6fVar;
            }
            ukfVar = (ukf) l6fVar.c(xjfVar);
        }
        return ukfVar;
    }
}
