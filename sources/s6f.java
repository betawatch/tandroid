// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class s6f {
    public static l6f a;

    public static synchronized g5f a(v3f v3fVar) {
        g5f g5fVar;
        synchronized (s6f.class) {
            l6f l6fVar = a;
            if (l6fVar == null) {
                l6fVar = new l6f((byte) 0);
                a = l6fVar;
            }
            g5fVar = (g5f) l6fVar.c(v3fVar);
        }
        return g5fVar;
    }

    public static String b(int i) {
        if (i == 100) {
            return "HIGH_ACCURACY";
        }
        if (i == 102) {
            return "BALANCED_POWER_ACCURACY";
        }
        if (i == 104) {
            return "LOW_POWER";
        }
        if (i == 105) {
            return "PASSIVE";
        }
        q09.c();
        return null;
    }
}
