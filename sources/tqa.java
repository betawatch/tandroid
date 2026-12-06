// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tqa extends FrameLayout implements kvb {
    public pqa[] a;
    public k97[] b;
    public int[] c;
    public qqa d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (ul.Q1()) {
            return (ul.M(490.0f) - (ul.M(2.0f) * (i - 1))) / i;
        }
        return (ul.q.x - (ul.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        pqa pqaVar = this.a[i];
        FrameLayout frameLayout = pqaVar.f;
        ii2 ii2Var = pqaVar.e;
        if (ii2Var.getVisibility() != 0) {
            ii2Var.setVisibility(0);
        }
        ii2Var.a(z, true);
        AnimatorSet animatorSet = pqaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            pqaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        pqaVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        pqaVar.h.setDuration(200L);
        pqaVar.h.addListener(new g59(pqaVar, (byte) 20));
        pqaVar.h.start();
    }

    public final void c(int i, int i2, k97 k97Var) {
        k97[] k97VarArr = this.b;
        k97VarArr[i] = k97Var;
        this.c[i] = i2;
        pqa[] pqaVarArr = this.a;
        if (k97Var != null) {
            pqaVarArr[i].setVisibility(0);
            pqaVarArr[i].setMessageObject(k97Var);
        } else {
            pqaVarArr[i].clearAnimation();
            pqaVarArr[i].setVisibility(4);
            k97VarArr[i] = null;
        }
    }

    public qqa getDelegate() {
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
        int size = this.r ? (View.MeasureSpec.getSize(i) - (ul.M(2.0f) * (this.e - 1))) / this.e : a(this.e);
        this.h = true;
        for (int i3 = 0; i3 < this.e; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = this.f ? 0 : ul.M(2.0f);
            layoutParams.leftMargin = (ul.M(2.0f) + size) * i3;
            if (i3 != this.e - 1) {
                layoutParams.width = size;
            } else if (ul.Q1()) {
                layoutParams.width = ul.M(490.0f) - ((ul.M(2.0f) + size) * (this.e - 1));
            } else {
                layoutParams.width = ul.q.x - ((ul.M(2.0f) + size) * (this.e - 1));
            }
            layoutParams.height = size;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        this.h = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((this.f ? 0 : ul.M(2.0f)) + size, TLObject.FLAG_30));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(qqa qqaVar) {
        this.d = qqaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        pqa[] pqaVarArr = this.a;
        int i2 = 0;
        while (i2 < pqaVarArr.length) {
            pqaVarArr[i2].clearAnimation();
            pqaVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // kvb
    public final void updateColors() {
        try {
            this.n.setColor(svb.x0(null, svb.Ai, false));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
