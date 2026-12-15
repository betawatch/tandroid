// default package

import android.app.Activity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mi5 extends bb6 {
    public final /* synthetic */ ni5 O2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi5(ni5 ni5Var, ni5 ni5Var2, Activity activity, int i, int i2, yxb yxbVar) {
        super(i, i2, yxbVar, activity, ni5Var2);
        this.O2 = ni5Var;
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.O2.C0 = false;
    }

    @Override // vy0
    public final void i0() {
        this.O2.C0 = false;
    }
}
