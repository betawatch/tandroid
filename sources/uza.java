// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class uza extends FrameLayout {
    public final int[] a;
    public final /* synthetic */ vza b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uza(vza vzaVar, Context context) {
        super(context);
        this.b = vzaVar;
        this.a = new int[2];
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout;
        super.onLayout(z, i, i2, i3, i4);
        vza vzaVar = this.b;
        vl5 vl5Var = vzaVar.i;
        if (vl5Var == null || vl5Var.d.getChildCount() < 2 || vzaVar.u == null || (frameLayout = vzaVar.n) == null) {
            return;
        }
        int[] iArr = this.a;
        frameLayout.getLocationInWindow(iArr);
        float translationX = iArr[0] - vzaVar.n.getTranslationX();
        float translationY = iArr[1] - vzaVar.n.getTranslationY();
        View childAt = vl5Var.d.getChildAt(1);
        childAt.getLocationInWindow(iArr);
        float translationX2 = iArr[0] - childAt.getTranslationX();
        float translationY2 = iArr[1] - childAt.getTranslationY();
        vzaVar.u.setTranslationY(((translationY2 - translationY) - r8.getMeasuredHeight()) - vl5Var.getMeasuredHeight());
        vzaVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + (translationX2 - translationX)) - pl.M(12.0f));
    }
}
