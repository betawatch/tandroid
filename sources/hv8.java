// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hv8 extends v87 {
    public final MediaRouter.RouteInfo a;

    public hv8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // v87
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // v87
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
