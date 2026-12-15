// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sj8 extends meb {
    public final /* synthetic */ tj8 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj8(tj8 tj8Var, Context context, Object obj, TLObject tLObject, rxb rxbVar) {
        super(context, obj, tLObject, rxbVar);
        this.m2 = tj8Var;
    }

    @Override // meb, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.m2.b;
        if (photoViewer.U3 == this) {
            photoViewer.U3 = null;
        }
    }
}
