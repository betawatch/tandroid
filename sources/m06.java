// default package

import android.os.Bundle;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class m06 extends p61 {
    public final /* synthetic */ yk3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m06(Bundle bundle, yk3 yk3Var) {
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
