// default package

import android.os.Bundle;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class h16 extends c71 {
    public final /* synthetic */ sl3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h16(Bundle bundle, sl3 sl3Var) {
        super(bundle);
        this.f = sl3Var;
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
