// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q1b extends FrameLayout {
    public final int[] a;
    public final /* synthetic */ r1b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1b(r1b r1bVar, Context context) {
        super(context);
        this.b = r1bVar;
        this.a = new int[2];
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout;
        super.onLayout(z, i, i2, i3, i4);
        r1b r1bVar = this.b;
        im5 im5Var = r1bVar.i;
        if (im5Var == null || im5Var.d.getChildCount() < 2 || r1bVar.u == null || (frameLayout = r1bVar.n) == null) {
            return;
        }
        int[] iArr = this.a;
        frameLayout.getLocationInWindow(iArr);
        float translationX = iArr[0] - r1bVar.n.getTranslationX();
        float translationY = iArr[1] - r1bVar.n.getTranslationY();
        View childAt = im5Var.d.getChildAt(1);
        childAt.getLocationInWindow(iArr);
        float translationX2 = iArr[0] - childAt.getTranslationX();
        float translationY2 = iArr[1] - childAt.getTranslationY();
        r1bVar.u.setTranslationY(((translationY2 - translationY) - r8.getMeasuredHeight()) - im5Var.getMeasuredHeight());
        r1bVar.u.p(0.0f, ((childAt.getMeasuredWidth() / 2.0f) + (translationX2 - translationX)) - ul.M(12.0f));
    }
}
