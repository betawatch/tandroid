// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class sx6 extends MediaRouter.Callback {
    public final mh8 a;

    public sx6(mh8 mh8Var) {
        this.a = mh8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        mh8 mh8Var = this.a;
        if (mh8Var.n(routeInfo)) {
            mh8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        mh8 mh8Var = this.a;
        mh8Var.getClass();
        if (mh8.s(routeInfo) != null || (o = mh8Var.o(routeInfo)) < 0) {
            return;
        }
        kh8 kh8Var = (kh8) mh8Var.H.get(o);
        String str = kh8Var.b;
        CharSequence name = kh8Var.a.getName(mh8Var.a);
        hw6 hw6Var = new hw6(str, name != null ? name.toString() : "");
        mh8Var.u(kh8Var, hw6Var);
        kh8Var.c = hw6Var.b();
        mh8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        mh8 mh8Var = this.a;
        int o = mh8Var.o(routeInfo);
        if (o >= 0) {
            kh8 kh8Var = (kh8) mh8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != kh8Var.c.a.getInt("presentationDisplayId", -1)) {
                iw6 iw6Var = kh8Var.c;
                if (iw6Var == null) {
                    kr5.i("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(iw6Var.a);
                ArrayList c = iw6Var.c();
                ArrayList b = iw6Var.b();
                HashSet a = iw6Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                kh8Var.c = new iw6(bundle);
                mh8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        mh8 mh8Var = this.a;
        mh8Var.getClass();
        if (mh8.s(routeInfo) != null || (o = mh8Var.o(routeInfo)) < 0) {
            return;
        }
        mh8Var.H.remove(o);
        mh8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        nx6 a;
        mh8 mh8Var = this.a;
        if (routeInfo == mh8Var.s.getSelectedRoute(8388611)) {
            lh8 s = mh8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = mh8Var.o(routeInfo);
            if (o >= 0) {
                kh8 kh8Var = (kh8) mh8Var.H.get(o);
                x05 x05Var = mh8Var.r;
                String str = kh8Var.b;
                x05Var.a.removeMessages(ep7.k4);
                mx6 d = x05Var.d(x05Var.s);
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
        mh8 mh8Var = this.a;
        mh8Var.getClass();
        if (mh8.s(routeInfo) != null || (o = mh8Var.o(routeInfo)) < 0) {
            return;
        }
        kh8 kh8Var = (kh8) mh8Var.H.get(o);
        int volume = routeInfo.getVolume();
        if (volume != kh8Var.c.a.getInt("volume")) {
            iw6 iw6Var = kh8Var.c;
            if (iw6Var == null) {
                kr5.i("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(iw6Var.a);
            ArrayList c = iw6Var.c();
            ArrayList b = iw6Var.b();
            HashSet a = iw6Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            kh8Var.c = new iw6(bundle);
            mh8Var.y();
        }
    }
}
