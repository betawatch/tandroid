// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kp8 extends m37 {
    public final MediaRouter.RouteInfo a;

    public kp8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // m37
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // m37
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
