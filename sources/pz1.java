// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pz1 extends p8c {
    public final /* synthetic */ qz1 p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz1(qz1 qz1Var, Context context, e eVar, e9c e9cVar, wqb wqbVar) {
        super(context, eVar, e9cVar, wqbVar);
        this.p1 = qz1Var;
    }

    @Override // p8c, my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.p1.a;
        if (chatActivityEnterView.P3 == this) {
            chatActivityEnterView.P3 = null;
        }
        xz1 xz1Var = chatActivityEnterView.O3;
        if (xz1Var != null) {
            xz1Var.p(false);
        }
    }
}
