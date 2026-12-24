// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class pz1 extends pic {
    public final /* synthetic */ qz1 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz1(qz1 qz1Var, Context context, e eVar, djc djcVar, k0c k0cVar) {
        super(context, eVar, djcVar, k0cVar);
        this.l1 = qz1Var;
    }

    @Override // pic, ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.l1.a;
        if (chatActivityEnterView.P3 == this) {
            chatActivityEnterView.P3 = null;
        }
        xz1 xz1Var = chatActivityEnterView.O3;
        if (xz1Var != null) {
            xz1Var.n(false);
        }
    }
}
