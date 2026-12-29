// default package

import android.os.Bundle;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h46 extends w71 {
    public final /* synthetic */ an3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h46(Bundle bundle, an3 an3Var) {
        super(bundle);
        this.f = an3Var;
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
