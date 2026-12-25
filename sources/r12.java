// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class r12 extends mpc {
    public final /* synthetic */ s12 o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r12(s12 s12Var, Context context, e eVar, aqc aqcVar, z6c z6cVar) {
        super(context, eVar, aqcVar, z6cVar);
        this.o1 = s12Var;
    }

    @Override // mpc, h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.o1.a;
        if (chatActivityEnterView.S3 == this) {
            chatActivityEnterView.S3 = null;
        }
        y12 y12Var = chatActivityEnterView.R3;
        if (y12Var != null) {
            y12Var.l(false);
        }
    }
}
