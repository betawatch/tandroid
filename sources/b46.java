// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class b46 extends dcb {
    public final /* synthetic */ l46 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b46(l46 l46Var, Context context, PointF pointF, float f, float f2, wua wuaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, wuaVar, document, obj);
        this.A0 = l46Var;
    }

    @Override // dcb
    public final void q(z99 z99Var) {
        PhotoViewer photoViewer = ((vj8) this.A0).T1;
        tnc tncVar = photoViewer.G2;
        if (tncVar == null) {
            return;
        }
        long S = tncVar.S();
        long j = photoViewer.t8;
        z99Var.Q(S - (j > 0 ? j / 1000 : 0L));
    }
}
