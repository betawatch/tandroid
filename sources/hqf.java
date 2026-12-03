// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
