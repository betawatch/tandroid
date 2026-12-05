// default package

import android.app.Activity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fg5 extends u86 {
    public final /* synthetic */ gg5 O2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg5(gg5 gg5Var, gg5 gg5Var2, Activity activity, int i, int i2, hvb hvbVar) {
        super(i, i2, hvbVar, activity, gg5Var2);
        this.O2 = gg5Var;
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        this.O2.C0 = false;
    }

    @Override // ly0
    public final void i0() {
        this.O2.C0 = false;
    }
}
