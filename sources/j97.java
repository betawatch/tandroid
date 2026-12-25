// default package

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class j97 extends MediaRouter.Callback {
    public final kv8 a;

    public j97(kv8 kv8Var) {
        this.a = kv8Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        kv8 kv8Var = this.a;
        if (kv8Var.n(routeInfo)) {
            kv8Var.y();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        kv8 kv8Var = this.a;
        kv8Var.getClass();
        if (kv8.s(routeInfo) != null || (o = kv8Var.o(routeInfo)) < 0) {
            return;
        }
        iv8 iv8Var = (iv8) kv8Var.K.get(o);
        String str = iv8Var.b;
        CharSequence name = iv8Var.a.getName(kv8Var.a);
        y77 y77Var = new y77(str, name != null ? name.toString() : "");
        kv8Var.u(iv8Var, y77Var);
        iv8Var.c = y77Var.b();
        kv8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        kv8 kv8Var = this.a;
        int o = kv8Var.o(routeInfo);
        if (o >= 0) {
            iv8 iv8Var = (iv8) kv8Var.K.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != iv8Var.c.a.getInt("presentationDisplayId", -1)) {
                z77 z77Var = iv8Var.c;
                if (z77Var == null) {
                    to6.k("descriptor must not be null");
                    return;
                }
                Bundle bundle = new Bundle(z77Var.a);
                ArrayList c = z77Var.c();
                ArrayList b = z77Var.b();
                HashSet a = z77Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                iv8Var.c = new z77(bundle);
                kv8Var.y();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        kv8 kv8Var = this.a;
        kv8Var.getClass();
        if (kv8.s(routeInfo) != null || (o = kv8Var.o(routeInfo)) < 0) {
            return;
        }
        kv8Var.K.remove(o);
        kv8Var.y();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        e97 a;
        kv8 kv8Var = this.a;
        if (routeInfo == kv8Var.s.getSelectedRoute(8388611)) {
            jv8 s = kv8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = kv8Var.o(routeInfo);
            if (o >= 0) {
                iv8 iv8Var = (iv8) kv8Var.K.get(o);
                sb5 sb5Var = kv8Var.r;
                String str = iv8Var.b;
                sb5Var.a.removeMessages(v28.k4);
                d97 d = sb5Var.d(sb5Var.s);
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
        kv8 kv8Var = this.a;
        kv8Var.getClass();
        if (kv8.s(routeInfo) != null || (o = kv8Var.o(routeInfo)) < 0) {
            return;
        }
        iv8 iv8Var = (iv8) kv8Var.K.get(o);
        int volume = routeInfo.getVolume();
        if (volume != iv8Var.c.a.getInt("volume")) {
            z77 z77Var = iv8Var.c;
            if (z77Var == null) {
                to6.k("descriptor must not be null");
                return;
            }
            Bundle bundle = new Bundle(z77Var.a);
            ArrayList c = z77Var.c();
            ArrayList b = z77Var.b();
            HashSet a = z77Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
            iv8Var.c = new z77(bundle);
            kv8Var.y();
        }
    }
}
