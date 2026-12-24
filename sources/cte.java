// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class cte {
    public static cva a;

    public static final void a() {
        try {
            cva cvaVar = a;
            if (cvaVar == null) {
                cvaVar = (cva) ((j83) ((dn4) dm4.c().b(dn4.class))).o.get();
                cvaVar.getClass();
                a = cvaVar;
            }
            if (cvaVar == null) {
                ry5.e("sharedSessionRepository");
                throw null;
            }
            if (cvaVar.i) {
                if (cvaVar != null) {
                    cvaVar.a();
                } else {
                    ry5.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
