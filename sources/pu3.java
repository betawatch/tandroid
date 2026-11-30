// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class pu3 extends Dialog {
    public final /* synthetic */ qu0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu3(qu0 qu0Var, Context context) {
        super(context);
        this.a = qu0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        qu3 qu3Var = (qu3) this.a.b;
        qu3Var.a.k(false);
        qu3Var.a.e();
    }
}
