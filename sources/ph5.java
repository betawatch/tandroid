// default package

import android.app.Activity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ph5 extends fa6 {
    public final /* synthetic */ qh5 O2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ph5(qh5 qh5Var, qh5 qh5Var2, Activity activity, int i, int i2, iwb iwbVar) {
        super(i, i2, iwbVar, activity, qh5Var2);
        this.O2 = qh5Var;
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        super.dismiss();
        this.O2.C0 = false;
    }

    @Override // vy0
    public final void i0() {
        this.O2.C0 = false;
    }
}
