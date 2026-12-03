// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class mle {
    public static npa a;

    public static final void a() {
        try {
            npa npaVar = a;
            if (npaVar == null) {
                npaVar = (npa) ((t73) ((dm4) cl4.c().b(dm4.class))).o.get();
                npaVar.getClass();
                a = npaVar;
            }
            if (npaVar == null) {
                qv5.e("sharedSessionRepository");
                throw null;
            }
            if (npaVar.i) {
                if (npaVar != null) {
                    npaVar.a();
                } else {
                    qv5.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
