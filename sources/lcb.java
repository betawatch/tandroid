// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class lcb extends FrameLayout {
    public final /* synthetic */ mcb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lcb(mcb mcbVar, Context context) {
        super(context);
        this.a = mcbVar;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        mcb mcbVar = this.a;
        zt5 zt5Var = mcbVar.i;
        if (zt5Var == null || zt5Var.d.getChildCount() < 2 || mcbVar.u == null || mcbVar.n == null) {
            return;
        }
        View childAt = zt5Var.d.getChildAt(1);
        float f = 0.0f;
        float f2 = 0.0f;
        while (childAt != null) {
            if (childAt == mcbVar.n) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mcbVar.u.getLayoutParams();
                mcbVar.u.setTranslationY(((f2 - mcbVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - mcbVar.u.getMeasuredHeight());
                mcbVar.u.q(0.0f, ((r3.getMeasuredWidth() / 2.0f) + ((f - mcbVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - an.M(12.0f));
                return;
            } else {
                f += childAt.getLeft() - childAt.getScrollX();
                f2 += childAt.getTop() - childAt.getScrollY();
                childAt = childAt.getParent() instanceof View ? (View) childAt.getParent() : null;
            }
        }
    }
}
