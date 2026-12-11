// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class di6 extends d6 {
    public final /* synthetic */ pi6 a;

    public di6(pi6 pi6Var) {
        this.a = pi6Var;
    }

    @Override // d6
    public final void b(int i) {
        pi6 pi6Var = this.a;
        if (i == -1) {
            pi6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                pi6Var.D0(false);
                return;
            }
            if (i == 6) {
                pi6Var.C0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && pi6Var.F != null) {
                pi6Var.E0();
                pi6Var.F.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = pi6Var.J0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            pi6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
