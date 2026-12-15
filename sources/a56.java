// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class a56 extends udb {
    public final /* synthetic */ k56 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a56(k56 k56Var, Context context, PointF pointF, float f, float f2, iwa iwaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, iwaVar, document, obj);
        this.A0 = k56Var;
    }

    @Override // udb
    public final void q(eb9 eb9Var) {
        PhotoViewer photoViewer = ((zk8) this.A0).U1;
        vpc vpcVar = photoViewer.G2;
        if (vpcVar == null) {
            return;
        }
        long S = vpcVar.S();
        long j = photoViewer.t8;
        eb9Var.Q(S - (j > 0 ? j / 1000 : 0L));
    }
}
