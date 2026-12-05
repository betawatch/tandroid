// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class h1b extends FrameLayout {
    public final int[] a;
    public final /* synthetic */ i1b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1b(i1b i1bVar, Context context) {
        super(context);
        this.b = i1bVar;
        this.a = new int[2];
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout;
        super.onLayout(z, i, i2, i3, i4);
        i1b i1bVar = this.b;
        cm5 cm5Var = i1bVar.i;
        if (cm5Var == null || cm5Var.d.getChildCount() < 2 || i1bVar.u == null || (frameLayout = i1bVar.n) == null) {
            return;
        }
        int[] iArr = this.a;
        frameLayout.getLocationInWindow(iArr);
        float translationX = iArr[0] - i1bVar.n.getTranslationX();
        float translationY = iArr[1] - i1bVar.n.getTranslationY();
        View childAt = cm5Var.d.getChildAt(1);
        childAt.getLocationInWindow(iArr);
        float translationX2 = iArr[0] - childAt.getTranslationX();
        float translationY2 = iArr[1] - childAt.getTranslationY();
        i1bVar.u.setTranslationY(((translationY2 - translationY) - r8.getMeasuredHeight()) - cm5Var.getMeasuredHeight());
        i1bVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + (translationX2 - translationX)) - pl.M(12.0f));
    }
}
