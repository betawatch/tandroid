// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class j06 extends s6b {
    public final /* synthetic */ t06 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j06(t06 t06Var, Context context, PointF pointF, float f, float f2, kpa kpaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, kpaVar, document, obj);
        this.A0 = t06Var;
    }

    @Override // s6b
    public final void q(q49 q49Var) {
        PhotoViewer photoViewer = ((re8) this.A0).j2;
        mic micVar = photoViewer.G2;
        if (micVar == null) {
            return;
        }
        long S = micVar.S();
        long j = photoViewer.s8;
        q49Var.P(S - (j > 0 ? j / 1000 : 0L));
    }
}
