// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cj6 extends d6 {
    public final /* synthetic */ oj6 a;

    public cj6(oj6 oj6Var) {
        this.a = oj6Var;
    }

    @Override // d6
    public final void b(int i) {
        oj6 oj6Var = this.a;
        if (i == -1) {
            oj6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                oj6Var.D0(false);
                return;
            }
            if (i == 6) {
                oj6Var.C0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && oj6Var.F != null) {
                oj6Var.E0();
                oj6Var.F.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = oj6Var.J0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            oj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
