// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class e78 implements OnBackAnimationCallback {
    public final /* synthetic */ a15 a;
    public final /* synthetic */ a15 b;
    public final /* synthetic */ y05 c;
    public final /* synthetic */ y05 d;

    public e78(a15 a15Var, a15 a15Var2, y05 y05Var, y05 y05Var2) {
        this.a = a15Var;
        this.b = a15Var2;
        this.c = y05Var;
        this.d = y05Var2;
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
