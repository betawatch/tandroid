// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class oz5 extends l6b {
    public final /* synthetic */ yz5 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz5(yz5 yz5Var, Context context, PointF pointF, float f, float f2, cpa cpaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, cpaVar, document, obj);
        this.A0 = yz5Var;
    }

    @Override // l6b
    public final void q(j49 j49Var) {
        PhotoViewer photoViewer = ((he8) this.A0).d2;
        bic bicVar = photoViewer.G2;
        if (bicVar == null) {
            return;
        }
        long S = bicVar.S();
        long j = photoViewer.r8;
        j49Var.P(S - (j > 0 ? j / 1000 : 0L));
    }
}
