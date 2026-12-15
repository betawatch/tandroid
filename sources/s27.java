// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class s27 extends MediaRouter.Callback {
    public final fo8 a;

    public s27(fo8 fo8Var) {
        this.a = fo8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        fo8 fo8Var = this.a;
        if (fo8Var.n(routeInfo)) {
            fo8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        fo8 fo8Var = this.a;
        fo8Var.getClass();
        if (fo8.s(routeInfo) != null || (o = fo8Var.o(routeInfo)) < 0) {
            return;
        }
        do8 do8Var = (do8) fo8Var.H.get(o);
        String str = do8Var.b;
        CharSequence name = do8Var.a.getName(fo8Var.a);
        i17 i17Var = new i17(str, name != null ? name.toString() : "");
        fo8Var.u(do8Var, i17Var);
        do8Var.c = i17Var.b();
        fo8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        fo8 fo8Var = this.a;
        int o = fo8Var.o(routeInfo);
        if (o >= 0) {
            do8 do8Var = (do8) fo8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != do8Var.c.a.getInt("presentationDisplayId", -1)) {
                j17 j17Var = do8Var.c;
                if (j17Var == null) {
                    hi6.j("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(j17Var.a);
                ArrayList c = j17Var.c();
                ArrayList b = j17Var.b();
                HashSet a = j17Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                do8Var.c = new j17(bundle);
                fo8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        fo8 fo8Var = this.a;
        fo8Var.getClass();
        if (fo8.s(routeInfo) != null || (o = fo8Var.o(routeInfo)) < 0) {
            return;
        }
        fo8Var.H.remove(o);
        fo8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        n27 a;
        fo8 fo8Var = this.a;
        if (routeInfo == fo8Var.s.getSelectedRoute(8388611)) {
            eo8 s = fo8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = fo8Var.o(routeInfo);
            if (o >= 0) {
                do8 do8Var = (do8) fo8Var.H.get(o);
                w55 w55Var = fo8Var.r;
                String str = do8Var.b;
                w55Var.a.removeMessages(sv7.k4);
                m27 d = w55Var.d(w55Var.s);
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
        fo8 fo8Var = this.a;
        fo8Var.getClass();
        if (fo8.s(routeInfo) != null || (o = fo8Var.o(routeInfo)) < 0) {
            return;
        }
        do8 do8Var = (do8) fo8Var.H.get(o);
        int volume = routeInfo.getVolume();
        if (volume != do8Var.c.a.getInt("volume")) {
            j17 j17Var = do8Var.c;
            if (j17Var == null) {
                hi6.j("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(j17Var.a);
            ArrayList c = j17Var.c();
            ArrayList b = j17Var.b();
            HashSet a = j17Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            do8Var.c = new j17(bundle);
            fo8Var.y();
        }
    }
}
