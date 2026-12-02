// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class o16 extends x8b {
    public final /* synthetic */ y16 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o16(y16 y16Var, Context context, PointF pointF, float f, float f2, qra qraVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, qraVar, document, obj);
        this.A0 = y16Var;
    }

    @Override // x8b
    public final void q(t69 t69Var) {
        PhotoViewer photoViewer = ((ug8) this.A0).j2;
        rkc rkcVar = photoViewer.G2;
        if (rkcVar == null) {
            return;
        }
        long S = rkcVar.S();
        long j = photoViewer.s8;
        t69Var.P(S - (j > 0 ? j / 1000 : 0L));
    }
}
