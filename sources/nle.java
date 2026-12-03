// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class nle {
    public static npa a;

    public static final void a() {
        try {
            npa npaVar = a;
            if (npaVar == null) {
                npaVar = (npa) ((s73) ((dm4) cl4.c().b(dm4.class))).o.get();
                npaVar.getClass();
                a = npaVar;
            }
            if (npaVar == null) {
                pv5.e("sharedSessionRepository");
                throw null;
            }
            if (npaVar.i) {
                if (npaVar != null) {
                    npaVar.a();
                } else {
                    pv5.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
