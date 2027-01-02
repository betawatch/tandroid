// default package

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sv6 extends MediaRouter2$TransferCallback {
    public final /* synthetic */ tv6 a;

    public sv6(tv6 tv6Var) {
        this.a = tv6Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        tv6 tv6Var = this.a;
        hx6 hx6Var = (hx6) tv6Var.w.remove(routingController);
        if (hx6Var == null) {
            Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
            return;
        }
        x25 x25Var = (x25) tv6Var.s.b;
        if (hx6Var != x25Var.e) {
            int i = x25.F;
            return;
        }
        qx6 c = x25Var.c();
        if (x25Var.e() != c) {
            x25Var.j(c, 2);
        }
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        qx6 qx6Var;
        tv6 tv6Var = this.a;
        tv6Var.w.remove(routingController);
        if (routingController2 == tv6Var.r.getSystemController()) {
            x25 x25Var = (x25) tv6Var.s.b;
            qx6 c = x25Var.c();
            if (x25Var.e() != c) {
                x25Var.j(c, 3);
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
        String id = ld6.f(selectedRoutes.get(0)).getId();
        tv6Var.w.put(routingController2, new pv6(tv6Var, routingController2, id));
        x25 x25Var2 = (x25) tv6Var.s.b;
        ArrayList arrayList = x25Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i >= size) {
                qx6Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            qx6Var = (qx6) obj;
            if (qx6Var.c() == x25Var2.r && TextUtils.equals(id, qx6Var.b)) {
                break;
            }
        }
        if (qx6Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            x25Var2.j(qx6Var, 3);
        }
        tv6Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
