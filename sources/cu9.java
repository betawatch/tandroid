// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class cu9 extends b2 implements ex2 {
    public final iw2 e;

    public cu9(iw2 iw2Var, uw2 uw2Var) {
        super(uw2Var, true);
        this.e = iw2Var;
    }

    @Override // jx5
    public final boolean A() {
        return true;
    }

    @Override // jx5
    public void f(Object obj) {
        p18.b(f1i.a(this.e), pph.a(obj));
    }

    @Override // jx5
    public void g(Object obj) {
        this.e.resumeWith(pph.a(obj));
    }

    @Override // ex2
    public final ex2 getCallerFrame() {
        iw2 iw2Var = this.e;
        if (iw2Var instanceof ex2) {
            return (ex2) iw2Var;
        }
        return null;
    }
}
