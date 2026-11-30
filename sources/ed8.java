// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ed8 extends i7b {
    public final /* synthetic */ fd8 q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed8(fd8 fd8Var, Context context, Object obj, TLObject tLObject, kqb kqbVar) {
        super(context, obj, tLObject, kqbVar);
        this.q2 = fd8Var;
    }

    @Override // i7b, nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.q2.b;
        if (photoViewer.U3 == this) {
            photoViewer.U3 = null;
        }
    }
}
