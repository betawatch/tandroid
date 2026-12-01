// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mr0 extends qr0 {
    public final /* synthetic */ rr0 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mr0(rr0 rr0Var, Context context) {
        super(rr0Var, context);
        this.w = rr0Var;
    }

    @Override // qr0, bc9
    public final void f() {
        super.f();
        rr0 rr0Var = this.w;
        if (rr0Var.r.getVisibility() == 0) {
            rr0Var.x.f();
        }
        z7b z7bVar = rr0Var.E;
        if (z7bVar != null) {
            qab qabVar = this.e;
            z7bVar.e(qabVar != null && qabVar.C, true);
        }
    }
}
