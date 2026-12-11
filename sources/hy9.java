// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hy9 implements ud, ty7 {
    public final /* synthetic */ uy9 a;

    public /* synthetic */ hy9(uy9 uy9Var) {
        this.a = uy9Var;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        xv5 g = kbdVar.a.g(647);
        uy9 uy9Var = this.a;
        uy9Var.R = g;
        uy9Var.f.requestLayout();
        return kbd.b;
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        ru7.e().k(ru7.w2, new Object[0]);
    }
}
