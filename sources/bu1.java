// default package

import android.app.Activity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bu1 extends an5 {
    public final /* synthetic */ yv1 o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bu1(yv1 yv1Var, Activity activity) {
        super(activity, 3);
        this.o1 = yv1Var;
    }

    @Override // an5, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setTranslationY(((-getTop()) - nm.M(120.0f)) + this.o1.V1);
    }
}
