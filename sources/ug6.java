// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ug6 extends d6 {
    public final /* synthetic */ gh6 a;

    public ug6(gh6 gh6Var) {
        this.a = gh6Var;
    }

    @Override // d6
    public final void b(int i) {
        gh6 gh6Var = this.a;
        if (i == -1) {
            gh6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                gh6Var.C0(false);
                return;
            }
            if (i == 6) {
                gh6Var.B0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && gh6Var.F != null) {
                gh6Var.D0();
                gh6Var.F.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = gh6Var.J0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            gh6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
