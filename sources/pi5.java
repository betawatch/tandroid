// default package

import android.app.Activity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pi5 extends eb6 {
    public final /* synthetic */ qi5 O2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi5(qi5 qi5Var, qi5 qi5Var2, Activity activity, int i, int i2, cyb cybVar) {
        super(i, i2, cybVar, activity, qi5Var2);
        this.O2 = qi5Var;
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
