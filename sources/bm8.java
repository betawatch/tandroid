// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bm8 extends o07 {
    public final MediaRouter.RouteInfo a;

    public bm8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // o07
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // o07
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
