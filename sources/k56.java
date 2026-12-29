// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class k56 extends qdb {
    public final /* synthetic */ u56 D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k56(u56 u56Var, Context context, PointF pointF, float f, float f2, owa owaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, owaVar, document, obj);
        this.D0 = u56Var;
    }

    @Override // qdb
    public final void q(ic9 ic9Var) {
        PhotoViewer photoViewer = ((jm8) this.D0).Y1;
        yff yffVar = photoViewer.J2;
        if (yffVar == null) {
            return;
        }
        long S = yffVar.S();
        long j = photoViewer.A8;
        ic9Var.Q(S - (j > 0 ? j / 1000 : 0L));
    }
}
