// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rsa extends FrameLayout implements rle {
    public osa[] a;
    public dc7[] b;
    public int[] c;
    public psa d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (nm.S1()) {
            return (nm.M(490.0f) - (nm.M(2.0f) * (i - 1))) / i;
        }
        return (nm.q.x - (nm.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        osa osaVar = this.a[i];
        FrameLayout frameLayout = osaVar.f;
        ki2 ki2Var = osaVar.e;
        if (ki2Var.getVisibility() != 0) {
            ki2Var.setVisibility(0);
        }
        ki2Var.a(z, true);
        AnimatorSet animatorSet = osaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            osaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        osaVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        osaVar.h.setDuration(200L);
        osaVar.h.addListener(new by8(osaVar, (byte) 27));
        osaVar.h.start();
    }

    public final void c(int i, int i2, dc7 dc7Var) {
        dc7[] dc7VarArr = this.b;
        dc7VarArr[i] = dc7Var;
        this.c[i] = i2;
        osa[] osaVarArr = this.a;
        if (dc7Var != null) {
            osaVarArr[i].setVisibility(0);
            osaVarArr[i].setMessageObject(dc7Var);
        } else {
            osaVarArr[i].clearAnimation();
            osaVarArr[i].setVisibility(4);
            dc7VarArr[i] = null;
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
        int size = this.r ? (View.MeasureSpec.getSize(i) - (nm.M(2.0f) * (this.e - 1))) / this.e : a(this.e);
        this.h = true;
        for (int i3 = 0; i3 < this.e; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = this.f ? 0 : nm.M(2.0f);
            layoutParams.leftMargin = (nm.M(2.0f) + size) * i3;
            if (i3 != this.e - 1) {
                layoutParams.width = size;
            } else if (nm.S1()) {
                layoutParams.width = nm.M(490.0f) - ((nm.M(2.0f) + size) * (this.e - 1));
            } else {
                layoutParams.width = nm.q.x - ((nm.M(2.0f) + size) * (this.e - 1));
            }
            layoutParams.height = size;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        this.h = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((this.f ? 0 : nm.M(2.0f)) + size, TLObject.FLAG_30));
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

    @Override // rle
    public final void updateColors() {
        try {
            this.n.setColor(yle.v0(null, yle.ui, false));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
