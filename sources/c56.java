// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class c56 extends wdb {
    public final /* synthetic */ m56 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c56(m56 m56Var, Context context, PointF pointF, float f, float f2, kwa kwaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, kwaVar, document, obj);
        this.A0 = m56Var;
    }

    @Override // wdb
    public final void q(gb9 gb9Var) {
        PhotoViewer photoViewer = ((bl8) this.A0).U1;
        xpc xpcVar = photoViewer.G2;
        if (xpcVar == null) {
            return;
        }
        long S = xpcVar.S();
        long j = photoViewer.t8;
        gb9Var.Q(S - (j > 0 ? j / 1000 : 0L));
    }
}
