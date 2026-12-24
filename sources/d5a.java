// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class d5a extends c2 implements k03 {
    public final nz2 e;

    public d5a(nz2 nz2Var, a03 a03Var) {
        super(a03Var, true);
        this.e = nz2Var;
    }

    @Override // t26
    public final boolean A() {
        return true;
    }

    @Override // t26
    public void f(Object obj) {
        k88.b(l4f.a(this.e), ade.a(obj));
    }

    @Override // t26
    public void g(Object obj) {
        this.e.resumeWith(ade.a(obj));
    }

    @Override // k03
    public final k03 getCallerFrame() {
        nz2 nz2Var = this.e;
        if (nz2Var instanceof k03) {
            return (k03) nz2Var;
        }
        return null;
    }
}
