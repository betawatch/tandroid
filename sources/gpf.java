// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
