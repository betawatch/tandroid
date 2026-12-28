// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class jfh {
    public static mra a;

    public static final void a() {
        try {
            mra mraVar = a;
            if (mraVar == null) {
                mraVar = (mra) ((t73) ((do4) dn4.c().b(do4.class))).o.get();
                mraVar.getClass();
                a = mraVar;
            }
            if (mraVar == null) {
                uy5.f("sharedSessionRepository");
                throw null;
            }
            if (mraVar.i) {
                if (mraVar != null) {
                    mraVar.a();
                } else {
                    uy5.f("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
