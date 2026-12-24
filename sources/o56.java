// default package

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class o56 extends rfb {
    public final /* synthetic */ y56 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o56(y56 y56Var, Context context, PointF pointF, float f, float f2, jya jyaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, jyaVar, document, obj);
        this.A0 = y56Var;
    }

    @Override // rfb
    public final void q(cd9 cd9Var) {
        PhotoViewer photoViewer = ((sm8) this.A0).V1;
        ctc ctcVar = photoViewer.G2;
        if (ctcVar == null) {
            return;
        }
        long S = ctcVar.S();
        long j = photoViewer.t8;
        cd9Var.Q(S - (j > 0 ? j / 1000 : 0L));
    }
}
