// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class kz7 implements OnBackAnimationCallback {
    public final /* synthetic */ fv4 a;
    public final /* synthetic */ fv4 b;
    public final /* synthetic */ dv4 c;
    public final /* synthetic */ dv4 d;

    public kz7(fv4 fv4Var, fv4 fv4Var2, dv4 dv4Var, dv4 dv4Var2) {
        this.a = fv4Var;
        this.b = fv4Var2;
        this.c = dv4Var;
        this.d = dv4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new pe0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new pe0(backEvent));
    }
}
