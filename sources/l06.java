// default package

import android.os.Bundle;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class l06 extends p61 {
    public final /* synthetic */ yk3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l06(Bundle bundle, yk3 yk3Var) {
        super(bundle);
        this.f = yk3Var;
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
