// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class uu8 extends z77 {
    public final MediaRouter.RouteInfo a;

    public uu8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // z77
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // z77
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
