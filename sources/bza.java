// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class bza extends FrameLayout {
    public final int[] a;
    public final /* synthetic */ cza b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bza(cza czaVar, Context context) {
        super(context);
        this.b = czaVar;
        this.a = new int[2];
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout;
        super.onLayout(z, i, i2, i3, i4);
        cza czaVar = this.b;
        zk5 zk5Var = czaVar.i;
        if (zk5Var == null || zk5Var.d.getChildCount() < 2 || czaVar.u == null || (frameLayout = czaVar.n) == null) {
            return;
        }
        int[] iArr = this.a;
        frameLayout.getLocationInWindow(iArr);
        float translationX = iArr[0] - czaVar.n.getTranslationX();
        float translationY = iArr[1] - czaVar.n.getTranslationY();
        View childAt = zk5Var.d.getChildAt(1);
        childAt.getLocationInWindow(iArr);
        float translationX2 = iArr[0] - childAt.getTranslationX();
        float translationY2 = iArr[1] - childAt.getTranslationY();
        czaVar.u.setTranslationY(((translationY2 - translationY) - r8.getMeasuredHeight()) - zk5Var.getMeasuredHeight());
        czaVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + (translationX2 - translationX)) - gl.M(12.0f));
    }
}
