// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
