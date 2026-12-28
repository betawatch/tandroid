// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class oj8 extends tcb {
    public final /* synthetic */ pj8 p2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj8(pj8 pj8Var, Context context, Object obj, TLObject tLObject, wie wieVar) {
        super(context, obj, tLObject, wieVar);
        this.p2 = pj8Var;
    }

    @Override // tcb, dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.p2.b;
        if (photoViewer.X3 == this) {
            photoViewer.X3 = null;
        }
    }
}
