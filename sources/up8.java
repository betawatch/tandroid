// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
