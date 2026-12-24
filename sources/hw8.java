// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class hw8 extends k97 {
    public final MediaRouter.RouteInfo a;

    public hw8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // k97
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // k97
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
