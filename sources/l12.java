// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l12 extends n8e {
    public final /* synthetic */ m12 o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l12(m12 m12Var, Context context, e eVar, b9e b9eVar, bqd bqdVar) {
        super(context, eVar, b9eVar, bqdVar);
        this.o1 = m12Var;
    }

    @Override // n8e, d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.o1.a;
        if (chatActivityEnterView.S3 == this) {
            chatActivityEnterView.S3 = null;
        }
        s12 s12Var = chatActivityEnterView.R3;
        if (s12Var != null) {
            s12Var.k(false);
        }
    }
}
