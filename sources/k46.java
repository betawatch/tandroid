// default package

import android.os.Bundle;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class k46 extends m71 {
    public final /* synthetic */ om3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k46(Bundle bundle, om3 om3Var) {
        super(bundle);
        this.f = om3Var;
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
