// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class pv3 extends Dialog {
    public final /* synthetic */ cv0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv3(cv0 cv0Var, Context context) {
        super(context);
        this.a = cv0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        qv3 qv3Var = (qv3) this.a.b;
        qv3Var.a.m(false);
        qv3Var.a.f();
    }
}
