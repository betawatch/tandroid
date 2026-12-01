// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
