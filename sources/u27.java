// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class u27 extends MediaRouter.Callback {
    public final ho8 a;

    public u27(ho8 ho8Var) {
        this.a = ho8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        ho8 ho8Var = this.a;
        if (ho8Var.n(routeInfo)) {
            ho8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        ho8 ho8Var = this.a;
        ho8Var.getClass();
        if (ho8.s(routeInfo) != null || (o = ho8Var.o(routeInfo)) < 0) {
            return;
        }
        fo8 fo8Var = (fo8) ho8Var.H.get(o);
        String str = fo8Var.b;
        CharSequence name = fo8Var.a.getName(ho8Var.a);
        k17 k17Var = new k17(str, name != null ? name.toString() : "");
        ho8Var.u(fo8Var, k17Var);
        fo8Var.c = k17Var.b();
        ho8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        ho8 ho8Var = this.a;
        int o = ho8Var.o(routeInfo);
        if (o >= 0) {
            fo8 fo8Var = (fo8) ho8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != fo8Var.c.a.getInt("presentationDisplayId", -1)) {
                l17 l17Var = fo8Var.c;
                if (l17Var == null) {
                    ji6.j("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(l17Var.a);
                ArrayList c = l17Var.c();
                ArrayList b = l17Var.b();
                HashSet a = l17Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                fo8Var.c = new l17(bundle);
                ho8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        ho8 ho8Var = this.a;
        ho8Var.getClass();
        if (ho8.s(routeInfo) != null || (o = ho8Var.o(routeInfo)) < 0) {
            return;
        }
        ho8Var.H.remove(o);
        ho8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        p27 a;
        ho8 ho8Var = this.a;
        if (routeInfo == ho8Var.s.getSelectedRoute(8388611)) {
            go8 s = ho8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = ho8Var.o(routeInfo);
            if (o >= 0) {
                fo8 fo8Var = (fo8) ho8Var.H.get(o);
                y55 y55Var = ho8Var.r;
                String str = fo8Var.b;
                y55Var.a.removeMessages(uv7.k4);
                o27 d = y55Var.d(y55Var.s);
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
        ho8 ho8Var = this.a;
        ho8Var.getClass();
        if (ho8.s(routeInfo) != null || (o = ho8Var.o(routeInfo)) < 0) {
            return;
        }
        fo8 fo8Var = (fo8) ho8Var.H.get(o);
        int volume = routeInfo.getVolume();
        if (volume != fo8Var.c.a.getInt("volume")) {
            l17 l17Var = fo8Var.c;
            if (l17Var == null) {
                ji6.j("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(l17Var.a);
            ArrayList c = l17Var.c();
            ArrayList b = l17Var.b();
            HashSet a = l17Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            fo8Var.c = new l17(bundle);
            ho8Var.y();
        }
    }
}
