// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class gpf {
    public static faf a;

    public static synchronized oof a(rnf rnfVar) {
        oof oofVar;
        synchronized (gpf.class) {
            faf fafVar = a;
            if (fafVar == null) {
                fafVar = new faf((byte) 3);
                a = fafVar;
            }
            oofVar = (oof) fafVar.c(rnfVar);
        }
        return oofVar;
    }
}
