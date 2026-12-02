// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class rz6 extends MediaRouter.Callback {
    public final ak8 a;

    public rz6(ak8 ak8Var) {
        this.a = ak8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        ak8 ak8Var = this.a;
        if (ak8Var.n(routeInfo)) {
            ak8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        ak8 ak8Var = this.a;
        ak8Var.getClass();
        if (ak8.s(routeInfo) != null || (o = ak8Var.o(routeInfo)) < 0) {
            return;
        }
        yj8 yj8Var = (yj8) ak8Var.H.get(o);
        String str = yj8Var.b;
        CharSequence name = yj8Var.a.getName(ak8Var.a);
        gy6 gy6Var = new gy6(str, name != null ? name.toString() : "");
        ak8Var.u(yj8Var, gy6Var);
        yj8Var.c = gy6Var.b();
        ak8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        ak8 ak8Var = this.a;
        int o = ak8Var.o(routeInfo);
        if (o >= 0) {
            yj8 yj8Var = (yj8) ak8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != yj8Var.c.a.getInt("presentationDisplayId", -1)) {
                hy6 hy6Var = yj8Var.c;
                if (hy6Var == null) {
                    te6.i("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(hy6Var.a);
                ArrayList c = hy6Var.c();
                ArrayList b = hy6Var.b();
                HashSet a = hy6Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                yj8Var.c = new hy6(bundle);
                ak8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        ak8 ak8Var = this.a;
        ak8Var.getClass();
        if (ak8.s(routeInfo) != null || (o = ak8Var.o(routeInfo)) < 0) {
            return;
        }
        ak8Var.H.remove(o);
        ak8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        mz6 a;
        ak8 ak8Var = this.a;
        if (routeInfo == ak8Var.s.getSelectedRoute(8388611)) {
            zj8 s = ak8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = ak8Var.o(routeInfo);
            if (o >= 0) {
                yj8 yj8Var = (yj8) ak8Var.H.get(o);
                p25 p25Var = ak8Var.r;
                String str = yj8Var.b;
                p25Var.a.removeMessages(or7.k4);
                lz6 d = p25Var.d(p25Var.s);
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
        ak8 ak8Var = this.a;
        ak8Var.getClass();
        if (ak8.s(routeInfo) != null || (o = ak8Var.o(routeInfo)) < 0) {
            return;
        }
        yj8 yj8Var = (yj8) ak8Var.H.get(o);
        int volume = routeInfo.getVolume();
        if (volume != yj8Var.c.a.getInt("volume")) {
            hy6 hy6Var = yj8Var.c;
            if (hy6Var == null) {
                te6.i("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(hy6Var.a);
            ArrayList c = hy6Var.c();
            ArrayList b = hy6Var.b();
            HashSet a = hy6Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            yj8Var.c = new hy6(bundle);
            ak8Var.y();
        }
    }
}
