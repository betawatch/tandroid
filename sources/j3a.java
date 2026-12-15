// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class j3a extends c2 implements n03 {
    public final qz2 e;

    public j3a(qz2 qz2Var, d03 d03Var) {
        super(d03Var, true);
        this.e = qz2Var;
    }

    @Override // i26
    public final boolean A() {
        return true;
    }

    @Override // i26
    public void f(Object obj) {
        zhc.c(h1f.a(this.e), fae.a(obj));
    }

    @Override // i26
    public void g(Object obj) {
        this.e.resumeWith(fae.a(obj));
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
