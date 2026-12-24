// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class qj6 extends d6 {
    public final /* synthetic */ ck6 a;

    public qj6(ck6 ck6Var) {
        this.a = ck6Var;
    }

    @Override // d6
    public final void b(int i) {
        ck6 ck6Var = this.a;
        if (i == -1) {
            ck6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                ck6Var.D0(false);
                return;
            }
            if (i == 6) {
                ck6Var.C0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && ck6Var.F != null) {
                ck6Var.E0();
                ck6Var.F.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = ck6Var.J0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            ck6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
