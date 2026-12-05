// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jx9 implements nd, ux7 {
    public final /* synthetic */ wx9 a;

    public /* synthetic */ jx9(wx9 wx9Var) {
        this.a = wx9Var;
    }

    @Override // ux7
    public final tad A0(View view, tad tadVar) {
        nu5 g = tadVar.a.g(647);
        wx9 wx9Var = this.a;
        wx9Var.R = g;
        wx9Var.f.requestLayout();
        return tad.b;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        rt7.e().k(rt7.w2, new Object[0]);
    }
}
