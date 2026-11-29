// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bs0 extends fs0 {
    public final /* synthetic */ gs0 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs0(gs0 gs0Var, Context context) {
        super(gs0Var, context);
        this.w = gs0Var;
    }

    @Override // fs0, aa9
    public final void f() {
        super.f();
        gs0 gs0Var = this.w;
        if (gs0Var.r.getVisibility() == 0) {
            gs0Var.x.f();
        }
        v5b v5bVar = gs0Var.E;
        if (v5bVar != null) {
            m8b m8bVar = this.e;
            v5bVar.e(m8bVar != null && m8bVar.C, true);
        }
    }
}
