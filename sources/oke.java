// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class oke {
    public static yoa a;

    public static final void a() {
        try {
            yoa yoaVar = a;
            if (yoaVar == null) {
                yoaVar = (yoa) ((z63) ((il4) ik4.c().b(il4.class))).o.get();
                yoaVar.getClass();
                a = yoaVar;
            }
            if (yoaVar == null) {
                uu5.e("sharedSessionRepository");
                throw null;
            }
            if (yoaVar.i) {
                if (yoaVar != null) {
                    yoaVar.a();
                } else {
                    uu5.e("sharedSessionRepository");
                    throw null;
                }
            }
        } catch (Exception unused) {
        }
    }
}
