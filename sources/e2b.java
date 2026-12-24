// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class e2b extends FrameLayout implements e8c {
    public b2b[] a;
    public fi7[] b;
    public int[] c;
    public c2b d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (cn.S1()) {
            return (cn.M(490.0f) - (cn.M(2.0f) * (i - 1))) / i;
        }
        return (cn.q.x - (cn.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        b2b b2bVar = this.a[i];
        FrameLayout frameLayout = b2bVar.f;
        fl2 fl2Var = b2bVar.e;
        if (fl2Var.getVisibility() != 0) {
            fl2Var.setVisibility(0);
        }
        fl2Var.a(z, true);
        AnimatorSet animatorSet = b2bVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            b2bVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        b2bVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        b2bVar.h.setDuration(200L);
        b2bVar.h.addListener(new j59(b2bVar, (byte) 25));
        b2bVar.h.start();
    }

    public final void c(int i, int i2, fi7 fi7Var) {
        fi7[] fi7VarArr = this.b;
        fi7VarArr[i] = fi7Var;
        this.c[i] = i2;
        b2b[] b2bVarArr = this.a;
        if (fi7Var != null) {
            b2bVarArr[i].setVisibility(0);
            b2bVarArr[i].setMessageObject(fi7Var);
        } else {
            b2bVarArr[i].clearAnimation();
            b2bVarArr[i].setVisibility(4);
            fi7VarArr[i] = null;
        }
    }

    public c2b getDelegate() {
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
        int size = this.r ? (View.MeasureSpec.getSize(i) - (cn.M(2.0f) * (this.e - 1))) / this.e : a(this.e);
        this.h = true;
        for (int i3 = 0; i3 < this.e; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = this.f ? 0 : cn.M(2.0f);
            layoutParams.leftMargin = (cn.M(2.0f) + size) * i3;
            if (i3 != this.e - 1) {
                layoutParams.width = size;
            } else if (cn.S1()) {
                layoutParams.width = cn.M(490.0f) - ((cn.M(2.0f) + size) * (this.e - 1));
            } else {
                layoutParams.width = cn.q.x - ((cn.M(2.0f) + size) * (this.e - 1));
            }
            layoutParams.height = size;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        this.h = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((this.f ? 0 : cn.M(2.0f)) + size, TLObject.FLAG_30));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(c2b c2bVar) {
        this.d = c2bVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        b2b[] b2bVarArr = this.a;
        int i2 = 0;
        while (i2 < b2bVarArr.length) {
            b2bVarArr[i2].clearAnimation();
            b2bVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // e8c
    public final void updateColors() {
        try {
            this.n.setColor(l8c.v0(null, l8c.ui, false));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
