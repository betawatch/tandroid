// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class jx3 extends Dialog {
    public final /* synthetic */ vv0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jx3(vv0 vv0Var, Context context) {
        super(context);
        this.a = vv0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        kx3 kx3Var = (kx3) this.a.b;
        kx3Var.a.m(false);
        kx3Var.a.f();
    }
}
