// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ema extends FrameLayout implements tqb {
    public bma[] a;
    public s67[] b;
    public int[] c;
    public cma d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (hm.O1()) {
            return (hm.L(490.0f) - (hm.L(2.0f) * (i - 1))) / i;
        }
        return (hm.q.x - (hm.L(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        bma bmaVar = this.a[i];
        FrameLayout frameLayout = bmaVar.f;
        vh2 vh2Var = bmaVar.e;
        if (vh2Var.getVisibility() != 0) {
            vh2Var.setVisibility(0);
        }
        vh2Var.a(z, true);
        AnimatorSet animatorSet = bmaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            bmaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        bmaVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        bmaVar.h.setDuration(200L);
        bmaVar.h.addListener(new z89(bmaVar, (byte) 16));
        bmaVar.h.start();
    }

    public final void c(int i, int i2, s67 s67Var) {
        s67[] s67VarArr = this.b;
        s67VarArr[i] = s67Var;
        this.c[i] = i2;
        bma[] bmaVarArr = this.a;
        if (s67Var != null) {
            bmaVarArr[i].setVisibility(0);
            bmaVarArr[i].setMessageObject(s67Var);
        } else {
            bmaVarArr[i].clearAnimation();
            bmaVarArr[i].setVisibility(4);
            s67VarArr[i] = null;
        }
    }

    public cma getDelegate() {
        return this.d;
    }

    @Override // android.view.View
    public final void invalidate() {
        for (int i = 0; i < 6; i++) {
            this.a[i].invalidate();
        }
        super.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View[] viewArr = this.a;
        int size = this.r ? (View.MeasureSpec.getSize(i) - (hm.L(2.0f) * (this.e - 1))) / this.e : a(this.e);
        this.h = true;
        for (int i3 = 0; i3 < this.e; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = this.f ? 0 : hm.L(2.0f);
            layoutParams.leftMargin = (hm.L(2.0f) + size) * i3;
            if (i3 != this.e - 1) {
                layoutParams.width = size;
            } else if (hm.O1()) {
                layoutParams.width = hm.L(490.0f) - ((hm.L(2.0f) + size) * (this.e - 1));
            } else {
                layoutParams.width = hm.q.x - ((hm.L(2.0f) + size) * (this.e - 1));
            }
            layoutParams.height = size;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        this.h = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((this.f ? 0 : hm.L(2.0f)) + size, TLObject.FLAG_30));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(cma cmaVar) {
        this.d = cmaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        bma[] bmaVarArr = this.a;
        int i2 = 0;
        while (i2 < bmaVarArr.length) {
            bmaVarArr[i2].clearAnimation();
            bmaVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // tqb
    public final void updateColors() {
        try {
            this.n.setColor(brb.w0(null, brb.Ci, false));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
