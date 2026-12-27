// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lp6 extends d6 {
    public final /* synthetic */ xp6 a;

    public lp6(xp6 xp6Var) {
        this.a = xp6Var;
    }

    @Override // d6
    public final void b(int i) {
        xp6 xp6Var = this.a;
        if (i == -1) {
            xp6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                xp6Var.K0(false);
                return;
            }
            if (i == 6) {
                xp6Var.J0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && xp6Var.I != null) {
                xp6Var.L0();
                xp6Var.I.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = xp6Var.M0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            xp6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
