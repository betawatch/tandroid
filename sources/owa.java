// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class owa extends FrameLayout {
    public final int[] a;
    public final /* synthetic */ pwa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public owa(pwa pwaVar, Context context) {
        super(context);
        this.b = pwaVar;
        this.a = new int[2];
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout;
        super.onLayout(z, i, i2, i3, i4);
        pwa pwaVar = this.b;
        yi5 yi5Var = pwaVar.i;
        if (yi5Var == null || yi5Var.d.getChildCount() < 2 || pwaVar.u == null || (frameLayout = pwaVar.n) == null) {
            return;
        }
        int[] iArr = this.a;
        frameLayout.getLocationInWindow(iArr);
        float translationX = iArr[0] - pwaVar.n.getTranslationX();
        float translationY = iArr[1] - pwaVar.n.getTranslationY();
        View childAt = yi5Var.d.getChildAt(1);
        childAt.getLocationInWindow(iArr);
        float translationX2 = iArr[0] - childAt.getTranslationX();
        float translationY2 = iArr[1] - childAt.getTranslationY();
        pwaVar.u.setTranslationY(((translationY2 - translationY) - r8.getMeasuredHeight()) - yi5Var.getMeasuredHeight());
        pwaVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + (translationX2 - translationX)) - gl.M(12.0f));
    }
}
