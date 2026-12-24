// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class s5b extends FrameLayout {
    public final /* synthetic */ t5b a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5b(t5b t5bVar, Context context) {
        super(context);
        this.a = t5bVar;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        t5b t5bVar = this.a;
        wo5 wo5Var = t5bVar.i;
        if (wo5Var == null || wo5Var.d.getChildCount() < 2 || t5bVar.u == null || t5bVar.n == null) {
            return;
        }
        View childAt = wo5Var.d.getChildAt(1);
        float f = 0.0f;
        float f2 = 0.0f;
        while (childAt != null) {
            if (childAt == t5bVar.n) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) t5bVar.u.getLayoutParams();
                t5bVar.u.setTranslationY(((f2 - t5bVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - t5bVar.u.getMeasuredHeight());
                t5bVar.u.p(0.0f, ((r3.getMeasuredWidth() / 2.0f) + ((f - t5bVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - bm.M(12.0f));
                return;
            } else {
                f += childAt.getLeft() - childAt.getScrollX();
                f2 += childAt.getTop() - childAt.getScrollY();
                childAt = childAt.getParent() instanceof View ? (View) childAt.getParent() : null;
            }
        }
    }
}
