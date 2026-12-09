// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class g27 extends MediaRouter.Callback {
    public final ln8 a;

    public g27(ln8 ln8Var) {
        this.a = ln8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        ln8 ln8Var = this.a;
        if (ln8Var.n(routeInfo)) {
            ln8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        ln8 ln8Var = this.a;
        ln8Var.getClass();
        if (ln8.s(routeInfo) != null || (o = ln8Var.o(routeInfo)) < 0) {
            return;
        }
        jn8 jn8Var = (jn8) ln8Var.H.get(o);
        String str = jn8Var.b;
        CharSequence name = jn8Var.a.getName(ln8Var.a);
        w07 w07Var = new w07(str, name != null ? name.toString() : "");
        ln8Var.u(jn8Var, w07Var);
        jn8Var.c = w07Var.b();
        ln8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        ln8 ln8Var = this.a;
        int o = ln8Var.o(routeInfo);
        if (o >= 0) {
            jn8 jn8Var = (jn8) ln8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != jn8Var.c.a.getInt("presentationDisplayId", -1)) {
                x07 x07Var = jn8Var.c;
                if (x07Var == null) {
                    jh6.j("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(x07Var.a);
                ArrayList c = x07Var.c();
                ArrayList b = x07Var.b();
                HashSet a = x07Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                jn8Var.c = new x07(bundle);
                ln8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        ln8 ln8Var = this.a;
        ln8Var.getClass();
        if (ln8.s(routeInfo) != null || (o = ln8Var.o(routeInfo)) < 0) {
            return;
        }
        ln8Var.H.remove(o);
        ln8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        b27 a;
        ln8 ln8Var = this.a;
        if (routeInfo == ln8Var.s.getSelectedRoute(8388611)) {
            kn8 s = ln8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = ln8Var.o(routeInfo);
            if (o >= 0) {
                jn8 jn8Var = (jn8) ln8Var.H.get(o);
                e55 e55Var = ln8Var.r;
                String str = jn8Var.b;
                e55Var.a.removeMessages(dv7.k4);
                a27 d = e55Var.d(e55Var.s);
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
        ln8 ln8Var = this.a;
        ln8Var.getClass();
        if (ln8.s(routeInfo) != null || (o = ln8Var.o(routeInfo)) < 0) {
            return;
        }
        jn8 jn8Var = (jn8) ln8Var.H.get(o);
        int volume = routeInfo.getVolume();
        if (volume != jn8Var.c.a.getInt("volume")) {
            x07 x07Var = jn8Var.c;
            if (x07Var == null) {
                jh6.j("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(x07Var.a);
            ArrayList c = x07Var.c();
            ArrayList b = x07Var.b();
            HashSet a = x07Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            jn8Var.c = new x07(bundle);
            ln8Var.y();
        }
    }
}
