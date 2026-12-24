// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class qdb extends FrameLayout {
    public final /* synthetic */ rdb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qdb(rdb rdbVar, Context context) {
        super(context);
        this.a = rdbVar;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        rdb rdbVar = this.a;
        ku5 ku5Var = rdbVar.i;
        if (ku5Var == null || ku5Var.d.getChildCount() < 2 || rdbVar.u == null || rdbVar.n == null) {
            return;
        }
        View childAt = ku5Var.d.getChildAt(1);
        float f = 0.0f;
        float f2 = 0.0f;
        while (childAt != null) {
            if (childAt == rdbVar.n) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) rdbVar.u.getLayoutParams();
                rdbVar.u.setTranslationY(((f2 - rdbVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - rdbVar.u.getMeasuredHeight());
                rdbVar.u.q(0.0f, ((r3.getMeasuredWidth() / 2.0f) + ((f - rdbVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - cn.M(12.0f));
                return;
            } else {
                f += childAt.getLeft() - childAt.getScrollX();
                f2 += childAt.getTop() - childAt.getScrollY();
                childAt = childAt.getParent() instanceof View ? (View) childAt.getParent() : null;
            }
        }
    }
}
