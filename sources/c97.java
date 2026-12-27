// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class c97 extends MediaRouter.Callback {
    public final fv8 a;

    public c97(fv8 fv8Var) {
        this.a = fv8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        fv8 fv8Var = this.a;
        if (fv8Var.n(routeInfo)) {
            fv8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        fv8 fv8Var = this.a;
        fv8Var.getClass();
        if (fv8.s(routeInfo) != null || (o = fv8Var.o(routeInfo)) < 0) {
            return;
        }
        dv8 dv8Var = (dv8) fv8Var.K.get(o);
        String str = dv8Var.b;
        CharSequence name = dv8Var.a.getName(fv8Var.a);
        s77 s77Var = new s77(str, name != null ? name.toString() : "");
        fv8Var.u(dv8Var, s77Var);
        dv8Var.c = s77Var.b();
        fv8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        fv8 fv8Var = this.a;
        int o = fv8Var.o(routeInfo);
        if (o >= 0) {
            dv8 dv8Var = (dv8) fv8Var.K.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != dv8Var.c.a.getInt("presentationDisplayId", -1)) {
                t77 t77Var = dv8Var.c;
                if (t77Var == null) {
                    no6.j("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(t77Var.a);
                ArrayList c = t77Var.c();
                ArrayList b = t77Var.b();
                HashSet a = t77Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                dv8Var.c = new t77(bundle);
                fv8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        fv8 fv8Var = this.a;
        fv8Var.getClass();
        if (fv8.s(routeInfo) != null || (o = fv8Var.o(routeInfo)) < 0) {
            return;
        }
        fv8Var.K.remove(o);
        fv8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        x87 a;
        fv8 fv8Var = this.a;
        if (routeInfo == fv8Var.s.getSelectedRoute(8388611)) {
            ev8 s = fv8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = fv8Var.o(routeInfo);
            if (o >= 0) {
                dv8 dv8Var = (dv8) fv8Var.K.get(o);
                ob5 ob5Var = fv8Var.r;
                String str = dv8Var.b;
                ob5Var.a.removeMessages(q28.k4);
                w87 d = ob5Var.d(ob5Var.s);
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
        fv8 fv8Var = this.a;
        fv8Var.getClass();
        if (fv8.s(routeInfo) != null || (o = fv8Var.o(routeInfo)) < 0) {
            return;
        }
        dv8 dv8Var = (dv8) fv8Var.K.get(o);
        int volume = routeInfo.getVolume();
        if (volume != dv8Var.c.a.getInt("volume")) {
            t77 t77Var = dv8Var.c;
            if (t77Var == null) {
                no6.j("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(t77Var.a);
            ArrayList c = t77Var.c();
            ArrayList b = t77Var.b();
            HashSet a = t77Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            dv8Var.c = new t77(bundle);
            fv8Var.y();
        }
    }
}
