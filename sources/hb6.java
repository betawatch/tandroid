// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hb6 extends fnb {
    public final /* synthetic */ rb6 D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb6(rb6 rb6Var, Context context, PointF pointF, float f, float f2, v5b v5bVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, v5bVar, document, obj);
        this.D0 = rb6Var;
    }

    @Override // fnb
    public final void q(qj9 qj9Var) {
        PhotoViewer photoViewer = ((bt8) this.D0).Y1;
        rle rleVar = photoViewer.J2;
        if (rleVar == null) {
            return;
        }
        long S = rleVar.S();
        long j = photoViewer.w8;
        qj9Var.Q(S - (j > 0 ? j / 1000 : 0L));
    }
}
