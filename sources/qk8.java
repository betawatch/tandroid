// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qk8 extends pz6 {
    public final MediaRouter.RouteInfo a;

    public qk8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // pz6
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // pz6
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
