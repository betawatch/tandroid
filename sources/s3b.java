// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class s3b extends FrameLayout {
    public final /* synthetic */ t3b a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3b(t3b t3bVar, Context context) {
        super(context);
        this.a = t3bVar;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        t3b t3bVar = this.a;
        go5 go5Var = t3bVar.i;
        if (go5Var == null || go5Var.d.getChildCount() < 2 || t3bVar.u == null || t3bVar.n == null) {
            return;
        }
        View childAt = go5Var.d.getChildAt(1);
        float f = 0.0f;
        float f2 = 0.0f;
        while (childAt != null) {
            if (childAt == t3bVar.n) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) t3bVar.u.getLayoutParams();
                t3bVar.u.setTranslationY(((f2 - t3bVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - t3bVar.u.getMeasuredHeight());
                t3bVar.u.p(0.0f, ((r3.getMeasuredWidth() / 2.0f) + ((f - t3bVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - bm.M(12.0f));
                return;
            } else {
                f += childAt.getLeft() - childAt.getScrollX();
                f2 += childAt.getTop() - childAt.getScrollY();
                childAt = childAt.getParent() instanceof View ? (View) childAt.getParent() : null;
            }
        }
    }
}
