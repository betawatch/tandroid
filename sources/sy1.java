// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sy1 extends m9c {
    public final /* synthetic */ ty1 p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy1(ty1 ty1Var, Context context, e eVar, aac aacVar, trb trbVar) {
        super(context, eVar, aacVar, trbVar);
        this.p1 = ty1Var;
    }

    @Override // m9c, nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.p1.a;
        if (chatActivityEnterView.P3 == this) {
            chatActivityEnterView.P3 = null;
        }
        az1 az1Var = chatActivityEnterView.O3;
        if (az1Var != null) {
            az1Var.p(false);
        }
    }
}
