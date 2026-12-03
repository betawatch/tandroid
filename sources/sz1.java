// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
