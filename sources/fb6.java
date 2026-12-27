// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fb6 extends gmb {
    public final /* synthetic */ pb6 D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb6(pb6 pb6Var, Context context, PointF pointF, float f, float f2, w4b w4bVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, w4bVar, document, obj);
        this.D0 = pb6Var;
    }

    @Override // gmb
    public final void q(qi9 qi9Var) {
        PhotoViewer photoViewer = ((bs8) this.D0).Y1;
        cke ckeVar = photoViewer.J2;
        if (ckeVar == null) {
            return;
        }
        long S = ckeVar.S();
        long j = photoViewer.w8;
        qi9Var.Q(S - (j > 0 ? j / 1000 : 0L));
    }
}
