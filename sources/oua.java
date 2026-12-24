// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class oua extends FrameLayout implements h0c {
    public lua[] a;
    public fc7[] b;
    public int[] c;
    public mua d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (bm.S1()) {
            return (bm.M(490.0f) - (bm.M(2.0f) * (i - 1))) / i;
        }
        return (bm.q.x - (bm.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        lua luaVar = this.a[i];
        FrameLayout frameLayout = luaVar.f;
        yi2 yi2Var = luaVar.e;
        if (yi2Var.getVisibility() != 0) {
            yi2Var.setVisibility(0);
        }
        yi2Var.a(z, true);
        AnimatorSet animatorSet = luaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            luaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        luaVar.h = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_X, z ? 0.81f : 1.0f), ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.SCALE_Y, z ? 0.81f : 1.0f));
        luaVar.h.setDuration(200L);
        luaVar.h.addListener(new o29(luaVar, (byte) 23));
        luaVar.h.start();
    }

    public final void c(int i, int i2, fc7 fc7Var) {
        fc7[] fc7VarArr = this.b;
        fc7VarArr[i] = fc7Var;
        this.c[i] = i2;
        lua[] luaVarArr = this.a;
        if (fc7Var != null) {
            luaVarArr[i].setVisibility(0);
            luaVarArr[i].setMessageObject(fc7Var);
        } else {
            luaVarArr[i].clearAnimation();
            luaVarArr[i].setVisibility(4);
            fc7VarArr[i] = null;
        }
    }

    public mua getDelegate() {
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
        int size = this.r ? (View.MeasureSpec.getSize(i) - (bm.M(2.0f) * (this.e - 1))) / this.e : a(this.e);
        this.h = true;
        for (int i3 = 0; i3 < this.e; i3++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i3].getLayoutParams();
            layoutParams.topMargin = this.f ? 0 : bm.M(2.0f);
            layoutParams.leftMargin = (bm.M(2.0f) + size) * i3;
            if (i3 != this.e - 1) {
                layoutParams.width = size;
            } else if (bm.S1()) {
                layoutParams.width = bm.M(490.0f) - ((bm.M(2.0f) + size) * (this.e - 1));
            } else {
                layoutParams.width = bm.q.x - ((bm.M(2.0f) + size) * (this.e - 1));
            }
            layoutParams.height = size;
            layoutParams.gravity = 51;
            viewArr[i3].setLayoutParams(layoutParams);
        }
        this.h = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((this.f ? 0 : bm.M(2.0f)) + size, TLObject.FLAG_30));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(mua muaVar) {
        this.d = muaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        lua[] luaVarArr = this.a;
        int i2 = 0;
        while (i2 < luaVarArr.length) {
            luaVarArr[i2].clearAnimation();
            luaVarArr[i2].setVisibility(i2 < i ? 0 : 4);
            i2++;
        }
        this.e = i;
    }

    @Override // h0c
    public final void updateColors() {
        try {
            this.n.setColor(p0c.v0(null, p0c.ui, false));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
