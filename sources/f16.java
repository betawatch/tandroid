// default package

import android.os.Bundle;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class f16 extends b71 {
    public final /* synthetic */ rl3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f16(Bundle bundle, rl3 rl3Var) {
        super(bundle);
        this.f = rl3Var;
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
