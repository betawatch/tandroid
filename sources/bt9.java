// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bt9 implements ed, it7 {
    public final /* synthetic */ ot9 a;

    public /* synthetic */ bt9(ot9 ot9Var) {
        this.a = ot9Var;
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        lr5 g = i5dVar.a.g(647);
        ot9 ot9Var = this.a;
        ot9Var.R = g;
        ot9Var.f.requestLayout();
        return i5d.b;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        ep7.e().k(ep7.v2, new Object[0]);
    }
}
