// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rz1 extends w0f {
    public final /* synthetic */ sz1 o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rz1(sz1 sz1Var, Context context, e eVar, g1f g1fVar, wie wieVar) {
        super(context, eVar, g1fVar, wieVar);
        this.o1 = sz1Var;
    }

    @Override // w0f, dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.o1.a;
        if (chatActivityEnterView.S3 == this) {
            chatActivityEnterView.S3 = null;
        }
        yz1 yz1Var = chatActivityEnterView.R3;
        if (yz1Var != null) {
            yz1Var.k(false);
        }
    }
}
