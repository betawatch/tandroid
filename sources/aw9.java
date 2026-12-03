// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aw9 implements md, kw7 {
    public final /* synthetic */ nw9 a;

    public /* synthetic */ aw9(nw9 nw9Var) {
        this.a = nw9Var;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        ds7.e().k(ds7.u2, new Object[0]);
    }

    @Override // kw7
    public final d9d p0(View view, d9d d9dVar) {
        eu5 g = d9dVar.a.g(647);
        nw9 nw9Var = this.a;
        nw9Var.R = g;
        nw9Var.f.requestLayout();
        return d9d.b;
    }
}
