// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m12 extends z9e {
    public final /* synthetic */ n12 o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m12(n12 n12Var, Context context, e eVar, nae naeVar, krd krdVar) {
        super(context, eVar, naeVar, krdVar);
        this.o1 = n12Var;
    }

    @Override // z9e, d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.o1.a;
        if (chatActivityEnterView.S3 == this) {
            chatActivityEnterView.S3 = null;
        }
        t12 t12Var = chatActivityEnterView.R3;
        if (t12Var != null) {
            t12Var.k(false);
        }
    }
}
