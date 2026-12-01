// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ez1 extends uac {
    public final /* synthetic */ fz1 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez1(fz1 fz1Var, Context context, e eVar, ibc ibcVar, atb atbVar) {
        super(context, eVar, ibcVar, atbVar);
        this.l1 = fz1Var;
    }

    @Override // uac, yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.l1.a;
        if (chatActivityEnterView.P3 == this) {
            chatActivityEnterView.P3 = null;
        }
        mz1 mz1Var = chatActivityEnterView.O3;
        if (mz1Var != null) {
            mz1Var.p(false);
        }
    }
}
