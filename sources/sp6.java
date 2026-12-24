// default package

import android.content.Intent;
import android.net.Uri;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sp6 extends d6 {
    public final /* synthetic */ eq6 a;

    public sp6(eq6 eq6Var) {
        this.a = eq6Var;
    }

    @Override // d6
    public final void b(int i) {
        eq6 eq6Var = this.a;
        if (i == -1) {
            eq6Var.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 5) {
                eq6Var.K0(false);
                return;
            }
            if (i == 6) {
                eq6Var.J0(null);
                return;
            }
            if ((i == 2 || i == 3 || i == 4) && eq6Var.I != null) {
                eq6Var.L0();
                eq6Var.I.j(i != 3 ? i == 4 ? 2 : 0 : 1);
                return;
            }
            return;
        }
        try {
            TLRPC.GeoPoint geoPoint = eq6Var.M0.k.media.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            eq6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
