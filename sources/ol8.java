// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ol8 extends ngb {
    public final /* synthetic */ pl8 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ol8(pl8 pl8Var, Context context, Object obj, TLObject tLObject, k0c k0cVar) {
        super(context, obj, tLObject, k0cVar);
        this.m2 = pl8Var;
    }

    @Override // ngb, ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.m2.b;
        if (photoViewer.U3 == this) {
            photoViewer.U3 = null;
        }
    }
}
