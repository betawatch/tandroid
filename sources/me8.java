// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class me8 extends p8b {
    public final /* synthetic */ ne8 q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me8(ne8 ne8Var, Context context, Object obj, TLObject tLObject, trb trbVar) {
        super(context, obj, tLObject, trbVar);
        this.q2 = ne8Var;
    }

    @Override // p8b, nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.q2.b;
        if (photoViewer.U3 == this) {
            photoViewer.U3 = null;
        }
    }
}
