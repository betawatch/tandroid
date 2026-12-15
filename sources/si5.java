// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class si5 extends su4 {
    public final /* synthetic */ bj5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si5(bj5 bj5Var, Context context, int i) {
        super(context, i);
        this.r = bj5Var;
    }

    @Override // su4
    public final void a(ij5 ij5Var) {
        super.a(ij5Var);
        this.r.w0();
    }

    @Override // su4
    public final void b() {
        super.b();
        this.r.w0();
    }

    @Override // su4
    public final void c(ij5 ij5Var) {
        bj5 bj5Var = this.r;
        if (ij5Var == bj5Var.Y) {
            bj5Var.Y = null;
        }
        if (ij5Var == bj5Var.Z) {
            bj5Var.Z = null;
        }
        super.c(ij5Var);
        bj5Var.w0();
    }
}
