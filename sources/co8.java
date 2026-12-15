// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class co8 extends f27 {
    public final MediaRouter.RouteInfo a;

    public co8(MediaRouter.RouteInfo routeInfo) {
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
