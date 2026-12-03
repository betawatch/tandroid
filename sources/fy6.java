// default package

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class fy6 extends MediaRouter2$TransferCallback {
    public final /* synthetic */ gy6 a;

    public fy6(gy6 gy6Var) {
        this.a = gy6Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        gy6 gy6Var = this.a;
        wz6 wz6Var = (wz6) gy6Var.w.remove(routingController);
        if (wz6Var == null) {
            Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
            return;
        }
        j35 j35Var = (j35) gy6Var.s.b;
        if (wz6Var != j35Var.e) {
            int i = j35.F;
            return;
        }
        f07 c = j35Var.c();
        if (j35Var.e() != c) {
            j35Var.j(c, 2);
        }
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        f07 f07Var;
        gy6 gy6Var = this.a;
        gy6Var.w.remove(routingController);
        if (routingController2 == gy6Var.r.getSystemController()) {
            j35 j35Var = (j35) gy6Var.s.b;
            f07 c = j35Var.c();
            if (j35Var.e() != c) {
                j35Var.j(c, 3);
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
        String id = nf6.f(selectedRoutes.get(0)).getId();
        gy6Var.w.put(routingController2, new cy6(gy6Var, routingController2, id));
        j35 j35Var2 = (j35) gy6Var.s.b;
        ArrayList arrayList = j35Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i >= size) {
                f07Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            f07Var = (f07) obj;
            if (f07Var.c() == j35Var2.r && TextUtils.equals(id, f07Var.b)) {
                break;
            }
        }
        if (f07Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            j35Var2.j(f07Var, 3);
        }
        gy6Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
