// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class asf {
    public static xof a;

    public static synchronized grf a(kqf kqfVar) {
        grf grfVar;
        synchronized (asf.class) {
            xof xofVar = a;
            if (xofVar == null) {
                xofVar = new xof((byte) 1);
                a = xofVar;
            }
            grfVar = (grf) xofVar.c(kqfVar);
        }
        return grfVar;
    }

    public static boolean b(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
