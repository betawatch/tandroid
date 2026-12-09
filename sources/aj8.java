// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class aj8 extends fdb {
    public final /* synthetic */ bj8 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj8(bj8 bj8Var, Context context, Object obj, TLObject tLObject, iwb iwbVar) {
        super(context, obj, tLObject, iwbVar);
        this.m2 = bj8Var;
    }

    @Override // fdb, vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.m2.b;
        if (photoViewer.U3 == this) {
            photoViewer.U3 = null;
        }
    }
}
