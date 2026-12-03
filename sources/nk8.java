// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
