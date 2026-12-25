// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mb6 extends nmb {
    public final /* synthetic */ wb6 D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb6(wb6 wb6Var, Context context, PointF pointF, float f, float f2, d5b d5bVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, d5bVar, document, obj);
        this.D0 = wb6Var;
    }

    @Override // nmb
    public final void q(vi9 vi9Var) {
        PhotoViewer photoViewer = ((fs8) this.D0).Y1;
        a1d a1dVar = photoViewer.J2;
        if (a1dVar == null) {
            return;
        }
        long S = a1dVar.S();
        long j = photoViewer.w8;
        vi9Var.Q(S - (j > 0 ? j / 1000 : 0L));
    }
}
