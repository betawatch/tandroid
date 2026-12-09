// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qy9 implements vd, gz7 {
    public final /* synthetic */ dz9 a;

    public /* synthetic */ qy9(dz9 dz9Var) {
        this.a = dz9Var;
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        yv5 g = sbdVar.a.g(647);
        dz9 dz9Var = this.a;
        dz9Var.R = g;
        dz9Var.f.requestLayout();
        return sbd.b;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        dv7.e().k(dv7.w2, new Object[0]);
    }
}
