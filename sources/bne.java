// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class bne {
    public static uqa a;

    public static final void a() {
        try {
            uqa uqaVar = a;
            if (uqaVar == null) {
                uqaVar = (uqa) ((s73) ((mm4) ml4.c().b(mm4.class))).o.get();
                uqaVar.getClass();
                a = uqaVar;
            }
            if (uqaVar == null) {
                yv5.e("sharedSessionRepository");
                throw null;
            }
            if (uqaVar.i) {
                if (uqaVar != null) {
                    uqaVar.a();
                } else {
                    yv5.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
