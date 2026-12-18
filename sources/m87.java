// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class m87 extends MediaRouter.Callback {
    public final xu8 a;

    public m87(xu8 xu8Var) {
        this.a = xu8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        xu8 xu8Var = this.a;
        if (xu8Var.n(routeInfo)) {
            xu8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        xu8 xu8Var = this.a;
        xu8Var.getClass();
        if (xu8.s(routeInfo) != null || (o = xu8Var.o(routeInfo)) < 0) {
            return;
        }
        vu8 vu8Var = (vu8) xu8Var.K.get(o);
        String str = vu8Var.b;
        CharSequence name = vu8Var.a.getName(xu8Var.a);
        c77 c77Var = new c77(str, name != null ? name.toString() : "");
        xu8Var.u(vu8Var, c77Var);
        vu8Var.c = c77Var.b();
        xu8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        xu8 xu8Var = this.a;
        int o = xu8Var.o(routeInfo);
        if (o >= 0) {
            vu8 vu8Var = (vu8) xu8Var.K.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != vu8Var.c.a.getInt("presentationDisplayId", -1)) {
                d77 d77Var = vu8Var.c;
                if (d77Var == null) {
                    nn6.k("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(d77Var.a);
                ArrayList c = d77Var.c();
                ArrayList b = d77Var.b();
                HashSet a = d77Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                vu8Var.c = new d77(bundle);
                xu8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        xu8 xu8Var = this.a;
        xu8Var.getClass();
        if (xu8.s(routeInfo) != null || (o = xu8Var.o(routeInfo)) < 0) {
            return;
        }
        xu8Var.K.remove(o);
        xu8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        h87 a;
        xu8 xu8Var = this.a;
        if (routeInfo == xu8Var.s.getSelectedRoute(8388611)) {
            wu8 s = xu8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = xu8Var.o(routeInfo);
            if (o >= 0) {
                vu8 vu8Var = (vu8) xu8Var.K.get(o);
                la5 la5Var = xu8Var.r;
                String str = vu8Var.b;
                la5Var.a.removeMessages(v18.k4);
                g87 d = la5Var.d(la5Var.s);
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
        xu8 xu8Var = this.a;
        xu8Var.getClass();
        if (xu8.s(routeInfo) != null || (o = xu8Var.o(routeInfo)) < 0) {
            return;
        }
        vu8 vu8Var = (vu8) xu8Var.K.get(o);
        int volume = routeInfo.getVolume();
        if (volume != vu8Var.c.a.getInt("volume")) {
            d77 d77Var = vu8Var.c;
            if (d77Var == null) {
                nn6.k("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(d77Var.a);
            ArrayList c = d77Var.c();
            ArrayList b = d77Var.b();
            HashSet a = d77Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            vu8Var.c = new d77(bundle);
            xu8Var.y();
        }
    }
}
