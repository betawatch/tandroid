// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class md6 extends d6 {
    public final /* synthetic */ yd6 a;

    public md6(yd6 yd6Var) {
        this.a = yd6Var;
    }

    @Override // d6
    public final void b(int i) {
        yd6 yd6Var = this.a;
        if (i == -1) {
            yd6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                yd6Var.B0(false);
                return;
            }
            if (i == 6) {
                yd6Var.A0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && yd6Var.F != null) {
                yd6Var.C0();
                yd6Var.F.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = yd6Var.J0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            yd6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
