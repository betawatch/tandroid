// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class g46 extends v71 {
    public final /* synthetic */ zm3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g46(Bundle bundle, zm3 zm3Var) {
        super(bundle);
        this.f = zm3Var;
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
