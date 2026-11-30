// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class enf {
    public static d8f a;

    public static synchronized mmf a(plf plfVar) {
        mmf mmfVar;
        synchronized (enf.class) {
            d8f d8fVar = a;
            if (d8fVar == null) {
                d8fVar = new d8f((byte) 3);
                a = d8fVar;
            }
            mmfVar = (mmf) d8fVar.c(plfVar);
        }
        return mmfVar;
    }
}
