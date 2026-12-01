// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pf6 extends d6 {
    public final /* synthetic */ bg6 a;

    public pf6(bg6 bg6Var) {
        this.a = bg6Var;
    }

    @Override // d6
    public final void b(int i) {
        bg6 bg6Var = this.a;
        if (i == -1) {
            bg6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                bg6Var.B0(false);
                return;
            }
            if (i == 6) {
                bg6Var.A0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && bg6Var.F != null) {
                bg6Var.C0();
                bg6Var.F.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = bg6Var.J0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            bg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
