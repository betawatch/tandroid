// default package

import android.app.Activity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ni5 extends cb6 {
    public final /* synthetic */ oi5 O2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni5(oi5 oi5Var, oi5 oi5Var2, Activity activity, int i, int i2, ayb aybVar) {
        super(i, i2, aybVar, activity, oi5Var2);
        this.O2 = oi5Var;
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
