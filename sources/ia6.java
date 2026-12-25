// default package

import android.os.Bundle;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ia6 extends e91 {
    public final /* synthetic */ eq3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia6(Bundle bundle, eq3 eq3Var) {
        super(bundle);
        this.f = eq3Var;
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
