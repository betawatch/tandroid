// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cha extends FrameLayout implements xue {
    public zga[] a;
    public n57[] b;
    public int[] c;
    public aha d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (pm.S1()) {
            return (pm.M(490.0f) - (pm.M(2.0f) * (i - 1))) / i;
        }
        return (pm.q.x - (pm.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        zga zgaVar = this.a[i];
        FrameLayout frameLayout = zgaVar.f;
        cg2 cg2Var = zgaVar.e;
        if (cg2Var.getVisibility() != 0) {
            cg2Var.setVisibility(0);
        }
        cg2Var.a(z, true);
        AnimatorSet animatorSet = zgaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            zgaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        zgaVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        zgaVar.h.setDuration(200L);
        zgaVar.h.addListener(new yp8(zgaVar, (byte) 27));
        zgaVar.h.start();
    }

    public final void c(int i, int i2, n57 n57Var) {
        n57[] n57VarArr = this.b;
        n57VarArr[i] = n57Var;
        this.c[i] = i2;
        zga[] zgaVarArr = this.a;
        if (n57Var != null) {
            zgaVarArr[i].setVisibility(0);
            zgaVarArr[i].setMessageObject(n57Var);
        } else {
            zgaVarArr[i].clearAnimation();
            zgaVarArr[i].setVisibility(4);
            n57VarArr[i] = null;
        }
    }

    public aha getDelegate() {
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
        int size = this.r ? (View.MeasureSpec.getSize(i) - (pm.M(2.0f) * (this.e - 1))) / this.e : a(this.e);
        this.h = true;
        for (int i3 = 0; i3 < this.e; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = this.f ? 0 : pm.M(2.0f);
            layoutParams.leftMargin = (pm.M(2.0f) + size) * i3;
            if (i3 != this.e - 1) {
                layoutParams.width = size;
            } else if (pm.S1()) {
                layoutParams.width = pm.M(490.0f) - ((pm.M(2.0f) + size) * (this.e - 1));
            } else {
                layoutParams.width = pm.q.x - ((pm.M(2.0f) + size) * (this.e - 1));
            }
            layoutParams.height = size;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        this.h = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((this.f ? 0 : pm.M(2.0f)) + size, TLObject.FLAG_30));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(aha ahaVar) {
        this.d = ahaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        zga[] zgaVarArr = this.a;
        int i2 = 0;
        while (i2 < zgaVarArr.length) {
            zgaVarArr[i2].clearAnimation();
            zgaVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // xue
    public final void updateColors() {
        try {
            this.n.setColor(eve.v0(null, eve.ui, false));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
