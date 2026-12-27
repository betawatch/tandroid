// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class eph {
    public static c9h a;

    public static synchronized woh a(joh johVar) {
        woh wohVar;
        synchronized (eph.class) {
            c9h c9hVar = a;
            if (c9hVar == null) {
                c9hVar = new c9h((byte) 4);
                a = c9hVar;
            }
            wohVar = (woh) c9hVar.c(johVar);
        }
        return wohVar;
    }

    public static synchronized woh b() {
        woh a2;
        synchronized (eph.class) {
            a2 = a(new joh());
        }
        return a2;
    }
}
