// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class rcb extends FrameLayout {
    public final /* synthetic */ scb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rcb(scb scbVar, Context context) {
        super(context);
        this.a = scbVar;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        scb scbVar = this.a;
        gu5 gu5Var = scbVar.i;
        if (gu5Var == null || gu5Var.d.getChildCount() < 2 || scbVar.u == null || scbVar.n == null) {
            return;
        }
        View childAt = gu5Var.d.getChildAt(1);
        float f = 0.0f;
        float f2 = 0.0f;
        while (childAt != null) {
            if (childAt == scbVar.n) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) scbVar.u.getLayoutParams();
                scbVar.u.setTranslationY(((f2 - scbVar.n.getPaddingTop()) - marginLayoutParams.topMargin) - scbVar.u.getMeasuredHeight());
                scbVar.u.q(0.0f, ((r3.getMeasuredWidth() / 2.0f) + ((f - scbVar.n.getPaddingLeft()) - marginLayoutParams.leftMargin)) - cn.M(12.0f));
                return;
            } else {
                f += childAt.getLeft() - childAt.getScrollX();
                f2 += childAt.getTop() - childAt.getScrollY();
                childAt = childAt.getParent() instanceof View ? (View) childAt.getParent() : null;
            }
        }
    }
}
