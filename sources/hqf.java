// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class hqf {
    public static faf a;

    public static synchronized zpf a(npf npfVar) {
        zpf zpfVar;
        synchronized (hqf.class) {
            faf fafVar = a;
            if (fafVar == null) {
                fafVar = new faf((byte) 4);
                a = fafVar;
            }
            zpfVar = (zpf) fafVar.c(npfVar);
        }
        return zpfVar;
    }

    public static synchronized zpf b() {
        zpf a2;
        synchronized (hqf.class) {
            a2 = a(new npf());
        }
        return a2;
    }
}
