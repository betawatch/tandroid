// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class jn9 extends v16 {
    public final jc1 e;

    public jn9(jc1 jc1Var) {
        this.e = jc1Var;
    }

    @Override // v16
    public final boolean k() {
        return false;
    }

    @Override // v16
    public final void l(Throwable th) {
        this.e.resumeWith(mjc.a);
    }
}
