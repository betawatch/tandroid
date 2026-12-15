// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ub6 extends l79 {
    public final /* synthetic */ xb6 p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub6(xb6 xb6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = xb6Var;
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}
