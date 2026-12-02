// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class mr0 extends qr0 {
    public final /* synthetic */ rr0 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mr0(rr0 rr0Var, Context context) {
        super(rr0Var, context);
        this.w = rr0Var;
    }

    @Override // qr0, cc9
    public final void f() {
        super.f();
        rr0 rr0Var = this.w;
        if (rr0Var.r.getVisibility() == 0) {
            rr0Var.x.f();
        }
        a8b a8bVar = rr0Var.E;
        if (a8bVar != null) {
            rab rabVar = this.e;
            a8bVar.e(rabVar != null && rabVar.C, true);
        }
    }
}
