// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ira extends FrameLayout implements bwb {
    public fra[] a;
    public ca7[] b;
    public int[] c;
    public gra d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (am.R1()) {
            return (am.M(490.0f) - (am.M(2.0f) * (i - 1))) / i;
        }
        return (am.q.x - (am.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        fra fraVar = this.a[i];
        FrameLayout frameLayout = fraVar.f;
        mi2 mi2Var = fraVar.e;
        if (mi2Var.getVisibility() != 0) {
            mi2Var.setVisibility(0);
        }
        mi2Var.a(z, true);
        AnimatorSet animatorSet = fraVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            fraVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        fraVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        fraVar.h.setDuration(200L);
        fraVar.h.addListener(new w29(fraVar, (byte) 22));
        fraVar.h.start();
    }

    public final void c(int i, int i2, ca7 ca7Var) {
        ca7[] ca7VarArr = this.b;
        ca7VarArr[i] = ca7Var;
        this.c[i] = i2;
        fra[] fraVarArr = this.a;
        if (ca7Var != null) {
            fraVarArr[i].setVisibility(0);
            fraVarArr[i].setMessageObject(ca7Var);
        } else {
            fraVarArr[i].clearAnimation();
            fraVarArr[i].setVisibility(4);
            ca7VarArr[i] = null;
        }
    }

    public gra getDelegate() {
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
        int size = this.r ? (View.MeasureSpec.getSize(i) - (am.M(2.0f) * (this.e - 1))) / this.e : a(this.e);
        this.h = true;
        for (int i3 = 0; i3 < this.e; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = this.f ? 0 : am.M(2.0f);
            layoutParams.leftMargin = (am.M(2.0f) + size) * i3;
            if (i3 != this.e - 1) {
                layoutParams.width = size;
            } else if (am.R1()) {
                layoutParams.width = am.M(490.0f) - ((am.M(2.0f) + size) * (this.e - 1));
            } else {
                layoutParams.width = am.q.x - ((am.M(2.0f) + size) * (this.e - 1));
            }
            layoutParams.height = size;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        this.h = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((this.f ? 0 : am.M(2.0f)) + size, TLObject.FLAG_30));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(gra graVar) {
        this.d = graVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        fra[] fraVarArr = this.a;
        int i2 = 0;
        while (i2 < fraVarArr.length) {
            fraVarArr[i2].clearAnimation();
            fraVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // bwb
    public final void updateColors() {
        try {
            this.n.setColor(jwb.x0(null, jwb.Ai, false));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
