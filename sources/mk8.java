// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class mk8 extends wz6 {
    public final MediaRouter.RouteInfo a;

    public mk8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // wz6
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // wz6
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
