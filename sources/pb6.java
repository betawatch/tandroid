// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pb6 extends mnb {
    public final /* synthetic */ zb6 D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb6(zb6 zb6Var, Context context, PointF pointF, float f, float f2, c6b c6bVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, c6bVar, document, obj);
        this.D0 = zb6Var;
    }

    @Override // mnb
    public final void q(vj9 vj9Var) {
        PhotoViewer photoViewer = ((ft8) this.D0).Y1;
        m2d m2dVar = photoViewer.J2;
        if (m2dVar == null) {
            return;
        }
        long S = m2dVar.S();
        long j = photoViewer.w8;
        vj9Var.Q(S - (j > 0 ? j / 1000 : 0L));
    }
}
