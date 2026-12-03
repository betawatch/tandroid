// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class kg6 extends d6 {
    public final /* synthetic */ wg6 a;

    public kg6(wg6 wg6Var) {
        this.a = wg6Var;
    }

    @Override // d6
    public final void b(int i) {
        wg6 wg6Var = this.a;
        if (i == -1) {
            wg6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                wg6Var.C0(false);
                return;
            }
            if (i == 6) {
                wg6Var.B0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && wg6Var.F != null) {
                wg6Var.D0();
                wg6Var.F.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = wg6Var.J0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            wg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
