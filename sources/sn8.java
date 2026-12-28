// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class sn8 extends f27 {
    public final MediaRouter.RouteInfo a;

    public sn8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // f27
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // f27
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
