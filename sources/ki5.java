// default package

import android.app.Activity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ki5 extends za6 {
    public final /* synthetic */ li5 O2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki5(li5 li5Var, li5 li5Var2, Activity activity, int i, int i2, rxb rxbVar) {
        super(i, i2, rxbVar, activity, li5Var2);
        this.O2 = li5Var;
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
