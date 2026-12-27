// default package

import android.os.Bundle;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class da6 extends a91 {
    public final /* synthetic */ zp3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da6(Bundle bundle, zp3 zp3Var) {
        super(bundle);
        this.f = zp3Var;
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
