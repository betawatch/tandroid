// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class arh {
    public static qha a;

    public static final void a() {
        try {
            qha qhaVar = a;
            if (qhaVar == null) {
                qhaVar = (qha) ((a53) ((xj4) xi4.c().b(xj4.class))).o.get();
                qhaVar.getClass();
                a = qhaVar;
            }
            if (qhaVar == null) {
                mt5.e("sharedSessionRepository");
                throw null;
            }
            if (qhaVar.i) {
                if (qhaVar != null) {
                    qhaVar.a();
                } else {
                    mt5.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
