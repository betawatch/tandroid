// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class cw8 extends d97 {
    public final MediaRouter.RouteInfo a;

    public cw8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // d97
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // d97
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
