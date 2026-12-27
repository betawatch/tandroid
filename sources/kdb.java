// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class kdb extends FrameLayout {
    public final /* synthetic */ ldb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kdb(ldb ldbVar, Context context) {
        super(context);
        this.a = ldbVar;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ldb ldbVar = this.a;
        bu5 bu5Var = ldbVar.i;
        if (bu5Var == null || bu5Var.d.getChildCount() < 2 || ldbVar.u == null || ldbVar.n == null) {
            return;
        }
        View childAt = bu5Var.d.getChildAt(1);
        float f = 0.0f;
        float f2 = 0.0f;
        while (childAt != null) {
            if (childAt == ldbVar.n) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ldbVar.u.getLayoutParams();
                ldbVar.u.setTranslationY(((f2 - ldbVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - ldbVar.u.getMeasuredHeight());
                ldbVar.u.q(0.0f, ((r3.getMeasuredWidth() / 2.0f) + ((f - ldbVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - an.M(12.0f));
                return;
            } else {
                f += childAt.getLeft() - childAt.getScrollX();
                f2 += childAt.getTop() - childAt.getScrollY();
                childAt = childAt.getParent() instanceof View ? (View) childAt.getParent() : null;
            }
        }
    }
}
