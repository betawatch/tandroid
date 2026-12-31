// default package

import android.app.Activity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dt1 extends wj5 {
    public final /* synthetic */ wu1 o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt1(wu1 wu1Var, Activity activity) {
        super(activity, 3);
        this.o1 = wu1Var;
    }

    @Override // wj5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - pm.M(120.0f)) + this.o1.V1);
    }
}
