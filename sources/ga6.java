// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ga6 extends olb {
    public final /* synthetic */ ra6 D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga6(ra6 ra6Var, Context context, PointF pointF, float f, float f2, g4b g4bVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, g4bVar, document, obj);
        this.D0 = ra6Var;
    }

    @Override // olb
    public final void q(bi9 bi9Var) {
        PhotoViewer photoViewer = ((sr8) this.D0).X1;
        b0d b0dVar = photoViewer.J2;
        if (b0dVar == null) {
            return;
        }
        long S = b0dVar.S();
        long j = photoViewer.w8;
        bi9Var.Q(S - (j > 0 ? j / 1000 : 0L));
    }
}
