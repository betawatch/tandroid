// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kv9 implements ed, uv7 {
    public final /* synthetic */ xv9 a;

    public /* synthetic */ kv9(xv9 xv9Var) {
        this.a = xv9Var;
    }

    @Override // uv7
    public final e8d q0(View view, e8d e8dVar) {
        lt5 g = e8dVar.a.g(647);
        xv9 xv9Var = this.a;
        xv9Var.R = g;
        xv9Var.f.requestLayout();
        return e8d.b;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        nr7.e().k(nr7.u2, new Object[0]);
    }
}
