// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
