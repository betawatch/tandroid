// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class ix3 extends Dialog {
    public final /* synthetic */ zv0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ix3(zv0 zv0Var, Context context) {
        super(context);
        this.a = zv0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        jx3 jx3Var = (jx3) this.a.b;
        jx3Var.a.m(false);
        jx3Var.a.f();
    }
}
