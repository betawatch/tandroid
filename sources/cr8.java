// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class cr8 extends jnb {
    public final /* synthetic */ dr8 p2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr8(dr8 dr8Var, Context context, Object obj, TLObject tLObject, z6c z6cVar) {
        super(context, obj, tLObject, z6cVar);
        this.p2 = dr8Var;
    }

    @Override // jnb, h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.p2.b;
        if (photoViewer.X3 == this) {
            photoViewer.X3 = null;
        }
    }
}
