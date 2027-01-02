// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq9 implements te, vu7 {
    public final /* synthetic */ vq9 a;

    public /* synthetic */ mq9(vq9 vq9Var) {
        this.a = vq9Var;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        jq7.e().k(jq7.w2, new Object[0]);
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        wr5 g = mbgVar.a.g(647);
        vq9 vq9Var = this.a;
        vq9Var.U = g;
        vq9Var.f.requestLayout();
        return mbg.b;
    }
}
