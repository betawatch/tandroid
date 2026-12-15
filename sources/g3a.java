// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class g3a extends c2 implements n03 {
    public final qz2 e;

    public g3a(qz2 qz2Var, d03 d03Var) {
        super(d03Var, true);
        this.e = qz2Var;
    }

    @Override // f26
    public final boolean A() {
        return true;
    }

    @Override // f26
    public void f(Object obj) {
        vhc.c(d1f.a(this.e), bae.a(obj));
    }

    @Override // f26
    public void g(Object obj) {
        this.e.resumeWith(bae.a(obj));
    }

    @Override // n03
    public final n03 getCallerFrame() {
        qz2 qz2Var = this.e;
        if (qz2Var instanceof n03) {
            return (n03) qz2Var;
        }
        return null;
    }
}
