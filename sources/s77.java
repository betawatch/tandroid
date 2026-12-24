// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class s77 extends k97 {
    public final String a;
    public final r77 b;

    public s77(String str, r77 r77Var) {
        this.a = str;
        this.b = r77Var;
    }

    @Override // k97
    public final void f(int i) {
        r77 r77Var;
        String str = this.a;
        if (str == null || (r77Var = this.b) == null) {
            return;
        }
        r77Var.q(i, str);
    }

    @Override // k97
    public final void i(int i) {
        r77 r77Var;
        String str = this.a;
        if (str == null || (r77Var = this.b) == null) {
            return;
        }
        r77Var.r(i, str);
    }
}
