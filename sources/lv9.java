// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lv9 implements ed, vv7 {
    public final /* synthetic */ yv9 a;

    public /* synthetic */ lv9(yv9 yv9Var) {
        this.a = yv9Var;
    }

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        kt5 g = f8dVar.a.g(647);
        yv9 yv9Var = this.a;
        yv9Var.R = g;
        yv9Var.f.requestLayout();
        return f8d.b;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        or7.e().k(or7.u2, new Object[0]);
    }
}
