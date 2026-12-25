// default package

import android.app.Activity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tv1 extends ss5 {
    public final /* synthetic */ wx1 o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv1(wx1 wx1Var, Activity activity) {
        super(activity, 3);
        this.o1 = wx1Var;
    }

    @Override // ss5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - cn.M(120.0f)) + this.o1.V1);
    }
}
