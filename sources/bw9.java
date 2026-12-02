// default package

import android.view.View;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
