// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jo6 extends d6 {
    public final /* synthetic */ vo6 a;

    public jo6(vo6 vo6Var) {
        this.a = vo6Var;
    }

    @Override // d6
    public final void b(int i) {
        vo6 vo6Var = this.a;
        if (i == -1) {
            vo6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                vo6Var.K0(false);
                return;
            }
            if (i == 6) {
                vo6Var.J0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && vo6Var.I != null) {
                vo6Var.L0();
                vo6Var.I.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = vo6Var.M0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            vo6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
