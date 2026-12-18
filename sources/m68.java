// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class m68 implements OnBackAnimationCallback {
    public final /* synthetic */ xz4 a;
    public final /* synthetic */ xz4 b;
    public final /* synthetic */ vz4 c;
    public final /* synthetic */ vz4 d;

    public m68(xz4 xz4Var, xz4 xz4Var2, vz4 vz4Var, vz4 vz4Var2) {
        this.a = xz4Var;
        this.b = xz4Var2;
        this.c = vz4Var;
        this.d = vz4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new bf0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new bf0(backEvent));
    }
}
