// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class hg8 extends nab {
    public final /* synthetic */ ig8 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg8(ig8 ig8Var, Context context, Object obj, TLObject tLObject, stb stbVar) {
        super(context, obj, tLObject, stbVar);
        this.m2 = ig8Var;
    }

    @Override // nab, ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.m2.b;
        if (photoViewer.U3 == this) {
            photoViewer.U3 = null;
        }
    }
}
