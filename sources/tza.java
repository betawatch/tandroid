// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tza extends FrameLayout {
    public final int[] a;
    public final /* synthetic */ uza b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tza(uza uzaVar, Context context) {
        super(context);
        this.b = uzaVar;
        this.a = new int[2];
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout;
        super.onLayout(z, i, i2, i3, i4);
        uza uzaVar = this.b;
        tl5 tl5Var = uzaVar.i;
        if (tl5Var == null || tl5Var.d.getChildCount() < 2 || uzaVar.u == null || (frameLayout = uzaVar.n) == null) {
            return;
        }
        int[] iArr = this.a;
        frameLayout.getLocationInWindow(iArr);
        float translationX = iArr[0] - uzaVar.n.getTranslationX();
        float translationY = iArr[1] - uzaVar.n.getTranslationY();
        View childAt = tl5Var.d.getChildAt(1);
        childAt.getLocationInWindow(iArr);
        float translationX2 = iArr[0] - childAt.getTranslationX();
        float translationY2 = iArr[1] - childAt.getTranslationY();
        uzaVar.u.setTranslationY(((translationY2 - translationY) - r8.getMeasuredHeight()) - tl5Var.getMeasuredHeight());
        uzaVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + (translationX2 - translationX)) - ol.M(12.0f));
    }
}
