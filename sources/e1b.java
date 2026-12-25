// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e1b extends FrameLayout implements w6c {
    public b1b[] a;
    public qh7[] b;
    public int[] c;
    public c1b d;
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
        b1b b1bVar = this.a[i];
        FrameLayout frameLayout = b1bVar.f;
        dl2 dl2Var = b1bVar.e;
        if (dl2Var.getVisibility() != 0) {
            dl2Var.setVisibility(0);
        }
        dl2Var.a(z, true);
        AnimatorSet animatorSet = b1bVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            b1bVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        b1bVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        b1bVar.h.setDuration(200L);
        b1bVar.h.addListener(new k49(b1bVar, (byte) 25));
        b1bVar.h.start();
    }

    public final void c(int i, int i2, qh7 qh7Var) {
        qh7[] qh7VarArr = this.b;
        qh7VarArr[i] = qh7Var;
        this.c[i] = i2;
        b1b[] b1bVarArr = this.a;
        if (qh7Var != null) {
            b1bVarArr[i].setVisibility(0);
            b1bVarArr[i].setMessageObject(qh7Var);
        } else {
            b1bVarArr[i].clearAnimation();
            b1bVarArr[i].setVisibility(4);
            qh7VarArr[i] = null;
        }
    }

    public c1b getDelegate() {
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

    public void setDelegate(c1b c1bVar) {
        this.d = c1bVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        b1b[] b1bVarArr = this.a;
        int i2 = 0;
        while (i2 < b1bVarArr.length) {
            b1bVarArr[i2].clearAnimation();
            b1bVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // w6c
    public final void updateColors() {
        try {
            this.n.setColor(d7c.v0(null, d7c.ui, false));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
