// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
