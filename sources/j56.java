// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class j56 extends xbb {
    public final /* synthetic */ t56 D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j56(t56 t56Var, Context context, PointF pointF, float f, float f2, uua uuaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, uuaVar, document, obj);
        this.D0 = t56Var;
    }

    @Override // xbb
    public final void q(pa9 pa9Var) {
        PhotoViewer photoViewer = ((rk8) this.D0).Y1;
        ccf ccfVar = photoViewer.J2;
        if (ccfVar == null) {
            return;
        }
        long S = ccfVar.S();
        long j = photoViewer.w8;
        pa9Var.Q(S - (j > 0 ? j / 1000 : 0L));
    }
}
