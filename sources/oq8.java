// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class oq8 extends lmb {
    public final /* synthetic */ pq8 p2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oq8(pq8 pq8Var, Context context, Object obj, TLObject tLObject, f6c f6cVar) {
        super(context, obj, tLObject, f6cVar);
        this.p2 = pq8Var;
    }

    @Override // lmb, jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.p2.b;
        if (photoViewer.X3 == this) {
            photoViewer.X3 = null;
        }
    }
}
