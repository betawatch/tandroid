// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class p18 implements OnBackAnimationCallback {
    public final /* synthetic */ aw4 a;
    public final /* synthetic */ aw4 b;
    public final /* synthetic */ yv4 c;
    public final /* synthetic */ yv4 d;

    public p18(aw4 aw4Var, aw4 aw4Var2, yv4 yv4Var, yv4 yv4Var2) {
        this.a = aw4Var;
        this.b = aw4Var2;
        this.c = yv4Var;
        this.d = yv4Var2;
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
