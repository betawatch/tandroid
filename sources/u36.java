// default package

import android.os.Bundle;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class u36 extends p71 {
    public final /* synthetic */ nm3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u36(Bundle bundle, nm3 nm3Var) {
        super(bundle);
        this.f = nm3Var;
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
