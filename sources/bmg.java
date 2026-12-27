// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class bmg {
    public static l1b a;

    public static final void a() {
        try {
            l1b l1bVar = a;
            if (l1bVar == null) {
                l1bVar = (l1b) ((oa3) ((xr4) xq4.c().b(xr4.class))).o.get();
                l1bVar.getClass();
                a = l1bVar;
            }
            if (l1bVar == null) {
                g46.f("sharedSessionRepository");
                throw null;
            }
            if (l1bVar.i) {
                if (l1bVar != null) {
                    l1bVar.a();
                } else {
                    g46.f("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
