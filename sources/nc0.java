// default package

import android.app.Activity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nc0 extends vc0 {
    public final /* synthetic */ mc0 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc0(wc0 wc0Var, Activity activity, mc0 mc0Var) {
        super(wc0Var, activity);
        this.H = mc0Var;
    }

    @Override // vc0, android.view.View
    public final void invalidate() {
        super.invalidate();
        this.H.invalidate();
    }
}
