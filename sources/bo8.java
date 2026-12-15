// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bo8 extends e27 {
    public final MediaRouter.RouteInfo a;

    public bo8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // e27
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // e27
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
