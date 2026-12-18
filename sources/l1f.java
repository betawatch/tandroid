// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class l1f {
    public static e1b a;

    public static final void a() {
        try {
            e1b e1bVar = a;
            if (e1bVar == null) {
                e1bVar = (e1b) ((u93) ((ar4) aq4.c().b(ar4.class))).o.get();
                e1bVar.getClass();
                a = e1bVar;
            }
            if (e1bVar == null) {
                j36.e("sharedSessionRepository");
                throw null;
            }
            if (e1bVar.i) {
                if (e1bVar != null) {
                    e1bVar.a();
                } else {
                    j36.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
