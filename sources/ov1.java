// default package

import android.app.Activity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ov1 extends ns5 {
    public final /* synthetic */ rx1 o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov1(rx1 rx1Var, Activity activity) {
        super(activity, 3);
        this.o1 = rx1Var;
    }

    @Override // ns5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - an.M(120.0f)) + this.o1.V1);
    }
}
