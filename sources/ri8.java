// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ri8 extends gy6 {
    public final MediaRouter.RouteInfo a;

    public ri8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // gy6
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // gy6
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
