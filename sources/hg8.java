// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class hg8 extends nab {
    public final /* synthetic */ ig8 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg8(ig8 ig8Var, Context context, Object obj, TLObject tLObject, stb stbVar) {
        super(context, obj, tLObject, stbVar);
        this.m2 = ig8Var;
    }

    @Override // nab, ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.m2.b;
        if (photoViewer.U3 == this) {
            photoViewer.U3 = null;
        }
    }
}
