// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class a08 implements OnBackAnimationCallback {
    public final /* synthetic */ tv4 a;
    public final /* synthetic */ tv4 b;
    public final /* synthetic */ rv4 c;
    public final /* synthetic */ rv4 d;

    public a08(tv4 tv4Var, tv4 tv4Var2, rv4 rv4Var, rv4 rv4Var2) {
        this.a = tv4Var;
        this.b = tv4Var2;
        this.c = rv4Var;
        this.d = rv4Var2;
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
