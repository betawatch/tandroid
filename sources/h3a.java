// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class h3a extends c2 implements n03 {
    public final qz2 e;

    public h3a(qz2 qz2Var, d03 d03Var) {
        super(d03Var, true);
        this.e = qz2Var;
    }

    @Override // g26
    public final boolean A() {
        return true;
    }

    @Override // g26
    public void f(Object obj) {
        xhc.c(f1f.a(this.e), dae.a(obj));
    }

    @Override // g26
    public void g(Object obj) {
        this.e.resumeWith(dae.a(obj));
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
