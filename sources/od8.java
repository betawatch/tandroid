// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class od8 extends p7b {
    public final /* synthetic */ pd8 q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od8(pd8 pd8Var, Context context, Object obj, TLObject tLObject, wqb wqbVar) {
        super(context, obj, tLObject, wqbVar);
        this.q2 = pd8Var;
    }

    @Override // p7b, my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.q2.b;
        if (photoViewer.U3 == this) {
            photoViewer.U3 = null;
        }
    }
}
