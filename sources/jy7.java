// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jy7 extends q7a {
    public final /* synthetic */ oy7 d;

    public jy7(oy7 oy7Var) {
        this.d = oy7Var;
    }

    @Override // q7a
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override // q7a
    public final CharSequence d() {
        oy7 oy7Var = this.d;
        ymc ymcVar = oy7Var.v0;
        int i = oy7Var.I;
        return ymcVar != null ? (CharSequence) ymcVar.a(Integer.valueOf(i)) : oy7Var.d(i);
    }
}
