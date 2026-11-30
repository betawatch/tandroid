// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class ahe {
    public static kma a;

    public static final void a() {
        try {
            kma kmaVar = a;
            if (kmaVar == null) {
                kmaVar = (kma) ((c63) ((gk4) gj4.c().b(gk4.class))).o.get();
                kmaVar.getClass();
                a = kmaVar;
            }
            if (kmaVar == null) {
                us5.e("sharedSessionRepository");
                throw null;
            }
            if (kmaVar.i) {
                if (kmaVar != null) {
                    kmaVar.a();
                } else {
                    us5.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
