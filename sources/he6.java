// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class he6 extends d6 {
    public final /* synthetic */ te6 a;

    public he6(te6 te6Var) {
        this.a = te6Var;
    }

    @Override // d6
    public final void b(int i) {
        te6 te6Var = this.a;
        if (i == -1) {
            te6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                te6Var.C0(false);
                return;
            }
            if (i == 6) {
                te6Var.B0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && te6Var.F != null) {
                te6Var.D0();
                te6Var.F.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = te6Var.J0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            te6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
