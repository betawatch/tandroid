// default package

import android.app.Activity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
