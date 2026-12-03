// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class jw3 extends Dialog {
    public final /* synthetic */ ov0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw3(ov0 ov0Var, Context context) {
        super(context);
        this.a = ov0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        kw3 kw3Var = (kw3) this.a.b;
        kw3Var.a.m(false);
        kw3Var.a.f();
    }
}
