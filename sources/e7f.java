// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class e7f {
    public static x6f a;

    public static synchronized s5f a(h4f h4fVar) {
        s5f s5fVar;
        synchronized (e7f.class) {
            x6f x6fVar = a;
            if (x6fVar == null) {
                x6fVar = new x6f((byte) 0);
                a = x6fVar;
            }
            s5fVar = (s5f) x6fVar.c(h4fVar);
        }
        return s5fVar;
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
        vr8.c();
        return null;
    }
}
