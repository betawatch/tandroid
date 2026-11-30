// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class fbf {
    public static d8f a;

    public static int a(int i) {
        return (int) (Integer.rotateLeft((int) (i * (-862048943)), 15) * 461845907);
    }

    public static synchronized laf b(q9f q9fVar) {
        laf lafVar;
        synchronized (fbf.class) {
            d8f d8fVar = a;
            if (d8fVar == null) {
                d8fVar = new d8f((byte) 1);
                a = d8fVar;
            }
            lafVar = (laf) d8fVar.c(q9fVar);
        }
        return lafVar;
    }
}
