// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class fqe {
    public static lta a;

    public static final void a() {
        try {
            lta ltaVar = a;
            if (ltaVar == null) {
                ltaVar = (lta) ((o83) ((jn4) jm4.c().b(jn4.class))).o.get();
                ltaVar.getClass();
                a = ltaVar;
            }
            if (ltaVar == null) {
                gy5.e("sharedSessionRepository");
                throw null;
            }
            if (ltaVar.i) {
                if (ltaVar != null) {
                    ltaVar.a();
                } else {
                    gy5.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
