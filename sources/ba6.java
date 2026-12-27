// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ba6 extends z81 {
    public final /* synthetic */ yp3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba6(Bundle bundle, yp3 yp3Var) {
        super(bundle);
        this.f = yp3Var;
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
