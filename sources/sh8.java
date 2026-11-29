// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sh8 extends yx6 {
    public final MediaRouter.RouteInfo a;

    public sh8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // yx6
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // yx6
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
