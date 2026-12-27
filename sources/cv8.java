// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cv8 extends p87 {
    public final MediaRouter.RouteInfo a;

    public cv8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // p87
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // p87
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
