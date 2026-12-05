// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class oh8 extends zbb {
    public final /* synthetic */ ph8 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oh8(ph8 ph8Var, Context context, Object obj, TLObject tLObject, hvb hvbVar) {
        super(context, obj, tLObject, hvbVar);
        this.m2 = ph8Var;
    }

    @Override // zbb, ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.m2.b;
        if (photoViewer.U3 == this) {
            photoViewer.U3 = null;
        }
    }
}
