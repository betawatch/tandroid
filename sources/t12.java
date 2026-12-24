// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class t12 extends vqc {
    public final /* synthetic */ u12 o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t12(u12 u12Var, Context context, e eVar, jrc jrcVar, h8c h8cVar) {
        super(context, eVar, jrcVar, h8cVar);
        this.o1 = u12Var;
    }

    @Override // vqc, i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.o1.a;
        if (chatActivityEnterView.S3 == this) {
            chatActivityEnterView.S3 = null;
        }
        a22 a22Var = chatActivityEnterView.R3;
        if (a22Var != null) {
            a22Var.l(false);
        }
    }
}
