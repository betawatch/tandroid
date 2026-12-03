// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class sz1 extends nbc {
    public final /* synthetic */ tz1 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz1(tz1 tz1Var, Context context, e eVar, bcc bccVar, stb stbVar) {
        super(context, eVar, bccVar, stbVar);
        this.l1 = tz1Var;
    }

    @Override // nbc, ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.l1.a;
        if (chatActivityEnterView.P3 == this) {
            chatActivityEnterView.P3 = null;
        }
        a02 a02Var = chatActivityEnterView.O3;
        if (a02Var != null) {
            a02Var.o(false);
        }
    }
}
