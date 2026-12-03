// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class l07 extends MediaRouter.Callback {
    public final qk8 a;

    public l07(qk8 qk8Var) {
        this.a = qk8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        qk8 qk8Var = this.a;
        if (qk8Var.n(routeInfo)) {
            qk8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        qk8 qk8Var = this.a;
        qk8Var.getClass();
        if (qk8.s(routeInfo) != null || (o = qk8Var.o(routeInfo)) < 0) {
            return;
        }
        ok8 ok8Var = (ok8) qk8Var.H.get(o);
        String str = ok8Var.b;
        CharSequence name = ok8Var.a.getName(qk8Var.a);
        az6 az6Var = new az6(str, name != null ? name.toString() : "");
        qk8Var.u(ok8Var, az6Var);
        ok8Var.c = az6Var.b();
        qk8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        qk8 qk8Var = this.a;
        int o = qk8Var.o(routeInfo);
        if (o >= 0) {
            ok8 ok8Var = (ok8) qk8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != ok8Var.c.a.getInt("presentationDisplayId", -1)) {
                bz6 bz6Var = ok8Var.c;
                if (bz6Var == null) {
                    of6.i("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(bz6Var.a);
                ArrayList c = bz6Var.c();
                ArrayList b = bz6Var.b();
                HashSet a = bz6Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                ok8Var.c = new bz6(bundle);
                qk8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        qk8 qk8Var = this.a;
        qk8Var.getClass();
        if (qk8.s(routeInfo) != null || (o = qk8Var.o(routeInfo)) < 0) {
            return;
        }
        qk8Var.H.remove(o);
        qk8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        g07 a;
        qk8 qk8Var = this.a;
        if (routeInfo == qk8Var.s.getSelectedRoute(8388611)) {
            pk8 s = qk8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = qk8Var.o(routeInfo);
            if (o >= 0) {
                ok8 ok8Var = (ok8) qk8Var.H.get(o);
                k35 k35Var = qk8Var.r;
                String str = ok8Var.b;
                k35Var.a.removeMessages(es7.k4);
                f07 d = k35Var.d(k35Var.s);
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
        qk8 qk8Var = this.a;
        qk8Var.getClass();
        if (qk8.s(routeInfo) != null || (o = qk8Var.o(routeInfo)) < 0) {
            return;
        }
        ok8 ok8Var = (ok8) qk8Var.H.get(o);
        int volume = routeInfo.getVolume();
        if (volume != ok8Var.c.a.getInt("volume")) {
            bz6 bz6Var = ok8Var.c;
            if (bz6Var == null) {
                of6.i("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(bz6Var.a);
            ArrayList c = bz6Var.c();
            ArrayList b = bz6Var.b();
            HashSet a = bz6Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            ok8Var.c = new bz6(bundle);
            qk8Var.y();
        }
    }
}
