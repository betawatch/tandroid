// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class sne {
    public static wra a;

    public static final void a() {
        try {
            wra wraVar = a;
            if (wraVar == null) {
                wraVar = (wra) ((a83) ((sm4) sl4.c().b(sm4.class))).o.get();
                wraVar.getClass();
                a = wraVar;
            }
            if (wraVar == null) {
                fx5.e("sharedSessionRepository");
                throw null;
            }
            if (wraVar.i) {
                if (wraVar != null) {
                    wraVar.a();
                } else {
                    fx5.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
