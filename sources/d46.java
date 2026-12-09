// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class d46 extends hcb {
    public final /* synthetic */ o46 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d46(o46 o46Var, Context context, PointF pointF, float f, float f2, cva cvaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, cvaVar, document, obj);
        this.A0 = o46Var;
    }

    @Override // hcb
    public final void q(ia9 ia9Var) {
        PhotoViewer photoViewer = ((ek8) this.A0).T1;
        doc docVar = photoViewer.G2;
        if (docVar == null) {
            return;
        }
        long S = docVar.S();
        long j = photoViewer.t8;
        ia9Var.Q(S - (j > 0 ? j / 1000 : 0L));
    }
}
