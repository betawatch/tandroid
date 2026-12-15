// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class c08 implements OnBackAnimationCallback {
    public final /* synthetic */ vv4 a;
    public final /* synthetic */ vv4 b;
    public final /* synthetic */ tv4 c;
    public final /* synthetic */ tv4 d;

    public c08(vv4 vv4Var, vv4 vv4Var2, tv4 tv4Var, tv4 tv4Var2) {
        this.a = vv4Var;
        this.b = vv4Var2;
        this.c = tv4Var;
        this.d = tv4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new qe0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new qe0(backEvent));
    }
}
