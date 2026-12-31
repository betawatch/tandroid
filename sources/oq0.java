// default package

import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class oq0 extends FrameLayout {
    public ObjectAnimator a;
    public n59 b;
    public pv c;
    public Paint d;
    public float e;
    public boolean f;
    public float h;
    public boolean n;
    public cn0 r;

    public final void a() {
        ObjectAnimator objectAnimator = this.a;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.a.cancel();
            this.a = null;
        }
    }

    public final void b() {
        pv pvVar = this.c;
        cn0 cn0Var = this.r;
        if (cn0Var != null) {
            cn0Var.setBounds(0, ((int) this.h) - pm.M(25.0f), getMeasuredWidth(), pm.M(5.0f) + getMeasuredHeight());
            pvVar.invalidateOutline();
            pvVar.invalidate();
        }
    }

    public final void c() {
        if (this.f) {
            return;
        }
        this.f = true;
        a();
        pv pvVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(pvVar, (Property<pv, Float>) FrameLayout.TRANSLATION_Y, pvVar.getTranslationY(), (getMeasuredHeight() - this.h) + pm.M(40.0f));
        this.a = ofFloat;
        ofFloat.addListener(new g0(this, (byte) 26));
        this.a.setDuration(150L);
        this.a.setInterpolator(t43.f);
        this.a.start();
        sq0 sq0Var = ((sx1) this).w.p0;
        if (sq0Var != null) {
            sq0Var.setOpened(false);
        }
    }

    public final void d(boolean z) {
        if (this.f) {
            return;
        }
        pv pvVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(pvVar, (Property<pv, Float>) FrameLayout.TRANSLATION_Y, pvVar.getTranslationY(), 0.0f);
        this.a = ofFloat;
        if (z) {
            ofFloat.setDuration(320L);
            this.a.setInterpolator(new OvershootInterpolator(0.8f));
        } else {
            ofFloat.setDuration(150L);
            this.a.setInterpolator(t43.f);
        }
        this.a.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.h - pm.M(24.0f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public rb9 getListView() {
        return this.c;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.b.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        pv pvVar = this.c;
        super.onMeasure(i, i2);
        if (this.n && !this.f) {
            pvVar.setTranslationY(pm.M(16.0f) + (pvVar.getMeasuredHeight() - pvVar.getPaddingTop()));
            d(true);
            this.n = false;
        }
        b();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        pv pvVar = this.c;
        if (this.f) {
            return;
        }
        a();
        float translationY = pvVar.getTranslationY();
        if (translationY <= 0.0f || i2 <= 0) {
            return;
        }
        float f = translationY - i2;
        iArr[1] = i2;
        pvVar.setTranslationY(f >= 0.0f ? f : 0.0f);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        pv pvVar = this.c;
        if (this.f) {
            return;
        }
        a();
        if (i4 != 0) {
            float translationY = pvVar.getTranslationY() - i4;
            if (translationY < 0.0f) {
                translationY = 0.0f;
            }
            pvVar.setTranslationY(translationY);
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.b.b = i;
        if (this.f) {
            return;
        }
        a();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return !this.f && i == 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.b.b = 0;
        boolean z = this.f;
        if (z || z) {
            return;
        }
        if (this.c.getTranslationY() > pm.M(16.0f)) {
            c();
        } else {
            d(false);
        }
    }

    public void setBackgroundDrawable(cn0 cn0Var) {
        this.r = cn0Var;
        cn0Var.s(pm.M(22.0f));
        this.r.r(pm.M(5.0f));
        pv pvVar = this.c;
        wm0 wm0Var = cn0Var.W;
        if (wm0Var == null) {
            wm0Var = new wm0(cn0Var, (byte) 0);
            cn0Var.W = wm0Var;
        }
        pvVar.setOutlineProvider(wm0Var);
    }
}
