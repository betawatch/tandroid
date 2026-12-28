// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class az9 implements re, c08 {
    public final /* synthetic */ kz9 a;

    public /* synthetic */ az9(kz9 kz9Var) {
        this.a = kz9Var;
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        dx5 g = g0gVar.a.g(647);
        kz9 kz9Var = this.a;
        kz9Var.U = g;
        kz9Var.f.requestLayout();
        return g0g.b;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        yv7.e().k(yv7.w2, new Object[0]);
    }
}
