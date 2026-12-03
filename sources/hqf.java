// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
