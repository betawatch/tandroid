// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ks0 extends os0 {
    public final /* synthetic */ ps0 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks0(ps0 ps0Var, Context context) {
        super(ps0Var, context);
        this.w = ps0Var;
    }

    @Override // os0, ig9
    public final void f() {
        super.f();
        ps0 ps0Var = this.w;
        if (ps0Var.r.getVisibility() == 0) {
            ps0Var.x.f();
        }
        wcb wcbVar = ps0Var.E;
        if (wcbVar != null) {
            ofb ofbVar = this.e;
            wcbVar.e(ofbVar != null && ofbVar.C, true);
        }
    }
}
