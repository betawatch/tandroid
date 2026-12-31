// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class brh {
    public static lma a;

    public static final void a() {
        try {
            lma lmaVar = a;
            if (lmaVar == null) {
                lmaVar = (lma) ((e63) ((rl4) rk4.c().b(rl4.class))).o.get();
                lmaVar.getClass();
                a = lmaVar;
            }
            if (lmaVar == null) {
                lv5.f("sharedSessionRepository");
                throw null;
            }
            if (lmaVar.i) {
                if (lmaVar != null) {
                    lmaVar.a();
                } else {
                    lv5.f("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
