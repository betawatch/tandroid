// default package

import android.content.Intent;
import android.net.Uri;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fj6 extends c6 {
    public final /* synthetic */ qj6 a;

    public fj6(qj6 qj6Var) {
        this.a = qj6Var;
    }

    @Override // c6
    public final void b(int i) {
        qj6 qj6Var = this.a;
        if (i == -1) {
            qj6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                qj6Var.K0(false);
                return;
            }
            if (i == 6) {
                qj6Var.J0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && qj6Var.I != null) {
                qj6Var.L0();
                qj6Var.I.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            t0c t0cVar = qj6Var.M0.k.media.geo;
            double d = t0cVar.lat;
            double d2 = t0cVar._long;
            qj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
