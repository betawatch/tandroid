// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jh8 extends ex6 {
    public final MediaRouter.RouteInfo a;

    public jh8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // ex6
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // ex6
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
