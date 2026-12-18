// default package

import android.os.Bundle;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d96 extends g81 {
    public final /* synthetic */ bp3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d96(Bundle bundle, bp3 bp3Var) {
        super(bundle);
        this.f = bp3Var;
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
