// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu9 implements fd, qu7 {
    public final /* synthetic */ vu9 a;

    public /* synthetic */ iu9(vu9 vu9Var) {
        this.a = vu9Var;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        os5 g = a7dVar.a.g(647);
        vu9 vu9Var = this.a;
        vu9Var.R = g;
        vu9Var.f.requestLayout();
        return a7d.b;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        lq7.e().k(lq7.u2, new Object[0]);
    }
}
