// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
