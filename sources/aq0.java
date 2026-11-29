// default package

import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class aq0 extends FrameLayout {
    public ObjectAnimator a;
    public b39 b;
    public fv c;
    public Paint d;
    public float e;
    public boolean f;
    public float h;
    public boolean n;
    public jm0 r;

    public final void a() {
        ObjectAnimator objectAnimator = this.a;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.a.cancel();
            this.a = null;
        }
    }

    public final void b() {
        fv fvVar = this.c;
        jm0 jm0Var = this.r;
        if (jm0Var != null) {
            jm0Var.setBounds(0, ((int) this.h) - hm.L(25.0f), getMeasuredWidth(), hm.L(5.0f) + getMeasuredHeight());
            fvVar.invalidateOutline();
            fvVar.invalidate();
        }
    }

    public final void c() {
        if (this.f) {
            return;
        }
        this.f = true;
        a();
        fv fvVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fvVar, (Property<fv, Float>) FrameLayout.TRANSLATION_Y, fvVar.getTranslationY(), (getMeasuredHeight() - this.h) + hm.L(40.0f));
        this.a = ofFloat;
        ofFloat.addListener(new h0(this, (byte) 25));
        this.a.setDuration(150L);
        this.a.setInterpolator(r53.f);
        this.a.start();
        eq0 eq0Var = ((ry1) this).w.m0;
        if (eq0Var != null) {
            eq0Var.setOpened(false);
        }
    }

    public final void d(boolean z) {
        if (this.f) {
            return;
        }
        fv fvVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fvVar, (Property<fv, Float>) FrameLayout.TRANSLATION_Y, fvVar.getTranslationY(), 0.0f);
        this.a = ofFloat;
        if (z) {
            ofFloat.setDuration(320L);
            this.a.setInterpolator(new OvershootInterpolator(0.8f));
        } else {
            ofFloat.setDuration(150L);
            this.a.setInterpolator(r53.f);
        }
        this.a.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.h - hm.L(24.0f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public u99 getListView() {
        return this.c;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.b.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        fv fvVar = this.c;
        super.onMeasure(i, i2);
        if (this.n && !this.f) {
            fvVar.setTranslationY(hm.L(16.0f) + (fvVar.getMeasuredHeight() - fvVar.getPaddingTop()));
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
        fv fvVar = this.c;
        if (this.f) {
            return;
        }
        a();
        float translationY = fvVar.getTranslationY();
        if (translationY <= 0.0f || i2 <= 0) {
            return;
        }
        float f = translationY - i2;
        iArr[1] = i2;
        fvVar.setTranslationY(f >= 0.0f ? f : 0.0f);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        fv fvVar = this.c;
        if (this.f) {
            return;
        }
        a();
        if (i4 != 0) {
            float translationY = fvVar.getTranslationY() - i4;
            if (translationY < 0.0f) {
                translationY = 0.0f;
            }
            fvVar.setTranslationY(translationY);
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
        if (this.c.getTranslationY() > hm.L(16.0f)) {
            c();
        } else {
            d(false);
        }
    }

    public void setBackgroundDrawable(jm0 jm0Var) {
        this.r = jm0Var;
        jm0Var.s(hm.L(22.0f));
        this.r.r(hm.L(5.0f));
        fv fvVar = this.c;
        dm0 dm0Var = jm0Var.T;
        if (dm0Var == null) {
            dm0Var = new dm0(jm0Var, (byte) 0);
            jm0Var.T = dm0Var;
        }
        fvVar.setOutlineProvider(dm0Var);
    }
}
