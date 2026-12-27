// default package

import android.app.Activity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nv1 extends ls5 {
    public final /* synthetic */ qx1 o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv1(qx1 qx1Var, Activity activity) {
        super(activity, 3);
        this.o1 = qx1Var;
    }

    @Override // ls5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - an.M(120.0f)) + this.o1.V1);
    }
}
