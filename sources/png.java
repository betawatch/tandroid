// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class png {
    public static k2b a;

    public static final void a() {
        try {
            k2b k2bVar = a;
            if (k2bVar == null) {
                k2bVar = (k2b) ((pa3) ((yr4) yq4.c().b(yr4.class))).o.get();
                k2bVar.getClass();
                a = k2bVar;
            }
            if (k2bVar == null) {
                i46.f("sharedSessionRepository");
                throw null;
            }
            if (k2bVar.i) {
                if (k2bVar != null) {
                    k2bVar.a();
                } else {
                    i46.f("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
