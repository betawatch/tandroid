// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class k07 extends MediaRouter.Callback {
    public final pk8 a;

    public k07(pk8 pk8Var) {
        this.a = pk8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        pk8 pk8Var = this.a;
        if (pk8Var.n(routeInfo)) {
            pk8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        pk8 pk8Var = this.a;
        pk8Var.getClass();
        if (pk8.s(routeInfo) != null || (o = pk8Var.o(routeInfo)) < 0) {
            return;
        }
        nk8 nk8Var = (nk8) pk8Var.H.get(o);
        String str = nk8Var.b;
        CharSequence name = nk8Var.a.getName(pk8Var.a);
        zy6 zy6Var = new zy6(str, name != null ? name.toString() : "");
        pk8Var.u(nk8Var, zy6Var);
        nk8Var.c = zy6Var.b();
        pk8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        pk8 pk8Var = this.a;
        int o = pk8Var.o(routeInfo);
        if (o >= 0) {
            nk8 nk8Var = (nk8) pk8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != nk8Var.c.a.getInt("presentationDisplayId", -1)) {
                az6 az6Var = nk8Var.c;
                if (az6Var == null) {
                    nf6.i("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(az6Var.a);
                ArrayList c = az6Var.c();
                ArrayList b = az6Var.b();
                HashSet a = az6Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                nk8Var.c = new az6(bundle);
                pk8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        pk8 pk8Var = this.a;
        pk8Var.getClass();
        if (pk8.s(routeInfo) != null || (o = pk8Var.o(routeInfo)) < 0) {
            return;
        }
        pk8Var.H.remove(o);
        pk8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        f07 a;
        pk8 pk8Var = this.a;
        if (routeInfo == pk8Var.s.getSelectedRoute(8388611)) {
            ok8 s = pk8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = pk8Var.o(routeInfo);
            if (o >= 0) {
                nk8 nk8Var = (nk8) pk8Var.H.get(o);
                j35 j35Var = pk8Var.r;
                String str = nk8Var.b;
                j35Var.a.removeMessages(ds7.k4);
                e07 d = j35Var.d(j35Var.s);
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
        pk8 pk8Var = this.a;
        pk8Var.getClass();
        if (pk8.s(routeInfo) != null || (o = pk8Var.o(routeInfo)) < 0) {
            return;
        }
        nk8 nk8Var = (nk8) pk8Var.H.get(o);
        int volume = routeInfo.getVolume();
        if (volume != nk8Var.c.a.getInt("volume")) {
            az6 az6Var = nk8Var.c;
            if (az6Var == null) {
                nf6.i("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(az6Var.a);
            ArrayList c = az6Var.c();
            ArrayList b = az6Var.b();
            HashSet a = az6Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            nk8Var.c = new az6(bundle);
            pk8Var.y();
        }
    }
}
