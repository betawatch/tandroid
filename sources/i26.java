// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class i26 extends p9b {
    public final /* synthetic */ s26 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i26(s26 s26Var, Context context, PointF pointF, float f, float f2, fsa fsaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, fsaVar, document, obj);
        this.A0 = s26Var;
    }

    @Override // p9b
    public final void q(k79 k79Var) {
        PhotoViewer photoViewer = ((jh8) this.A0).n2;
        llc llcVar = photoViewer.G2;
        if (llcVar == null) {
            return;
        }
        long S = llcVar.S();
        long j = photoViewer.s8;
        k79Var.Q(S - (j > 0 ? j / 1000 : 0L));
    }
}
