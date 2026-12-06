// default package

import android.app.Activity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class eu1 extends uk5 {
    public final /* synthetic */ gw1 l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu1(gw1 gw1Var, Activity activity) {
        super(activity, 3);
        this.l1 = gw1Var;
    }

    @Override // uk5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - ul.M(120.0f)) + this.l1.R1);
    }
}
