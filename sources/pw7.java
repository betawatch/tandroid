// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class pw7 implements OnBackAnimationCallback {
    public final /* synthetic */ nu4 a;
    public final /* synthetic */ nu4 b;
    public final /* synthetic */ lu4 c;
    public final /* synthetic */ lu4 d;

    public pw7(nu4 nu4Var, nu4 nu4Var2, lu4 lu4Var, lu4 lu4Var2) {
        this.a = nu4Var;
        this.b = nu4Var2;
        this.c = lu4Var;
        this.d = lu4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new fe0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new fe0(backEvent));
    }
}
