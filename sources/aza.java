// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class aza extends FrameLayout {
    public final int[] a;
    public final /* synthetic */ bza b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aza(bza bzaVar, Context context) {
        super(context);
        this.b = bzaVar;
        this.a = new int[2];
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout;
        super.onLayout(z, i, i2, i3, i4);
        bza bzaVar = this.b;
        al5 al5Var = bzaVar.i;
        if (al5Var == null || al5Var.d.getChildCount() < 2 || bzaVar.u == null || (frameLayout = bzaVar.n) == null) {
            return;
        }
        int[] iArr = this.a;
        frameLayout.getLocationInWindow(iArr);
        float translationX = iArr[0] - bzaVar.n.getTranslationX();
        float translationY = iArr[1] - bzaVar.n.getTranslationY();
        View childAt = al5Var.d.getChildAt(1);
        childAt.getLocationInWindow(iArr);
        float translationX2 = iArr[0] - childAt.getTranslationX();
        float translationY2 = iArr[1] - childAt.getTranslationY();
        bzaVar.u.setTranslationY(((translationY2 - translationY) - r8.getMeasuredHeight()) - al5Var.getMeasuredHeight());
        bzaVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + (translationX2 - translationX)) - gl.M(12.0f));
    }
}
