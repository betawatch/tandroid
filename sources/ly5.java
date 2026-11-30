// default package

import android.os.Bundle;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ly5 extends e61 {
    public final /* synthetic */ dk3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly5(Bundle bundle, dk3 dk3Var) {
        super(bundle);
        this.f = dk3Var;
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
