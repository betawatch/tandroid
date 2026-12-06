// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class c17 extends MediaRouter.Callback {
    public final em8 a;

    public c17(em8 em8Var) {
        this.a = em8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        em8 em8Var = this.a;
        if (em8Var.n(routeInfo)) {
            em8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        em8 em8Var = this.a;
        em8Var.getClass();
        if (em8.s(routeInfo) != null || (o = em8Var.o(routeInfo)) < 0) {
            return;
        }
        cm8 cm8Var = (cm8) em8Var.H.get(o);
        String str = cm8Var.b;
        CharSequence name = cm8Var.a.getName(em8Var.a);
        rz6 rz6Var = new rz6(str, name != null ? name.toString() : "");
        em8Var.u(cm8Var, rz6Var);
        cm8Var.c = rz6Var.b();
        em8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        em8 em8Var = this.a;
        int o = em8Var.o(routeInfo);
        if (o >= 0) {
            cm8 cm8Var = (cm8) em8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != cm8Var.c.a.getInt("presentationDisplayId", -1)) {
                sz6 sz6Var = cm8Var.c;
                if (sz6Var == null) {
                    eg6.i("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(sz6Var.a);
                ArrayList c = sz6Var.c();
                ArrayList b = sz6Var.b();
                HashSet a = sz6Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                cm8Var.c = new sz6(bundle);
                em8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        em8 em8Var = this.a;
        em8Var.getClass();
        if (em8.s(routeInfo) != null || (o = em8Var.o(routeInfo)) < 0) {
            return;
        }
        em8Var.H.remove(o);
        em8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        x07 a;
        em8 em8Var = this.a;
        if (routeInfo == em8Var.s.getSelectedRoute(8388611)) {
            dm8 s = em8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = em8Var.o(routeInfo);
            if (o >= 0) {
                cm8 cm8Var = (cm8) em8Var.H.get(o);
                z35 z35Var = em8Var.r;
                String str = cm8Var.b;
                z35Var.a.removeMessages(yt7.k4);
                w07 d = z35Var.d(z35Var.s);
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
        em8 em8Var = this.a;
        em8Var.getClass();
        if (em8.s(routeInfo) != null || (o = em8Var.o(routeInfo)) < 0) {
            return;
        }
        cm8 cm8Var = (cm8) em8Var.H.get(o);
        int volume = routeInfo.getVolume();
        if (volume != cm8Var.c.a.getInt("volume")) {
            sz6 sz6Var = cm8Var.c;
            if (sz6Var == null) {
                eg6.i("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(sz6Var.a);
            ArrayList c = sz6Var.c();
            ArrayList b = sz6Var.b();
            HashSet a = sz6Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            cm8Var.c = new sz6(bundle);
            em8Var.y();
        }
    }
}
