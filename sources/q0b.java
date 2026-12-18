// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class q0b extends FrameLayout implements c6c {
    public n0b[] a;
    public ug7[] b;
    public int[] c;
    public o0b d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (cm.R1()) {
            return (cm.M(490.0f) - (cm.M(2.0f) * (i - 1))) / i;
        }
        return (cm.q.x - (cm.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        n0b n0bVar = this.a[i];
        FrameLayout frameLayout = n0bVar.f;
        ck2 ck2Var = n0bVar.e;
        if (ck2Var.getVisibility() != 0) {
            ck2Var.setVisibility(0);
        }
        ck2Var.a(z, true);
        AnimatorSet animatorSet = n0bVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            n0bVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        n0bVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        n0bVar.h.setDuration(200L);
        n0bVar.h.addListener(new t79(n0bVar, (byte) 23));
        n0bVar.h.start();
    }

    public final void c(int i, int i2, ug7 ug7Var) {
        ug7[] ug7VarArr = this.b;
        ug7VarArr[i] = ug7Var;
        this.c[i] = i2;
        n0b[] n0bVarArr = this.a;
        if (ug7Var != null) {
            n0bVarArr[i].setVisibility(0);
            n0bVarArr[i].setMessageObject(ug7Var);
        } else {
            n0bVarArr[i].clearAnimation();
            n0bVarArr[i].setVisibility(4);
            ug7VarArr[i] = null;
        }
    }

    public o0b getDelegate() {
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
        int size = this.r ? (View.MeasureSpec.getSize(i) - (cm.M(2.0f) * (this.e - 1))) / this.e : a(this.e);
        this.h = true;
        for (int i3 = 0; i3 < this.e; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = this.f ? 0 : cm.M(2.0f);
            layoutParams.leftMargin = (cm.M(2.0f) + size) * i3;
            if (i3 != this.e - 1) {
                layoutParams.width = size;
            } else if (cm.R1()) {
                layoutParams.width = cm.M(490.0f) - ((cm.M(2.0f) + size) * (this.e - 1));
            } else {
                layoutParams.width = cm.q.x - ((cm.M(2.0f) + size) * (this.e - 1));
            }
            layoutParams.height = size;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        this.h = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((this.f ? 0 : cm.M(2.0f)) + size, TLObject.FLAG_30));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(o0b o0bVar) {
        this.d = o0bVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        n0b[] n0bVarArr = this.a;
        int i2 = 0;
        while (i2 < n0bVarArr.length) {
            n0bVarArr[i2].clearAnimation();
            n0bVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // c6c
    public final void updateColors() {
        try {
            this.n.setColor(j6c.v0(null, j6c.ui, false));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
