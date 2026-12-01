// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class joa extends FrameLayout implements vsb {
    public foa[] a;
    public a87[] b;
    public int[] c;
    public goa d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (gl.P1()) {
            return (gl.M(490.0f) - (gl.M(2.0f) * (i - 1))) / i;
        }
        return (gl.q.x - (gl.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        foa foaVar = this.a[i];
        FrameLayout frameLayout = foaVar.f;
        qh2 qh2Var = foaVar.e;
        if (qh2Var.getVisibility() != 0) {
            qh2Var.setVisibility(0);
        }
        qh2Var.a(z, true);
        AnimatorSet animatorSet = foaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            foaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        foaVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        foaVar.h.setDuration(200L);
        foaVar.h.addListener(new ya9(foaVar, (byte) 16));
        foaVar.h.start();
    }

    public final void c(int i, int i2, a87 a87Var) {
        a87[] a87VarArr = this.b;
        a87VarArr[i] = a87Var;
        this.c[i] = i2;
        foa[] foaVarArr = this.a;
        if (a87Var != null) {
            foaVarArr[i].setVisibility(0);
            foaVarArr[i].setMessageObject(a87Var);
        } else {
            foaVarArr[i].clearAnimation();
            foaVarArr[i].setVisibility(4);
            a87VarArr[i] = null;
        }
    }

    public goa getDelegate() {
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
        int size = this.r ? (View.MeasureSpec.getSize(i) - (gl.M(2.0f) * (this.e - 1))) / this.e : a(this.e);
        this.h = true;
        for (int i3 = 0; i3 < this.e; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = this.f ? 0 : gl.M(2.0f);
            layoutParams.leftMargin = (gl.M(2.0f) + size) * i3;
            if (i3 != this.e - 1) {
                layoutParams.width = size;
            } else if (gl.P1()) {
                layoutParams.width = gl.M(490.0f) - ((gl.M(2.0f) + size) * (this.e - 1));
            } else {
                layoutParams.width = gl.q.x - ((gl.M(2.0f) + size) * (this.e - 1));
            }
            layoutParams.height = size;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        this.h = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((this.f ? 0 : gl.M(2.0f)) + size, TLObject.FLAG_30));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(goa goaVar) {
        this.d = goaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        foa[] foaVarArr = this.a;
        int i2 = 0;
        while (i2 < foaVarArr.length) {
            foaVarArr[i2].clearAnimation();
            foaVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // vsb
    public final void updateColors() {
        try {
            this.n.setColor(ctb.w0(null, ctb.Ci, false));
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
