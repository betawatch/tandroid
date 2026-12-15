// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class d3a extends c2 implements n03 {
    public final qz2 e;

    public d3a(qz2 qz2Var, d03 d03Var) {
        super(d03Var, true);
        this.e = qz2Var;
    }

    @Override // d26
    public final boolean A() {
        return true;
    }

    @Override // d26
    public void f(Object obj) {
        ohc.c(t0f.a(this.e), r9e.a(obj));
    }

    @Override // d26
    public void g(Object obj) {
        this.e.resumeWith(r9e.a(obj));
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
