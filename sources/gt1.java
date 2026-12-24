// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class gt1 extends hf9 {
    public final int[] n1;
    public ValueAnimator o1;
    public boolean p1;
    public final /* synthetic */ zv1 q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt1(zv1 zv1Var, zv1 zv1Var2, Activity activity, int i, k0c k0cVar) {
        super(3, i, k0cVar, activity, zv1Var2);
        this.q1 = zv1Var;
        this.n1 = new int[2];
        this.p1 = true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        super.onLayout(z, i, i2, i3, i4);
        aVar = ((e) this.q1).actionBar;
        t7 i5 = aVar.t(null).i(28);
        if (i5 != null) {
            int[] iArr = this.n1;
            getLocationInWindow(iArr);
            float x = getX();
            float width = getWidth() + x;
            i5.getLocationInWindow(iArr);
            float width2 = (i5.getWidth() / 2.0f) + iArr[0];
            int M = bm.M(20.0f);
            boolean z2 = wi6.a0;
            float f = width2 + (M * (z2 ? -1 : 1));
            boolean z3 = this.p1;
            if (z2) {
                q(!z3, f - x);
            } else {
                q(!z3, f - width);
            }
            this.p1 = false;
        }
    }

    public final void q(boolean z, float f) {
        ValueAnimator valueAnimator = this.o1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o1 = null;
        }
        if (!z) {
            setBubbleOffset(f);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V0, f);
        this.o1 = ofFloat;
        ofFloat.addUpdateListener(new g0(this, (byte) 29));
        this.o1.setInterpolator(a73.h);
        this.o1.setDuration(420L);
        this.o1.start();
    }
}
