// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class usa extends FrameLayout implements vxb {
    public rsa[] a;
    public ab7[] b;
    public int[] c;
    public ssa d;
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
        rsa rsaVar = this.a[i];
        FrameLayout frameLayout = rsaVar.f;
        yi2 yi2Var = rsaVar.e;
        if (yi2Var.getVisibility() != 0) {
            yi2Var.setVisibility(0);
        }
        yi2Var.a(z, true);
        AnimatorSet animatorSet = rsaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            rsaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        rsaVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        rsaVar.h.setDuration(200L);
        rsaVar.h.addListener(new z09(rsaVar, (byte) 23));
        rsaVar.h.start();
    }

    public final void c(int i, int i2, ab7 ab7Var) {
        ab7[] ab7VarArr = this.b;
        ab7VarArr[i] = ab7Var;
        this.c[i] = i2;
        rsa[] rsaVarArr = this.a;
        if (ab7Var != null) {
            rsaVarArr[i].setVisibility(0);
            rsaVarArr[i].setMessageObject(ab7Var);
        } else {
            rsaVarArr[i].clearAnimation();
            rsaVarArr[i].setVisibility(4);
            ab7VarArr[i] = null;
        }
    }

    public ssa getDelegate() {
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

    public void setDelegate(ssa ssaVar) {
        this.d = ssaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        rsa[] rsaVarArr = this.a;
        int i2 = 0;
        while (i2 < rsaVarArr.length) {
            rsaVarArr[i2].clearAnimation();
            rsaVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // vxb
    public final void updateColors() {
        try {
            this.n.setColor(cyb.v0(null, cyb.ui, false));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
