// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bj6 extends d6 {
    public final /* synthetic */ nj6 a;

    public bj6(nj6 nj6Var) {
        this.a = nj6Var;
    }

    @Override // d6
    public final void b(int i) {
        nj6 nj6Var = this.a;
        if (i == -1) {
            nj6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                nj6Var.D0(false);
                return;
            }
            if (i == 6) {
                nj6Var.C0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && nj6Var.F != null) {
                nj6Var.E0();
                nj6Var.F.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = nj6Var.J0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            nj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
