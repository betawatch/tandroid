// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class up8 extends k37 {
    public final MediaRouter.RouteInfo a;

    public up8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // k37
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // k37
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
