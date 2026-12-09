// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class aoe {
    public static dsa a;

    public static final void a() {
        try {
            dsa dsaVar = a;
            if (dsaVar == null) {
                dsaVar = (dsa) ((c83) ((sm4) sl4.c().b(sm4.class))).o.get();
                dsaVar.getClass();
                a = dsaVar;
            }
            if (dsaVar == null) {
                hx5.e("sharedSessionRepository");
                throw null;
            }
            if (dsaVar.i) {
                if (dsaVar != null) {
                    dsaVar.a();
                } else {
                    hx5.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
