// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class sy1 extends f8c {
    public final /* synthetic */ ty1 p1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy1(ty1 ty1Var, Context context, e eVar, t8c t8cVar, kqb kqbVar) {
        super(context, eVar, t8cVar, kqbVar);
        this.p1 = ty1Var;
    }

    @Override // f8c, nx0, android.app.Dialog, android.content.DialogInterface, ag0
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
