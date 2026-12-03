// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class tz9 extends c2 implements uz2 {
    public final xy2 e;

    public tz9(xy2 xy2Var, kz2 kz2Var) {
        super(kz2Var, true);
        this.e = xy2Var;
    }

    @Override // qz5
    public final boolean A() {
        return true;
    }

    @Override // qz5
    public void f(Object obj) {
        rdc.c(qwe.a(this.e), l5e.a(obj));
    }

    @Override // qz5
    public void g(Object obj) {
        this.e.resumeWith(l5e.a(obj));
    }

    @Override // uz2
    public final uz2 getCallerFrame() {
        xy2 xy2Var = this.e;
        if (xy2Var instanceof uz2) {
            return (uz2) xy2Var;
        }
        return null;
    }
}
