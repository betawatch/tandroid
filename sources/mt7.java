// default package

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class mt7 implements OnBackAnimationCallback {
    public final /* synthetic */ rs4 a;
    public final /* synthetic */ rs4 b;
    public final /* synthetic */ ps4 c;
    public final /* synthetic */ ps4 d;

    public mt7(rs4 rs4Var, rs4 rs4Var2, ps4 ps4Var, ps4 ps4Var2) {
        this.a = rs4Var;
        this.b = rs4Var2;
        this.c = ps4Var;
        this.d = ps4Var2;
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
