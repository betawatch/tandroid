// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class hx3 extends Dialog {
    public final /* synthetic */ zv0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx3(zv0 zv0Var, Context context) {
        super(context);
        this.a = zv0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        ix3 ix3Var = (ix3) this.a.b;
        ix3Var.a.m(false);
        ix3Var.a.f();
    }
}
