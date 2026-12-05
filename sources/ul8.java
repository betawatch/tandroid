// default package

import android.media.MediaRouter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ul8 extends i07 {
    public final MediaRouter.RouteInfo a;

    public ul8(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // i07
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // i07
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
