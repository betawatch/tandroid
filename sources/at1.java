// default package

import android.app.Activity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class at1 extends ni5 {
    public final /* synthetic */ cv1 X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at1(cv1 cv1Var, Activity activity) {
        super(activity, 3);
        this.X0 = cv1Var;
    }

    @Override // ni5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - hl.M(120.0f)) + this.X0.R1);
    }
}
