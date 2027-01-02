// default package

import android.os.Bundle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uy5 extends e71 {
    public final /* synthetic */ dk3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy5(Bundle bundle, dk3 dk3Var) {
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
