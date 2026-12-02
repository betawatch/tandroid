// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class rf8 extends u9b {
    public final /* synthetic */ sf8 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf8(sf8 sf8Var, Context context, Object obj, TLObject tLObject, atb atbVar) {
        super(context, obj, tLObject, atbVar);
        this.m2 = sf8Var;
    }

    @Override // u9b, yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.m2.b;
        if (photoViewer.U3 == this) {
            photoViewer.U3 = null;
        }
    }
}
