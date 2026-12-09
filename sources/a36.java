// default package

import android.os.Bundle;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class a36 extends m71 {
    public final /* synthetic */ bm3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a36(Bundle bundle, bm3 bm3Var) {
        super(bundle);
        this.f = bm3Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z || z2) {
            return;
        }
        this.f.removeSelfFromStack();
    }
}
