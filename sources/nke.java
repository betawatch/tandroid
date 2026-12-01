// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class nke {
    public static xoa a;

    public static final void a() {
        try {
            xoa xoaVar = a;
            if (xoaVar == null) {
                xoaVar = (xoa) ((z63) ((il4) ik4.c().b(il4.class))).o.get();
                xoaVar.getClass();
                a = xoaVar;
            }
            if (xoaVar == null) {
                vu5.e("sharedSessionRepository");
                throw null;
            }
            if (xoaVar.i) {
                if (xoaVar != null) {
                    xoaVar.a();
                } else {
                    vu5.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
