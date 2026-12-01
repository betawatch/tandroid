// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qf8 extends t9b {
    public final /* synthetic */ rf8 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qf8(rf8 rf8Var, Context context, Object obj, TLObject tLObject, ysb ysbVar) {
        super(context, obj, tLObject, ysbVar);
        this.m2 = rf8Var;
    }

    @Override // t9b, yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.m2.b;
        if (photoViewer.U3 == this) {
            photoViewer.U3 = null;
        }
    }
}
