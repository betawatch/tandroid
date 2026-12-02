// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
