// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
