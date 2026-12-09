// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ei6 extends d6 {
    public final /* synthetic */ qi6 a;

    public ei6(qi6 qi6Var) {
        this.a = qi6Var;
    }

    @Override // d6
    public final void b(int i) {
        qi6 qi6Var = this.a;
        if (i == -1) {
            qi6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                qi6Var.C0(false);
                return;
            }
            if (i == 6) {
                qi6Var.B0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && qi6Var.F != null) {
                qi6Var.D0();
                qi6Var.F.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = qi6Var.J0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            qi6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
