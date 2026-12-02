// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class hof {
    public static g9f a;

    public static synchronized pnf a(smf smfVar) {
        pnf pnfVar;
        synchronized (hof.class) {
            g9f g9fVar = a;
            if (g9fVar == null) {
                g9fVar = new g9f((byte) 3);
                a = g9fVar;
            }
            pnfVar = (pnf) g9fVar.c(smfVar);
        }
        return pnfVar;
    }
}
