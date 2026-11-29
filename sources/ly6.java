// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ly6 extends MediaRouter.Callback {
    public final vh8 a;

    public ly6(vh8 vh8Var) {
        this.a = vh8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        vh8 vh8Var = this.a;
        if (vh8Var.n(routeInfo)) {
            vh8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        vh8 vh8Var = this.a;
        vh8Var.getClass();
        if (vh8.s(routeInfo) != null || (o = vh8Var.o(routeInfo)) < 0) {
            return;
        }
        th8 th8Var = (th8) vh8Var.H.get(o);
        String str = th8Var.b;
        CharSequence name = th8Var.a.getName(vh8Var.a);
        bx6 bx6Var = new bx6(str, name != null ? name.toString() : "");
        vh8Var.u(th8Var, bx6Var);
        th8Var.c = bx6Var.b();
        vh8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        vh8 vh8Var = this.a;
        int o = vh8Var.o(routeInfo);
        if (o >= 0) {
            th8 th8Var = (th8) vh8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != th8Var.c.a.getInt("presentationDisplayId", -1)) {
                cx6 cx6Var = th8Var.c;
                if (cx6Var == null) {
                    no5.i("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(cx6Var.a);
                ArrayList c = cx6Var.c();
                ArrayList b = cx6Var.b();
                HashSet a = cx6Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                th8Var.c = new cx6(bundle);
                vh8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        vh8 vh8Var = this.a;
        vh8Var.getClass();
        if (vh8.s(routeInfo) != null || (o = vh8Var.o(routeInfo)) < 0) {
            return;
        }
        vh8Var.H.remove(o);
        vh8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        gy6 a;
        vh8 vh8Var = this.a;
        if (routeInfo == vh8Var.s.getSelectedRoute(8388611)) {
            uh8 s = vh8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = vh8Var.o(routeInfo);
            if (o >= 0) {
                th8 th8Var = (th8) vh8Var.H.get(o);
                t15 t15Var = vh8Var.r;
                String str = th8Var.b;
                t15Var.a.removeMessages(op7.k4);
                fy6 d = t15Var.d(t15Var.s);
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
        vh8 vh8Var = this.a;
        vh8Var.getClass();
        if (vh8.s(routeInfo) != null || (o = vh8Var.o(routeInfo)) < 0) {
            return;
        }
        th8 th8Var = (th8) vh8Var.H.get(o);
        int volume = routeInfo.getVolume();
        if (volume != th8Var.c.a.getInt("volume")) {
            cx6 cx6Var = th8Var.c;
            if (cx6Var == null) {
                no5.i("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(cx6Var.a);
            ArrayList c = cx6Var.c();
            ArrayList b = cx6Var.b();
            HashSet a = cx6Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            th8Var.c = new cx6(bundle);
            vh8Var.y();
        }
    }
}
