// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
