// default package

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class nx6 extends MediaRouter2$TransferCallback {
    public final /* synthetic */ ox6 a;

    public nx6(ox6 ox6Var) {
        this.a = ox6Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        ox6 ox6Var = this.a;
        dz6 dz6Var = (dz6) ox6Var.w.remove(routingController);
        if (dz6Var == null) {
            Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
            return;
        }
        p25 p25Var = (p25) ox6Var.s.a;
        if (dz6Var != p25Var.e) {
            int i = p25.F;
            return;
        }
        mz6 c = p25Var.c();
        if (p25Var.e() != c) {
            p25Var.j(c, 2);
        }
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        mz6 mz6Var;
        ox6 ox6Var = this.a;
        ox6Var.w.remove(routingController);
        if (routingController2 == ox6Var.r.getSystemController()) {
            p25 p25Var = (p25) ox6Var.s.a;
            mz6 c = p25Var.c();
            if (p25Var.e() != c) {
                p25Var.j(c, 3);
                return;
            }
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController2.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "Selected routes are empty. This shouldn't happen.");
            return;
        }
        int i = 0;
        String id = te6.f(selectedRoutes.get(0)).getId();
        ox6Var.w.put(routingController2, new kx6(ox6Var, routingController2, id));
        p25 p25Var2 = (p25) ox6Var.s.a;
        ArrayList arrayList = p25Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i >= size) {
                mz6Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            mz6Var = (mz6) obj;
            if (mz6Var.c() == p25Var2.r && TextUtils.equals(id, mz6Var.b)) {
                break;
            }
        }
        if (mz6Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            p25Var2.j(mz6Var, 3);
        }
        ox6Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
