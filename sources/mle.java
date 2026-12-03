// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class mle {
    public static mpa a;

    public static final void a() {
        try {
            mpa mpaVar = a;
            if (mpaVar == null) {
                mpaVar = (mpa) ((s73) ((cm4) bl4.c().b(cm4.class))).o.get();
                mpaVar.getClass();
                a = mpaVar;
            }
            if (mpaVar == null) {
                ov5.e("sharedSessionRepository");
                throw null;
            }
            if (mpaVar.i) {
                if (mpaVar != null) {
                    mpaVar.a();
                } else {
                    ov5.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
