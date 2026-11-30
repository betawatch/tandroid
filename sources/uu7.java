// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class uu7 implements OnBackAnimationCallback {
    public final /* synthetic */ ws4 a;
    public final /* synthetic */ ws4 b;
    public final /* synthetic */ us4 c;
    public final /* synthetic */ us4 d;

    public uu7(ws4 ws4Var, ws4 ws4Var2, us4 us4Var, us4 us4Var2) {
        this.a = ws4Var;
        this.b = ws4Var2;
        this.c = us4Var;
        this.d = us4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new hd0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new hd0(backEvent));
    }
}
