// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class j26 extends q9b {
    public final /* synthetic */ t26 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j26(t26 t26Var, Context context, PointF pointF, float f, float f2, gsa gsaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, gsaVar, document, obj);
        this.A0 = t26Var;
    }

    @Override // q9b
    public final void q(l79 l79Var) {
        PhotoViewer photoViewer = ((kh8) this.A0).n2;
        mlc mlcVar = photoViewer.G2;
        if (mlcVar == null) {
            return;
        }
        long S = mlcVar.S();
        long j = photoViewer.s8;
        l79Var.P(S - (j > 0 ? j / 1000 : 0L));
    }
}
