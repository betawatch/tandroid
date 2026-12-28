// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class g08 implements OnBackAnimationCallback {
    public final /* synthetic */ ww4 a;
    public final /* synthetic */ ww4 b;
    public final /* synthetic */ uw4 c;
    public final /* synthetic */ uw4 d;

    public g08(ww4 ww4Var, ww4 ww4Var2, uw4 uw4Var, uw4 uw4Var2) {
        this.a = ww4Var;
        this.b = ww4Var2;
        this.c = uw4Var;
        this.d = uw4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new gf0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new gf0(backEvent));
    }
}
