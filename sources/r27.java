// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class r27 extends MediaRouter.Callback {
    public final eo8 a;

    public r27(eo8 eo8Var) {
        this.a = eo8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        eo8 eo8Var = this.a;
        if (eo8Var.n(routeInfo)) {
            eo8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        eo8 eo8Var = this.a;
        eo8Var.getClass();
        if (eo8.s(routeInfo) != null || (o = eo8Var.o(routeInfo)) < 0) {
            return;
        }
        co8 co8Var = (co8) eo8Var.H.get(o);
        String str = co8Var.b;
        CharSequence name = co8Var.a.getName(eo8Var.a);
        h17 h17Var = new h17(str, name != null ? name.toString() : "");
        eo8Var.u(co8Var, h17Var);
        co8Var.c = h17Var.b();
        eo8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        eo8 eo8Var = this.a;
        int o = eo8Var.o(routeInfo);
        if (o >= 0) {
            co8 co8Var = (co8) eo8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != co8Var.c.a.getInt("presentationDisplayId", -1)) {
                i17 i17Var = co8Var.c;
                if (i17Var == null) {
                    gi6.j("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(i17Var.a);
                ArrayList c = i17Var.c();
                ArrayList b = i17Var.b();
                HashSet a = i17Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                co8Var.c = new i17(bundle);
                eo8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        eo8 eo8Var = this.a;
        eo8Var.getClass();
        if (eo8.s(routeInfo) != null || (o = eo8Var.o(routeInfo)) < 0) {
            return;
        }
        eo8Var.H.remove(o);
        eo8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        m27 a;
        eo8 eo8Var = this.a;
        if (routeInfo == eo8Var.s.getSelectedRoute(8388611)) {
            do8 s = eo8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = eo8Var.o(routeInfo);
            if (o >= 0) {
                co8 co8Var = (co8) eo8Var.H.get(o);
                v55 v55Var = eo8Var.r;
                String str = co8Var.b;
                v55Var.a.removeMessages(rv7.k4);
                l27 d = v55Var.d(v55Var.s);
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
        eo8 eo8Var = this.a;
        eo8Var.getClass();
        if (eo8.s(routeInfo) != null || (o = eo8Var.o(routeInfo)) < 0) {
            return;
        }
        co8 co8Var = (co8) eo8Var.H.get(o);
        int volume = routeInfo.getVolume();
        if (volume != co8Var.c.a.getInt("volume")) {
            i17 i17Var = co8Var.c;
            if (i17Var == null) {
                gi6.j("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(i17Var.a);
            ArrayList c = i17Var.c();
            ArrayList b = i17Var.b();
            HashSet a = i17Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            co8Var.c = new i17(bundle);
            eo8Var.y();
        }
    }
}
