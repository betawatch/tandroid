// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sd8 extends i2b {
    public final /* synthetic */ td8 p2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd8(td8 td8Var, Context context, Object obj, TLObject tLObject, ave aveVar) {
        super(context, obj, tLObject, aveVar);
        this.p2 = td8Var;
    }

    @Override // i2b, ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.p2.b;
        if (photoViewer.X3 == this) {
            photoViewer.X3 = null;
        }
    }
}
