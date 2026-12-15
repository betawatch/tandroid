// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class rpe {
    public static fta a;

    public static final void a() {
        try {
            fta ftaVar = a;
            if (ftaVar == null) {
                ftaVar = (fta) ((o83) ((gn4) gm4.c().b(gn4.class))).o.get();
                ftaVar.getClass();
                a = ftaVar;
            }
            if (ftaVar == null) {
                by5.e("sharedSessionRepository");
                throw null;
            }
            if (ftaVar.i) {
                if (ftaVar != null) {
                    ftaVar.a();
                } else {
                    by5.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
