// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
