// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class a5g {
    public static xof a;

    public static synchronized s4g a(g4g g4gVar) {
        s4g s4gVar;
        synchronized (a5g.class) {
            xof xofVar = a;
            if (xofVar == null) {
                xofVar = new xof((byte) 4);
                a = xofVar;
            }
            s4gVar = (s4g) xofVar.c(g4gVar);
        }
        return s4gVar;
    }

    public static synchronized s4g b() {
        s4g a2;
        synchronized (a5g.class) {
            a2 = a(new g4g());
        }
        return a2;
    }
}
