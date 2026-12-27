// default package

import android.app.Activity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class eo5 extends ih6 {
    public final /* synthetic */ fo5 R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo5(fo5 fo5Var, fo5 fo5Var2, Activity activity, int i, int i2, bqd bqdVar) {
        super(i, i2, bqdVar, activity, fo5Var2);
        this.R2 = fo5Var;
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        this.R2.F0 = false;
    }

    @Override // d01
    public final void j0() {
        this.R2.F0 = false;
    }
}
