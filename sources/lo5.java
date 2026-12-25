// default package

import android.app.Activity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lo5 extends ph6 {
    public final /* synthetic */ mo5 R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo5(mo5 mo5Var, mo5 mo5Var2, Activity activity, int i, int i2, z6c z6cVar) {
        super(i, i2, z6cVar, activity, mo5Var2);
        this.R2 = mo5Var;
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        this.R2.F0 = false;
    }

    @Override // h01
    public final void i0() {
        this.R2.F0 = false;
    }
}
