// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class of6 extends d6 {
    public final /* synthetic */ ag6 a;

    public of6(ag6 ag6Var) {
        this.a = ag6Var;
    }

    @Override // d6
    public final void b(int i) {
        ag6 ag6Var = this.a;
        if (i == -1) {
            ag6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                ag6Var.C0(false);
                return;
            }
            if (i == 6) {
                ag6Var.B0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && ag6Var.F != null) {
                ag6Var.D0();
                ag6Var.F.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = ag6Var.J0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            ag6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
