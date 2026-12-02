// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class koa extends FrameLayout implements xsb {
    public goa[] a;
    public z77[] b;
    public int[] c;
    public hoa d;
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
        goa goaVar = this.a[i];
        FrameLayout frameLayout = goaVar.f;
        qh2 qh2Var = goaVar.e;
        if (qh2Var.getVisibility() != 0) {
            qh2Var.setVisibility(0);
        }
        qh2Var.a(z, true);
        AnimatorSet animatorSet = goaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            goaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        goaVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        goaVar.h.setDuration(200L);
        goaVar.h.addListener(new za9(goaVar, (byte) 16));
        goaVar.h.start();
    }

    public final void c(int i, int i2, z77 z77Var) {
        z77[] z77VarArr = this.b;
        z77VarArr[i] = z77Var;
        this.c[i] = i2;
        goa[] goaVarArr = this.a;
        if (z77Var != null) {
            goaVarArr[i].setVisibility(0);
            goaVarArr[i].setMessageObject(z77Var);
        } else {
            goaVarArr[i].clearAnimation();
            goaVarArr[i].setVisibility(4);
            z77VarArr[i] = null;
        }
    }

    public hoa getDelegate() {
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

    public void setDelegate(hoa hoaVar) {
        this.d = hoaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        goa[] goaVarArr = this.a;
        int i2 = 0;
        while (i2 < goaVarArr.length) {
            goaVarArr[i2].clearAnimation();
            goaVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // xsb
    public final void updateColors() {
        try {
            this.n.setColor(etb.w0(null, etb.Ci, false));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
