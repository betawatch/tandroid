// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dna extends FrameLayout implements qrb {
    public zma[] a;
    public a77[] b;
    public int[] c;
    public ana d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (hl.P1()) {
            return (hl.M(490.0f) - (hl.M(2.0f) * (i - 1))) / i;
        }
        return (hl.q.x - (hl.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        zma zmaVar = this.a[i];
        FrameLayout frameLayout = zmaVar.f;
        yg2 yg2Var = zmaVar.e;
        if (yg2Var.getVisibility() != 0) {
            yg2Var.setVisibility(0);
        }
        yg2Var.a(z, true);
        AnimatorSet animatorSet = zmaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            zmaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        zmaVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        zmaVar.h.setDuration(200L);
        zmaVar.h.addListener(new gs9(zmaVar, (byte) 14));
        zmaVar.h.start();
    }

    public final void c(int i, int i2, a77 a77Var) {
        a77[] a77VarArr = this.b;
        a77VarArr[i] = a77Var;
        this.c[i] = i2;
        zma[] zmaVarArr = this.a;
        if (a77Var != null) {
            zmaVarArr[i].setVisibility(0);
            zmaVarArr[i].setMessageObject(a77Var);
        } else {
            zmaVarArr[i].clearAnimation();
            zmaVarArr[i].setVisibility(4);
            a77VarArr[i] = null;
        }
    }

    public ana getDelegate() {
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
        int size = this.r ? (View.MeasureSpec.getSize(i) - (hl.M(2.0f) * (this.e - 1))) / this.e : a(this.e);
        this.h = true;
        for (int i3 = 0; i3 < this.e; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = this.f ? 0 : hl.M(2.0f);
            layoutParams.leftMargin = (hl.M(2.0f) + size) * i3;
            if (i3 != this.e - 1) {
                layoutParams.width = size;
            } else if (hl.P1()) {
                layoutParams.width = hl.M(490.0f) - ((hl.M(2.0f) + size) * (this.e - 1));
            } else {
                layoutParams.width = hl.q.x - ((hl.M(2.0f) + size) * (this.e - 1));
            }
            layoutParams.height = size;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        this.h = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((this.f ? 0 : hl.M(2.0f)) + size, TLObject.FLAG_30));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(ana anaVar) {
        this.d = anaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        zma[] zmaVarArr = this.a;
        int i2 = 0;
        while (i2 < zmaVarArr.length) {
            zmaVarArr[i2].clearAnimation();
            zmaVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // qrb
    public final void updateColors() {
        try {
            this.n.setColor(xrb.w0(null, xrb.Ci, false));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
