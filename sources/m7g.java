// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class m7g {
    public static krf a;

    public static synchronized e7g a(s6g s6gVar) {
        e7g e7gVar;
        synchronized (m7g.class) {
            krf krfVar = a;
            if (krfVar == null) {
                krfVar = new krf((byte) 4);
                a = krfVar;
            }
            e7gVar = (e7g) krfVar.c(s6gVar);
        }
        return e7gVar;
    }

    public static synchronized e7g b() {
        e7g a2;
        synchronized (m7g.class) {
            a2 = a(new s6g());
        }
        return a2;
    }
}
