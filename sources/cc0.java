// default package

import android.app.Activity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class cc0 extends kc0 {
    public final /* synthetic */ bc0 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc0(lc0 lc0Var, Activity activity, bc0 bc0Var) {
        super(lc0Var, activity);
        this.H = bc0Var;
    }

    @Override // kc0, android.view.View
    public final void invalidate() {
        super.invalidate();
        this.H.invalidate();
    }
}
