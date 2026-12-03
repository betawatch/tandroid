// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
