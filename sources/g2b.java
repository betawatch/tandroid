// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class g2b extends FrameLayout {
    public final /* synthetic */ h2b a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2b(h2b h2bVar, Context context) {
        super(context);
        this.a = h2bVar;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        h2b h2bVar = this.a;
        ln5 ln5Var = h2bVar.i;
        if (ln5Var == null || ln5Var.d.getChildCount() < 2 || h2bVar.u == null || h2bVar.n == null) {
            return;
        }
        View childAt = ln5Var.d.getChildAt(1);
        float f = 0.0f;
        float f2 = 0.0f;
        while (childAt != null) {
            if (childAt == h2bVar.n) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) h2bVar.u.getLayoutParams();
                h2bVar.u.setTranslationY(((f2 - h2bVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - h2bVar.u.getMeasuredHeight());
                h2bVar.u.p(0.0f, ((r3.getMeasuredWidth() / 2.0f) + ((f - h2bVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - am.M(12.0f));
                return;
            } else {
                f += childAt.getLeft() - childAt.getScrollX();
                f2 += childAt.getTop() - childAt.getScrollY();
                childAt = childAt.getParent() instanceof View ? (View) childAt.getParent() : null;
            }
        }
    }
}
