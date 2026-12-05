// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class lw3 extends Dialog {
    public final /* synthetic */ pv0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lw3(pv0 pv0Var, Context context) {
        super(context);
        this.a = pv0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        mw3 mw3Var = (mw3) this.a.b;
        mw3Var.a.m(false);
        mw3Var.a.f();
    }
}
