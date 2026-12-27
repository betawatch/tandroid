// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jp6 extends d6 {
    public final /* synthetic */ vp6 a;

    public jp6(vp6 vp6Var) {
        this.a = vp6Var;
    }

    @Override // d6
    public final void b(int i) {
        vp6 vp6Var = this.a;
        if (i == -1) {
            vp6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                vp6Var.K0(false);
                return;
            }
            if (i == 6) {
                vp6Var.J0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && vp6Var.I != null) {
                vp6Var.L0();
                vp6Var.I.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = vp6Var.M0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            vp6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
