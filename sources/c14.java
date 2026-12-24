// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class c14 extends Dialog {
    public final /* synthetic */ mx0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c14(mx0 mx0Var, Context context) {
        super(context);
        this.a = mx0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        d14 d14Var = (d14) this.a.b;
        d14Var.a.m(false);
        d14Var.a.f();
    }
}
