// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l2b extends FrameLayout {
    public final int[] a;
    public final /* synthetic */ m2b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2b(m2b m2bVar, Context context) {
        super(context);
        this.b = m2bVar;
        this.a = new int[2];
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout;
        super.onLayout(z, i, i2, i3, i4);
        m2b m2bVar = this.b;
        mn5 mn5Var = m2bVar.i;
        if (mn5Var == null || mn5Var.d.getChildCount() < 2 || m2bVar.u == null || (frameLayout = m2bVar.n) == null) {
            return;
        }
        int[] iArr = this.a;
        frameLayout.getLocationInWindow(iArr);
        float translationX = iArr[0] - m2bVar.n.getTranslationX();
        float translationY = iArr[1] - m2bVar.n.getTranslationY();
        View childAt = mn5Var.d.getChildAt(1);
        childAt.getLocationInWindow(iArr);
        float translationX2 = iArr[0] - childAt.getTranslationX();
        float translationY2 = iArr[1] - childAt.getTranslationY();
        m2bVar.u.setTranslationY(((translationY2 - translationY) - r8.getMeasuredHeight()) - mn5Var.getMeasuredHeight());
        m2bVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + (translationX2 - translationX)) - bm.M(12.0f));
    }
}
