// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class r06 extends r7b {
    public final /* synthetic */ b16 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r06(b16 b16Var, Context context, PointF pointF, float f, float f2, jqa jqaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, jqaVar, document, obj);
        this.A0 = b16Var;
    }

    @Override // r7b
    public final void q(p59 p59Var) {
        PhotoViewer photoViewer = ((pf8) this.A0).j2;
        jjc jjcVar = photoViewer.G2;
        if (jjcVar == null) {
            return;
        }
        long S = jjcVar.S();
        long j = photoViewer.s8;
        p59Var.P(S - (j > 0 ? j / 1000 : 0L));
    }
}
