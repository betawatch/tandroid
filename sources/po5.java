// default package

import android.app.Activity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class po5 extends rh6 {
    public final /* synthetic */ qo5 R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public po5(qo5 qo5Var, qo5 qo5Var2, Activity activity, int i, int i2, h8c h8cVar) {
        super(i, i2, h8cVar, activity, qo5Var2);
        this.R2 = qo5Var;
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        this.R2.F0 = false;
    }

    @Override // i01
    public final void i0() {
        this.R2.F0 = false;
    }
}
