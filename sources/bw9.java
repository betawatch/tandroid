// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bw9 implements nd, lw7 {
    public final /* synthetic */ ow9 a;

    public /* synthetic */ bw9(ow9 ow9Var) {
        this.a = ow9Var;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        es7.e().k(es7.u2, new Object[0]);
    }

    @Override // lw7
    public final d9d p0(View view, d9d d9dVar) {
        gu5 g = d9dVar.a.g(647);
        ow9 ow9Var = this.a;
        ow9Var.R = g;
        ow9Var.f.requestLayout();
        return d9d.b;
    }
}
