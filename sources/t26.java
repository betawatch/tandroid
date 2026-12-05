// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class t26 extends dbb {
    public final /* synthetic */ d36 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t26(d36 d36Var, Context context, PointF pointF, float f, float f2, sta staVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, staVar, document, obj);
        this.A0 = d36Var;
    }

    @Override // dbb
    public final void q(u89 u89Var) {
        PhotoViewer photoViewer = ((ri8) this.A0).n2;
        bnc bncVar = photoViewer.G2;
        if (bncVar == null) {
            return;
        }
        long S = bncVar.S();
        long j = photoViewer.s8;
        u89Var.Q(S - (j > 0 ? j / 1000 : 0L));
    }
}
