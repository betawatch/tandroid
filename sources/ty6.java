// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ty6 extends MediaRouter.Callback {
    public final ui8 a;

    public ty6(ui8 ui8Var) {
        this.a = ui8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        ui8 ui8Var = this.a;
        if (ui8Var.n(routeInfo)) {
            ui8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        ui8 ui8Var = this.a;
        ui8Var.getClass();
        if (ui8.s(routeInfo) != null || (o = ui8Var.o(routeInfo)) < 0) {
            return;
        }
        si8 si8Var = (si8) ui8Var.H.get(o);
        String str = si8Var.b;
        CharSequence name = si8Var.a.getName(ui8Var.a);
        jx6 jx6Var = new jx6(str, name != null ? name.toString() : "");
        ui8Var.u(si8Var, jx6Var);
        si8Var.c = jx6Var.b();
        ui8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        ui8 ui8Var = this.a;
        int o = ui8Var.o(routeInfo);
        if (o >= 0) {
            si8 si8Var = (si8) ui8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != si8Var.c.a.getInt("presentationDisplayId", -1)) {
                kx6 kx6Var = si8Var.c;
                if (kx6Var == null) {
                    wd6.i("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(kx6Var.a);
                ArrayList c = kx6Var.c();
                ArrayList b = kx6Var.b();
                HashSet a = kx6Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                si8Var.c = new kx6(bundle);
                ui8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        ui8 ui8Var = this.a;
        ui8Var.getClass();
        if (ui8.s(routeInfo) != null || (o = ui8Var.o(routeInfo)) < 0) {
            return;
        }
        ui8Var.H.remove(o);
        ui8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        oy6 a;
        ui8 ui8Var = this.a;
        if (routeInfo == ui8Var.s.getSelectedRoute(8388611)) {
            ti8 s = ui8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = ui8Var.o(routeInfo);
            if (o >= 0) {
                si8 si8Var = (si8) ui8Var.H.get(o);
                s15 s15Var = ui8Var.r;
                String str = si8Var.b;
                s15Var.a.removeMessages(lq7.k4);
                ny6 d = s15Var.d(s15Var.s);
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
        ui8 ui8Var = this.a;
        ui8Var.getClass();
        if (ui8.s(routeInfo) != null || (o = ui8Var.o(routeInfo)) < 0) {
            return;
        }
        si8 si8Var = (si8) ui8Var.H.get(o);
        int volume = routeInfo.getVolume();
        if (volume != si8Var.c.a.getInt("volume")) {
            kx6 kx6Var = si8Var.c;
            if (kx6Var == null) {
                wd6.i("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(kx6Var.a);
            ArrayList c = kx6Var.c();
            ArrayList b = kx6Var.b();
            HashSet a = kx6Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            si8Var.c = new kx6(bundle);
            ui8Var.y();
        }
    }
}
