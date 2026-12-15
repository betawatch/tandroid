// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class eo8 extends h27 {
    public final MediaRouter.RouteInfo a;

    public eo8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // h27
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // h27
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
