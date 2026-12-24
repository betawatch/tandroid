// default package

import android.os.Bundle;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class la6 extends g91 {
    public final /* synthetic */ gq3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la6(Bundle bundle, gq3 gq3Var) {
        super(bundle);
        this.f = gq3Var;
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
