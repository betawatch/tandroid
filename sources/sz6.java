// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class sz6 extends MediaRouter.Callback {
    public final yj8 a;

    public sz6(yj8 yj8Var) {
        this.a = yj8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        yj8 yj8Var = this.a;
        if (yj8Var.n(routeInfo)) {
            yj8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        yj8 yj8Var = this.a;
        yj8Var.getClass();
        if (yj8.s(routeInfo) != null || (o = yj8Var.o(routeInfo)) < 0) {
            return;
        }
        wj8 wj8Var = (wj8) yj8Var.H.get(o);
        String str = wj8Var.b;
        CharSequence name = wj8Var.a.getName(yj8Var.a);
        hy6 hy6Var = new hy6(str, name != null ? name.toString() : "");
        yj8Var.u(wj8Var, hy6Var);
        wj8Var.c = hy6Var.b();
        yj8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        yj8 yj8Var = this.a;
        int o = yj8Var.o(routeInfo);
        if (o >= 0) {
            wj8 wj8Var = (wj8) yj8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != wj8Var.c.a.getInt("presentationDisplayId", -1)) {
                iy6 iy6Var = wj8Var.c;
                if (iy6Var == null) {
                    ue6.j("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(iy6Var.a);
                ArrayList c = iy6Var.c();
                ArrayList b = iy6Var.b();
                HashSet a = iy6Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                wj8Var.c = new iy6(bundle);
                yj8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        yj8 yj8Var = this.a;
        yj8Var.getClass();
        if (yj8.s(routeInfo) != null || (o = yj8Var.o(routeInfo)) < 0) {
            return;
        }
        yj8Var.H.remove(o);
        yj8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        nz6 a;
        yj8 yj8Var = this.a;
        if (routeInfo == yj8Var.s.getSelectedRoute(8388611)) {
            xj8 s = yj8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = yj8Var.o(routeInfo);
            if (o >= 0) {
                wj8 wj8Var = (wj8) yj8Var.H.get(o);
                q25 q25Var = yj8Var.r;
                String str = wj8Var.b;
                q25Var.a.removeMessages(nr7.k4);
                mz6 d = q25Var.d(q25Var.s);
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
        yj8 yj8Var = this.a;
        yj8Var.getClass();
        if (yj8.s(routeInfo) != null || (o = yj8Var.o(routeInfo)) < 0) {
            return;
        }
        wj8 wj8Var = (wj8) yj8Var.H.get(o);
        int volume = routeInfo.getVolume();
        if (volume != wj8Var.c.a.getInt("volume")) {
            iy6 iy6Var = wj8Var.c;
            if (iy6Var == null) {
                ue6.j("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(iy6Var.a);
            ArrayList c = iy6Var.c();
            ArrayList b = iy6Var.b();
            HashSet a = iy6Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            wj8Var.c = new iy6(bundle);
            yj8Var.y();
        }
    }
}
