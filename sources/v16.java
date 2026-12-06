// default package

import android.os.Bundle;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class v16 extends h71 {
    public final /* synthetic */ xl3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v16(Bundle bundle, xl3 xl3Var) {
        super(bundle);
        this.f = xl3Var;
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
