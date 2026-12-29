// default package

import android.content.Intent;
import android.net.Uri;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ak6 extends c6 {
    public final /* synthetic */ lk6 a;

    public ak6(lk6 lk6Var) {
        this.a = lk6Var;
    }

    @Override // c6
    public final void b(int i) {
        lk6 lk6Var = this.a;
        if (i == -1) {
            lk6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                lk6Var.K0(false);
                return;
            }
            if (i == 6) {
                lk6Var.J0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && lk6Var.I != null) {
                lk6Var.L0();
                lk6Var.I.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            k3c k3cVar = lk6Var.M0.k.media.geo;
            double d = k3cVar.lat;
            double d2 = k3cVar._long;
            lk6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
