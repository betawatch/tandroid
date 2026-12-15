// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mz9 implements vd, sz7 {
    public final /* synthetic */ zz9 a;

    public /* synthetic */ mz9(zz9 zz9Var) {
        this.a = zz9Var;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        ov7.e().k(ov7.w2, new Object[0]);
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        sw5 g = eddVar.a.g(647);
        zz9 zz9Var = this.a;
        zz9Var.R = g;
        zz9Var.f.requestLayout();
        return edd.b;
    }
}
