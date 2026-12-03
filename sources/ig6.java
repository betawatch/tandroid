// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ig6 extends d6 {
    public final /* synthetic */ ug6 a;

    public ig6(ug6 ug6Var) {
        this.a = ug6Var;
    }

    @Override // d6
    public final void b(int i) {
        ug6 ug6Var = this.a;
        if (i == -1) {
            ug6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                ug6Var.C0(false);
                return;
            }
            if (i == 6) {
                ug6Var.B0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && ug6Var.F != null) {
                ug6Var.D0();
                ug6Var.F.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = ug6Var.J0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            ug6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
