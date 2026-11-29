// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class nv3 extends Dialog {
    public final /* synthetic */ qv0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv3(qv0 qv0Var, Context context) {
        super(context);
        this.a = qv0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        ov3 ov3Var = (ov3) this.a.b;
        ov3Var.a.k(false);
        ov3Var.a.e();
    }
}
