// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ej6 extends d6 {
    public final /* synthetic */ qj6 a;

    public ej6(qj6 qj6Var) {
        this.a = qj6Var;
    }

    @Override // d6
    public final void b(int i) {
        qj6 qj6Var = this.a;
        if (i == -1) {
            qj6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                qj6Var.D0(false);
                return;
            }
            if (i == 6) {
                qj6Var.C0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && qj6Var.F != null) {
                qj6Var.E0();
                qj6Var.F.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = qj6Var.J0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            qj6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
