// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ks0 extends os0 {
    public final /* synthetic */ ps0 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks0(ps0 ps0Var, Context context) {
        super(ps0Var, context);
        this.w = ps0Var;
    }

    @Override // os0, fg9
    public final void f() {
        super.f();
        ps0 ps0Var = this.w;
        if (ps0Var.r.getVisibility() == 0) {
            ps0Var.x.f();
        }
        tcb tcbVar = ps0Var.E;
        if (tcbVar != null) {
            lfb lfbVar = this.e;
            tcbVar.e(lfbVar != null && lfbVar.C, true);
        }
    }
}
