// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class o27 extends MediaRouter.Callback {
    public final bo8 a;

    public o27(bo8 bo8Var) {
        this.a = bo8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        bo8 bo8Var = this.a;
        if (bo8Var.n(routeInfo)) {
            bo8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        bo8 bo8Var = this.a;
        bo8Var.getClass();
        if (bo8.s(routeInfo) != null || (o = bo8Var.o(routeInfo)) < 0) {
            return;
        }
        zn8 zn8Var = (zn8) bo8Var.H.get(o);
        String str = zn8Var.b;
        CharSequence name = zn8Var.a.getName(bo8Var.a);
        e17 e17Var = new e17(str, name != null ? name.toString() : "");
        bo8Var.u(zn8Var, e17Var);
        zn8Var.c = e17Var.b();
        bo8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        bo8 bo8Var = this.a;
        int o = bo8Var.o(routeInfo);
        if (o >= 0) {
            zn8 zn8Var = (zn8) bo8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != zn8Var.c.a.getInt("presentationDisplayId", -1)) {
                f17 f17Var = zn8Var.c;
                if (f17Var == null) {
                    ei6.j("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(f17Var.a);
                ArrayList c = f17Var.c();
                ArrayList b = f17Var.b();
                HashSet a = f17Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                zn8Var.c = new f17(bundle);
                bo8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        bo8 bo8Var = this.a;
        bo8Var.getClass();
        if (bo8.s(routeInfo) != null || (o = bo8Var.o(routeInfo)) < 0) {
            return;
        }
        bo8Var.H.remove(o);
        bo8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        j27 a;
        bo8 bo8Var = this.a;
        if (routeInfo == bo8Var.s.getSelectedRoute(8388611)) {
            ao8 s = bo8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = bo8Var.o(routeInfo);
            if (o >= 0) {
                zn8 zn8Var = (zn8) bo8Var.H.get(o);
                t55 t55Var = bo8Var.r;
                String str = zn8Var.b;
                t55Var.a.removeMessages(ov7.k4);
                i27 d = t55Var.d(t55Var.s);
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
        bo8 bo8Var = this.a;
        bo8Var.getClass();
        if (bo8.s(routeInfo) != null || (o = bo8Var.o(routeInfo)) < 0) {
            return;
        }
        zn8 zn8Var = (zn8) bo8Var.H.get(o);
        int volume = routeInfo.getVolume();
        if (volume != zn8Var.c.a.getInt("volume")) {
            f17 f17Var = zn8Var.c;
            if (f17Var == null) {
                ei6.j("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(f17Var.a);
            ArrayList c = f17Var.c();
            ArrayList b = f17Var.b();
            HashSet a = f17Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            zn8Var.c = new f17(bundle);
            bo8Var.y();
        }
    }
}
