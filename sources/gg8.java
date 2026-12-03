// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gg8 extends mab {
    public final /* synthetic */ hg8 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg8(hg8 hg8Var, Context context, Object obj, TLObject tLObject, rtb rtbVar) {
        super(context, obj, tLObject, rtbVar);
        this.m2 = hg8Var;
    }

    @Override // mab, ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.m2.b;
        if (photoViewer.U3 == this) {
            photoViewer.U3 = null;
        }
    }
}
