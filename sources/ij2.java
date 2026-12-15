// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ij2 extends v16 implements hj2 {
    public final kj2 e;

    public ij2(kj2 kj2Var) {
        this.e = kj2Var;
    }

    @Override // hj2
    public final boolean a(Throwable th) {
        return j().m(th);
    }

    @Override // hj2
    public final r16 getParent() {
        return j();
    }

    @Override // v16
    public final boolean k() {
        return true;
    }

    @Override // v16
    public final void l(Throwable th) {
        ((f26) this.e).i(j());
    }
}
