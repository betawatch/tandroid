// default package

import android.app.Activity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class iu1 extends yl5 {
    public final /* synthetic */ kw1 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iu1(kw1 kw1Var, Activity activity) {
        super(activity, 3);
        this.l1 = kw1Var;
    }

    @Override // yl5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - bm.M(120.0f)) + this.l1.R1);
    }
}
