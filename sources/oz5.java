// default package

import android.os.Bundle;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class oz5 extends e61 {
    public final /* synthetic */ gk3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz5(Bundle bundle, gk3 gk3Var) {
        super(bundle);
        this.f = gk3Var;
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
