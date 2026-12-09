// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class js0 extends ns0 {
    public final /* synthetic */ os0 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js0(os0 os0Var, Context context) {
        super(os0Var, context);
        this.w = os0Var;
    }

    @Override // ns0, mf9
    public final void f() {
        super.f();
        os0 os0Var = this.w;
        if (os0Var.r.getVisibility() == 0) {
            os0Var.x.f();
        }
        kbb kbbVar = os0Var.E;
        if (kbbVar != null) {
            eeb eebVar = this.e;
            kbbVar.e(eebVar != null && eebVar.C, true);
        }
    }
}
