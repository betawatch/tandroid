// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qi5 extends qu4 {
    public final /* synthetic */ zi5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi5(zi5 zi5Var, Context context, int i) {
        super(context, i);
        this.r = zi5Var;
    }

    @Override // qu4
    public final void a(gj5 gj5Var) {
        super.a(gj5Var);
        this.r.w0();
    }

    @Override // qu4
    public final void b() {
        super.b();
        this.r.w0();
    }

    @Override // qu4
    public final void c(gj5 gj5Var) {
        zi5 zi5Var = this.r;
        if (gj5Var == zi5Var.Y) {
            zi5Var.Y = null;
        }
        if (gj5Var == zi5Var.Z) {
            zi5Var.Z = null;
        }
        super.c(gj5Var);
        zi5Var.w0();
    }
}
