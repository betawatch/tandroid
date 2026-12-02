// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class jg6 extends d6 {
    public final /* synthetic */ vg6 a;

    public jg6(vg6 vg6Var) {
        this.a = vg6Var;
    }

    @Override // d6
    public final void b(int i) {
        vg6 vg6Var = this.a;
        if (i == -1) {
            vg6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                vg6Var.C0(false);
                return;
            }
            if (i == 6) {
                vg6Var.B0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && vg6Var.F != null) {
                vg6Var.D0();
                vg6Var.F.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = vg6Var.J0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            vg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
