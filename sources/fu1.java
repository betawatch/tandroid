// default package

import android.app.Activity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fu1 extends xl5 {
    public final /* synthetic */ hw1 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fu1(hw1 hw1Var, Activity activity) {
        super(activity, 3);
        this.l1 = hw1Var;
    }

    @Override // xl5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - am.M(120.0f)) + this.l1.R1);
    }
}
