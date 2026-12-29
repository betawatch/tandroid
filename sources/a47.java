// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class a47 extends MediaRouter.Callback {
    public final np8 a;

    public a47(np8 np8Var) {
        this.a = np8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        np8 np8Var = this.a;
        if (np8Var.n(routeInfo)) {
            np8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        np8 np8Var = this.a;
        np8Var.getClass();
        if (np8.s(routeInfo) != null || (o = np8Var.o(routeInfo)) < 0) {
            return;
        }
        lp8 lp8Var = (lp8) np8Var.K.get(o);
        String str = lp8Var.b;
        CharSequence name = lp8Var.a.getName(np8Var.a);
        p27 p27Var = new p27(str, name != null ? name.toString() : "");
        np8Var.u(lp8Var, p27Var);
        lp8Var.c = p27Var.b();
        np8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        np8 np8Var = this.a;
        int o = np8Var.o(routeInfo);
        if (o >= 0) {
            lp8 lp8Var = (lp8) np8Var.K.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != lp8Var.c.a.getInt("presentationDisplayId", -1)) {
                q27 q27Var = lp8Var.c;
                if (q27Var == null) {
                    ej6.j("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(q27Var.a);
                ArrayList c = q27Var.c();
                ArrayList b = q27Var.b();
                HashSet a = q27Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                lp8Var.c = new q27(bundle);
                np8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        np8 np8Var = this.a;
        np8Var.getClass();
        if (np8.s(routeInfo) != null || (o = np8Var.o(routeInfo)) < 0) {
            return;
        }
        np8Var.K.remove(o);
        np8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        v37 a;
        np8 np8Var = this.a;
        if (routeInfo == np8Var.s.getSelectedRoute(8388611)) {
            mp8 s = np8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = np8Var.o(routeInfo);
            if (o >= 0) {
                lp8 lp8Var = (lp8) np8Var.K.get(o);
                n75 n75Var = np8Var.r;
                String str = lp8Var.b;
                n75Var.a.removeMessages(ex7.k4);
                u37 d = n75Var.d(n75Var.s);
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
        np8 np8Var = this.a;
        np8Var.getClass();
        if (np8.s(routeInfo) != null || (o = np8Var.o(routeInfo)) < 0) {
            return;
        }
        lp8 lp8Var = (lp8) np8Var.K.get(o);
        int volume = routeInfo.getVolume();
        if (volume != lp8Var.c.a.getInt("volume")) {
            q27 q27Var = lp8Var.c;
            if (q27Var == null) {
                ej6.j("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(q27Var.a);
            ArrayList c = q27Var.c();
            ArrayList b = q27Var.b();
            HashSet a = q27Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            lp8Var.c = new q27(bundle);
            np8Var.y();
        }
    }
}
