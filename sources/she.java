// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class she {
    public static tma a;

    public static final void a() {
        try {
            tma tmaVar = a;
            if (tmaVar == null) {
                tmaVar = (tma) ((a73) ((ok4) oj4.c().b(ok4.class))).o.get();
                tmaVar.getClass();
                a = tmaVar;
            }
            if (tmaVar == null) {
                pt5.e("sharedSessionRepository");
                throw null;
            }
            if (tmaVar.i) {
                if (tmaVar != null) {
                    tmaVar.a();
                } else {
                    pt5.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
