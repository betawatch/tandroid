// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class fof {
    public static d8f a;

    public static synchronized xnf a(lnf lnfVar) {
        xnf xnfVar;
        synchronized (fof.class) {
            d8f d8fVar = a;
            if (d8fVar == null) {
                d8fVar = new d8f((byte) 4);
                a = d8fVar;
            }
            xnfVar = (xnf) d8fVar.c(lnfVar);
        }
        return xnfVar;
    }

    public static synchronized xnf b() {
        xnf a2;
        synchronized (fof.class) {
            a2 = a(new lnf());
        }
        return a2;
    }
}
