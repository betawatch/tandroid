// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bw9 implements md, lw7 {
    public final /* synthetic */ ow9 a;

    public /* synthetic */ bw9(ow9 ow9Var) {
        this.a = ow9Var;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        es7.e().k(es7.u2, new Object[0]);
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        fu5 g = e9dVar.a.g(647);
        ow9 ow9Var = this.a;
        ow9Var.R = g;
        ow9Var.f.requestLayout();
        return e9d.b;
    }
}
