// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class u17 extends MediaRouter.Callback {
    public final bn8 a;

    public u17(bn8 bn8Var) {
        this.a = bn8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        bn8 bn8Var = this.a;
        if (bn8Var.n(routeInfo)) {
            bn8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        bn8 bn8Var = this.a;
        bn8Var.getClass();
        if (bn8.s(routeInfo) != null || (o = bn8Var.o(routeInfo)) < 0) {
            return;
        }
        zm8 zm8Var = (zm8) bn8Var.H.get(o);
        String str = zm8Var.b;
        CharSequence name = zm8Var.a.getName(bn8Var.a);
        k07 k07Var = new k07(str, name != null ? name.toString() : "");
        bn8Var.u(zm8Var, k07Var);
        zm8Var.c = k07Var.b();
        bn8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        bn8 bn8Var = this.a;
        int o = bn8Var.o(routeInfo);
        if (o >= 0) {
            zm8 zm8Var = (zm8) bn8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != zm8Var.c.a.getInt("presentationDisplayId", -1)) {
                l07 l07Var = zm8Var.c;
                if (l07Var == null) {
                    ih6.i("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(l07Var.a);
                ArrayList c = l07Var.c();
                ArrayList b = l07Var.b();
                HashSet a = l07Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                zm8Var.c = new l07(bundle);
                bn8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        bn8 bn8Var = this.a;
        bn8Var.getClass();
        if (bn8.s(routeInfo) != null || (o = bn8Var.o(routeInfo)) < 0) {
            return;
        }
        bn8Var.H.remove(o);
        bn8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        p17 a;
        bn8 bn8Var = this.a;
        if (routeInfo == bn8Var.s.getSelectedRoute(8388611)) {
            an8 s = bn8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = bn8Var.o(routeInfo);
            if (o >= 0) {
                zm8 zm8Var = (zm8) bn8Var.H.get(o);
                e55 e55Var = bn8Var.r;
                String str = zm8Var.b;
                e55Var.a.removeMessages(ru7.k4);
                o17 d = e55Var.d(e55Var.s);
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
        bn8 bn8Var = this.a;
        bn8Var.getClass();
        if (bn8.s(routeInfo) != null || (o = bn8Var.o(routeInfo)) < 0) {
            return;
        }
        zm8 zm8Var = (zm8) bn8Var.H.get(o);
        int volume = routeInfo.getVolume();
        if (volume != zm8Var.c.a.getInt("volume")) {
            l07 l07Var = zm8Var.c;
            if (l07Var == null) {
                ih6.i("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(l07Var.a);
            ArrayList c = l07Var.c();
            ArrayList b = l07Var.b();
            HashSet a = l07Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            zm8Var.c = new l07(bundle);
            bn8Var.y();
        }
    }
}
