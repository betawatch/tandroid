// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class re6 extends d6 {
    public final /* synthetic */ df6 a;

    public re6(df6 df6Var) {
        this.a = df6Var;
    }

    @Override // d6
    public final void b(int i) {
        df6 df6Var = this.a;
        if (i == -1) {
            df6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                df6Var.B0(false);
                return;
            }
            if (i == 6) {
                df6Var.A0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && df6Var.F != null) {
                df6Var.C0();
                df6Var.F.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = df6Var.J0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            df6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
