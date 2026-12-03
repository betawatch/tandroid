// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class pw7 implements OnBackAnimationCallback {
    public final /* synthetic */ mu4 a;
    public final /* synthetic */ mu4 b;
    public final /* synthetic */ ku4 c;
    public final /* synthetic */ ku4 d;

    public pw7(mu4 mu4Var, mu4 mu4Var2, ku4 ku4Var, ku4 ku4Var2) {
        this.a = mu4Var;
        this.b = mu4Var2;
        this.c = ku4Var;
        this.d = ku4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new ee0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new ee0(backEvent));
    }
}
