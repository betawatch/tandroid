// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class fx3 extends Dialog {
    public final /* synthetic */ zv0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx3(zv0 zv0Var, Context context) {
        super(context);
        this.a = zv0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        gx3 gx3Var = (gx3) this.a.b;
        gx3Var.a.m(false);
        gx3Var.a.f();
    }
}
