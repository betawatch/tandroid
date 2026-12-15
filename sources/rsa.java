// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rsa extends FrameLayout implements oxb {
    public osa[] a;
    public xa7[] b;
    public int[] c;
    public psa d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (bm.R1()) {
            return (bm.M(490.0f) - (bm.M(2.0f) * (i - 1))) / i;
        }
        return (bm.q.x - (bm.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        osa osaVar = this.a[i];
        FrameLayout frameLayout = osaVar.f;
        yi2 yi2Var = osaVar.e;
        if (yi2Var.getVisibility() != 0) {
            yi2Var.setVisibility(0);
        }
        yi2Var.a(z, true);
        AnimatorSet animatorSet = osaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            osaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        osaVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        osaVar.h.setDuration(200L);
        osaVar.h.addListener(new w09(osaVar, (byte) 23));
        osaVar.h.start();
    }

    public final void c(int i, int i2, xa7 xa7Var) {
        xa7[] xa7VarArr = this.b;
        xa7VarArr[i] = xa7Var;
        this.c[i] = i2;
        osa[] osaVarArr = this.a;
        if (xa7Var != null) {
            osaVarArr[i].setVisibility(0);
            osaVarArr[i].setMessageObject(xa7Var);
        } else {
            osaVarArr[i].clearAnimation();
            osaVarArr[i].setVisibility(4);
            xa7VarArr[i] = null;
        }
    }

    public psa getDelegate() {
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
        int size = this.r ? (View.MeasureSpec.getSize(i) - (bm.M(2.0f) * (this.e - 1))) / this.e : a(this.e);
        this.h = true;
        for (int i3 = 0; i3 < this.e; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = this.f ? 0 : bm.M(2.0f);
            layoutParams.leftMargin = (bm.M(2.0f) + size) * i3;
            if (i3 != this.e - 1) {
                layoutParams.width = size;
            } else if (bm.R1()) {
                layoutParams.width = bm.M(490.0f) - ((bm.M(2.0f) + size) * (this.e - 1));
            } else {
                layoutParams.width = bm.q.x - ((bm.M(2.0f) + size) * (this.e - 1));
            }
            layoutParams.height = size;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        this.h = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((this.f ? 0 : bm.M(2.0f)) + size, TLObject.FLAG_30));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(psa psaVar) {
        this.d = psaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        osa[] osaVarArr = this.a;
        int i2 = 0;
        while (i2 < osaVarArr.length) {
            osaVarArr[i2].clearAnimation();
            osaVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // oxb
    public final void updateColors() {
        try {
            this.n.setColor(vxb.v0(null, vxb.ui, false));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
