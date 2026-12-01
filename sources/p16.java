// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class p16 extends w8b {
    public final /* synthetic */ z16 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p16(z16 z16Var, Context context, PointF pointF, float f, float f2, pra praVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, praVar, document, obj);
        this.A0 = z16Var;
    }

    @Override // w8b
    public final void q(r69 r69Var) {
        PhotoViewer photoViewer = ((tg8) this.A0).j2;
        okc okcVar = photoViewer.G2;
        if (okcVar == null) {
            return;
        }
        long S = okcVar.S();
        long j = photoViewer.s8;
        r69Var.P(S - (j > 0 ? j / 1000 : 0L));
    }
}
