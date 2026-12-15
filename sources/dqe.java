// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class dqe {
    public static jta a;

    public static final void a() {
        try {
            jta jtaVar = a;
            if (jtaVar == null) {
                jtaVar = (jta) ((o83) ((jn4) jm4.c().b(jn4.class))).o.get();
                jtaVar.getClass();
                a = jtaVar;
            }
            if (jtaVar == null) {
                ey5.e("sharedSessionRepository");
                throw null;
            }
            if (jtaVar.i) {
                if (jtaVar != null) {
                    jtaVar.a();
                } else {
                    ey5.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
