// default package

import android.app.Activity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class df5 extends p76 {
    public final /* synthetic */ ef5 O2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df5(ef5 ef5Var, ef5 ef5Var2, Activity activity, int i, int i2, ysb ysbVar) {
        super(i, i2, ysbVar, activity, ef5Var2);
        this.O2 = ef5Var;
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        this.O2.C0 = false;
    }

    @Override // yx0
    public final void i0() {
        this.O2.C0 = false;
    }
}
