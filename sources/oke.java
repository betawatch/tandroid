// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class oke {
    public static yoa a;

    public static final void a() {
        try {
            yoa yoaVar = a;
            if (yoaVar == null) {
                yoaVar = (yoa) ((z63) ((il4) ik4.c().b(il4.class))).o.get();
                yoaVar.getClass();
                a = yoaVar;
            }
            if (yoaVar == null) {
                uu5.e("sharedSessionRepository");
                throw null;
            }
            if (yoaVar.i) {
                if (yoaVar != null) {
                    yoaVar.a();
                } else {
                    uu5.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
