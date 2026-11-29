// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jt9 implements fe, st7 {
    public final /* synthetic */ wt9 a;

    public /* synthetic */ jt9(wt9 wt9Var) {
        this.a = wt9Var;
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        gs5 g = t5dVar.a.g(647);
        wt9 wt9Var = this.a;
        wt9Var.R = g;
        wt9Var.f.requestLayout();
        return t5d.b;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        op7.e().k(op7.u2, new Object[0]);
    }
}
