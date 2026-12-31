// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lg8 extends l7b {
    public final /* synthetic */ mg8 p2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg8(mg8 mg8Var, Context context, Object obj, TLObject tLObject, wue wueVar) {
        super(context, obj, tLObject, wueVar);
        this.p2 = mg8Var;
    }

    @Override // l7b, sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.p2.b;
        if (photoViewer.X3 == this) {
            photoViewer.X3 = null;
        }
    }
}
