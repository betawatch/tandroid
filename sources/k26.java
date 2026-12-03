// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class k26 extends q9b {
    public final /* synthetic */ u26 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k26(u26 u26Var, Context context, PointF pointF, float f, float f2, gsa gsaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, gsaVar, document, obj);
        this.A0 = u26Var;
    }

    @Override // q9b
    public final void q(l79 l79Var) {
        PhotoViewer photoViewer = ((kh8) this.A0).n2;
        mlc mlcVar = photoViewer.G2;
        if (mlcVar == null) {
            return;
        }
        long S = mlcVar.S();
        long j = photoViewer.s8;
        l79Var.Q(S - (j > 0 ? j / 1000 : 0L));
    }
}
