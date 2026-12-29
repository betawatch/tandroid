// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gl8 extends meb {
    public final /* synthetic */ hl8 p2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl8(hl8 hl8Var, Context context, Object obj, TLObject tLObject, ule uleVar) {
        super(context, obj, tLObject, uleVar);
        this.p2 = hl8Var;
    }

    @Override // meb, dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.p2.b;
        if (photoViewer.X3 == this) {
            photoViewer.X3 = null;
        }
    }
}
