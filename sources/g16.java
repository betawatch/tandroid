// default package

import android.os.Bundle;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class g16 extends b71 {
    public final /* synthetic */ rl3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g16(Bundle bundle, rl3 rl3Var) {
        super(bundle);
        this.f = rl3Var;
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
