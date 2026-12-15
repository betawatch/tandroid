// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class bqe {
    public static ita a;

    public static final void a() {
        try {
            ita itaVar = a;
            if (itaVar == null) {
                itaVar = (ita) ((o83) ((in4) im4.c().b(in4.class))).o.get();
                itaVar.getClass();
                a = itaVar;
            }
            if (itaVar == null) {
                dy5.e("sharedSessionRepository");
                throw null;
            }
            if (itaVar.i) {
                if (itaVar != null) {
                    itaVar.a();
                } else {
                    dy5.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
