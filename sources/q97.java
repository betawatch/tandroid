// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class q97 extends MediaRouter.Callback {
    public final fw8 a;

    public q97(fw8 fw8Var) {
        this.a = fw8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        fw8 fw8Var = this.a;
        if (fw8Var.n(routeInfo)) {
            fw8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        fw8 fw8Var = this.a;
        fw8Var.getClass();
        if (fw8.s(routeInfo) != null || (o = fw8Var.o(routeInfo)) < 0) {
            return;
        }
        dw8 dw8Var = (dw8) fw8Var.K.get(o);
        String str = dw8Var.b;
        CharSequence name = dw8Var.a.getName(fw8Var.a);
        g87 g87Var = new g87(str, name != null ? name.toString() : "");
        fw8Var.u(dw8Var, g87Var);
        dw8Var.c = g87Var.b();
        fw8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        fw8 fw8Var = this.a;
        int o = fw8Var.o(routeInfo);
        if (o >= 0) {
            dw8 dw8Var = (dw8) fw8Var.K.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != dw8Var.c.a.getInt("presentationDisplayId", -1)) {
                h87 h87Var = dw8Var.c;
                if (h87Var == null) {
                    po6.j("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(h87Var.a);
                ArrayList c = h87Var.c();
                ArrayList b = h87Var.b();
                HashSet a = h87Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                dw8Var.c = new h87(bundle);
                fw8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        fw8 fw8Var = this.a;
        fw8Var.getClass();
        if (fw8.s(routeInfo) != null || (o = fw8Var.o(routeInfo)) < 0) {
            return;
        }
        fw8Var.K.remove(o);
        fw8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        l97 a;
        fw8 fw8Var = this.a;
        if (routeInfo == fw8Var.s.getSelectedRoute(8388611)) {
            ew8 s = fw8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = fw8Var.o(routeInfo);
            if (o >= 0) {
                dw8 dw8Var = (dw8) fw8Var.K.get(o);
                pb5 pb5Var = fw8Var.r;
                String str = dw8Var.b;
                pb5Var.a.removeMessages(e38.k4);
                k97 d = pb5Var.d(pb5Var.s);
                if (d == null || (a = d.a(str)) == null) {
                    return;
                }
                a.l();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteUngrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteUnselected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteVolumeChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        fw8 fw8Var = this.a;
        fw8Var.getClass();
        if (fw8.s(routeInfo) != null || (o = fw8Var.o(routeInfo)) < 0) {
            return;
        }
        dw8 dw8Var = (dw8) fw8Var.K.get(o);
        int volume = routeInfo.getVolume();
        if (volume != dw8Var.c.a.getInt("volume")) {
            h87 h87Var = dw8Var.c;
            if (h87Var == null) {
                po6.j("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(h87Var.a);
            ArrayList c = h87Var.c();
            ArrayList b = h87Var.b();
            HashSet a = h87Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            dw8Var.c = new h87(bundle);
            fw8Var.y();
        }
    }
}
