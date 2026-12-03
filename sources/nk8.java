// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
