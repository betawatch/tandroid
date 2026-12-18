// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class tbb extends FrameLayout {
    public final /* synthetic */ ubb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tbb(ubb ubbVar, Context context) {
        super(context);
        this.a = ubbVar;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ubb ubbVar = this.a;
        dt5 dt5Var = ubbVar.i;
        if (dt5Var == null || dt5Var.d.getChildCount() < 2 || ubbVar.u == null || ubbVar.n == null) {
            return;
        }
        View childAt = dt5Var.d.getChildAt(1);
        float f = 0.0f;
        float f2 = 0.0f;
        while (childAt != null) {
            if (childAt == ubbVar.n) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ubbVar.u.getLayoutParams();
                ubbVar.u.setTranslationY(((f2 - ubbVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - ubbVar.u.getMeasuredHeight());
                ubbVar.u.q(0.0f, ((r3.getMeasuredWidth() / 2.0f) + ((f - ubbVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - cm.M(12.0f));
                return;
            } else {
                f += childAt.getLeft() - childAt.getScrollX();
                f2 += childAt.getTop() - childAt.getScrollY();
                childAt = childAt.getParent() instanceof View ? (View) childAt.getParent() : null;
            }
        }
    }
}
