// default package

import android.os.Bundle;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
