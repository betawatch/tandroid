// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class v02 extends qoc {
    public final /* synthetic */ w02 o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v02(w02 w02Var, Context context, e eVar, epc epcVar, f6c f6cVar) {
        super(context, eVar, epcVar, f6cVar);
        this.o1 = w02Var;
    }

    @Override // qoc, jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.o1.a;
        if (chatActivityEnterView.S3 == this) {
            chatActivityEnterView.S3 = null;
        }
        c12 c12Var = chatActivityEnterView.R3;
        if (c12Var != null) {
            c12Var.j(false);
        }
    }
}
