// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pp6 extends d6 {
    public final /* synthetic */ bq6 a;

    public pp6(bq6 bq6Var) {
        this.a = bq6Var;
    }

    @Override // d6
    public final void b(int i) {
        bq6 bq6Var = this.a;
        if (i == -1) {
            bq6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                bq6Var.K0(false);
                return;
            }
            if (i == 6) {
                bq6Var.J0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && bq6Var.I != null) {
                bq6Var.L0();
                bq6Var.I.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = bq6Var.M0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            bq6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
