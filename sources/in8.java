// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class in8 extends t17 {
    public final MediaRouter.RouteInfo a;

    public in8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // t17
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // t17
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
