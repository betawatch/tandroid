// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class nk8 extends xz6 {
    public final MediaRouter.RouteInfo a;

    public nk8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // xz6
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // xz6
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
