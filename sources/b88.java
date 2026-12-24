// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class b88 implements OnBackAnimationCallback {
    public final /* synthetic */ c15 a;
    public final /* synthetic */ c15 b;
    public final /* synthetic */ a15 c;
    public final /* synthetic */ a15 d;

    public b88(c15 c15Var, c15 c15Var2, a15 a15Var, a15 a15Var2) {
        this.a = c15Var;
        this.b = c15Var2;
        this.c = a15Var;
        this.d = a15Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new bg0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new bg0(backEvent));
    }
}
