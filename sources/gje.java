// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class gje {
    public static rna a;

    public static final void a() {
        try {
            rna rnaVar = a;
            if (rnaVar == null) {
                rnaVar = (rna) ((e63) ((mk4) mj4.c().b(mk4.class))).o.get();
                rnaVar.getClass();
                a = rnaVar;
            }
            if (rnaVar == null) {
                xt5.e("sharedSessionRepository");
                throw null;
            }
            if (rnaVar.i) {
                if (rnaVar != null) {
                    rnaVar.a();
                } else {
                    xt5.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
