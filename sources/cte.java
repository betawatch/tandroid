// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
