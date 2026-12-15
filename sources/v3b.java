// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class v3b extends FrameLayout {
    public final /* synthetic */ w3b a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3b(w3b w3bVar, Context context) {
        super(context);
        this.a = w3bVar;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        w3b w3bVar = this.a;
        io5 io5Var = w3bVar.i;
        if (io5Var == null || io5Var.d.getChildCount() < 2 || w3bVar.u == null || w3bVar.n == null) {
            return;
        }
        View childAt = io5Var.d.getChildAt(1);
        float f = 0.0f;
        float f2 = 0.0f;
        while (childAt != null) {
            if (childAt == w3bVar.n) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) w3bVar.u.getLayoutParams();
                w3bVar.u.setTranslationY(((f2 - w3bVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - w3bVar.u.getMeasuredHeight());
                w3bVar.u.p(0.0f, ((r3.getMeasuredWidth() / 2.0f) + ((f - w3bVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - bm.M(12.0f));
                return;
            } else {
                f += childAt.getLeft() - childAt.getScrollX();
                f2 += childAt.getTop() - childAt.getScrollY();
                childAt = childAt.getParent() instanceof View ? (View) childAt.getParent() : null;
            }
        }
    }
}
