// default package

import android.os.Bundle;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gz5 extends d71 {
    public final /* synthetic */ bl3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz5(Bundle bundle, bl3 bl3Var) {
        super(bundle);
        this.f = bl3Var;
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
