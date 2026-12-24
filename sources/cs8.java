// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cs8 extends iob {
    public final /* synthetic */ ds8 p2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cs8(ds8 ds8Var, Context context, Object obj, TLObject tLObject, h8c h8cVar) {
        super(context, obj, tLObject, h8cVar);
        this.p2 = ds8Var;
    }

    @Override // iob, i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.p2.b;
        if (photoViewer.X3 == this) {
            photoViewer.X3 = null;
        }
    }
}
