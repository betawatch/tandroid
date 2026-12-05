// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class a1a extends c2 implements tz2 {
    public final wy2 e;

    public a1a(wy2 wy2Var, jz2 jz2Var) {
        super(jz2Var, true);
        this.e = wy2Var;
    }

    @Override // a06
    public final boolean A() {
        return true;
    }

    @Override // a06
    public void f(Object obj) {
        gfc.c(hye.a(this.e), b7e.a(obj));
    }

    @Override // a06
    public void g(Object obj) {
        this.e.resumeWith(b7e.a(obj));
    }

    @Override // tz2
    public final tz2 getCallerFrame() {
        wy2 wy2Var = this.e;
        if (wy2Var instanceof tz2) {
            return (tz2) wy2Var;
        }
        return null;
    }
}
