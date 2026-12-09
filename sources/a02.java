// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class a02 extends bec {
    public final /* synthetic */ b02 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a02(b02 b02Var, Context context, e eVar, pec pecVar, iwb iwbVar) {
        super(context, eVar, pecVar, iwbVar);
        this.l1 = b02Var;
    }

    @Override // bec, vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.l1.a;
        if (chatActivityEnterView.P3 == this) {
            chatActivityEnterView.P3 = null;
        }
        i02 i02Var = chatActivityEnterView.O3;
        if (i02Var != null) {
            i02Var.o(false);
        }
    }
}
