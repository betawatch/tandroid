// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class nca extends b2 implements u23 {
    public final x13 e;

    public nca(x13 x13Var, k23 k23Var) {
        super(k23Var, true);
        this.e = x13Var;
    }

    @Override // v86
    public final boolean A() {
        return true;
    }

    @Override // v86
    public void f(Object obj) {
        we8.b(jef.a(this.e), v1f.a(obj));
    }

    @Override // v86
    public void g(Object obj) {
        this.e.resumeWith(v1f.a(obj));
    }

    @Override // u23
    public final u23 getCallerFrame() {
        x13 x13Var = this.e;
        if (x13Var instanceof u23) {
            return (u23) x13Var;
        }
        return null;
    }
}
