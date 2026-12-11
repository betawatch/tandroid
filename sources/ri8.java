// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ri8 extends adb {
    public final /* synthetic */ si8 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri8(si8 si8Var, Context context, Object obj, TLObject tLObject, ewb ewbVar) {
        super(context, obj, tLObject, ewbVar);
        this.m2 = si8Var;
    }

    @Override // adb, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.m2.b;
        if (photoViewer.U3 == this) {
            photoViewer.U3 = null;
        }
    }
}
