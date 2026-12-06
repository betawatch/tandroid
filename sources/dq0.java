// default package

import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class dq0 extends FrameLayout {
    public ObjectAnimator a;
    public n79 b;
    public xu c;
    public Paint d;
    public float e;
    public boolean f;
    public float h;
    public boolean n;
    public lm0 r;

    public final void a() {
        ObjectAnimator objectAnimator = this.a;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.a.cancel();
            this.a = null;
        }
    }

    public final void b() {
        xu xuVar = this.c;
        lm0 lm0Var = this.r;
        if (lm0Var != null) {
            lm0Var.setBounds(0, ((int) this.h) - ul.M(25.0f), getMeasuredWidth(), ul.M(5.0f) + getMeasuredHeight());
            xuVar.invalidateOutline();
            xuVar.invalidate();
        }
    }

    public final void c() {
        if (this.f) {
            return;
        }
        this.f = true;
        a();
        xu xuVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(xuVar, (Property<xu, Float>) FrameLayout.TRANSLATION_Y, xuVar.getTranslationY(), (getMeasuredHeight() - this.h) + ul.M(40.0f));
        this.a = ofFloat;
        ofFloat.addListener(new h0(this, (byte) 25));
        this.a.setDuration(150L);
        this.a.setInterpolator(n63.f);
        this.a.start();
        hq0 hq0Var = ((xy1) this).w.m0;
        if (hq0Var != null) {
            hq0Var.setOpened(false);
        }
    }

    public final void d(boolean z) {
        if (this.f) {
            return;
        }
        xu xuVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(xuVar, (Property<xu, Float>) FrameLayout.TRANSLATION_Y, xuVar.getTranslationY(), 0.0f);
        this.a = ofFloat;
        if (z) {
            ofFloat.setDuration(320L);
            this.a.setInterpolator(new OvershootInterpolator(0.8f));
        } else {
            ofFloat.setDuration(150L);
            this.a.setInterpolator(n63.f);
        }
        this.a.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.h - ul.M(24.0f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public ce9 getListView() {
        return this.c;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.b.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        xu xuVar = this.c;
        super.onMeasure(i, i2);
        if (this.n && !this.f) {
            xuVar.setTranslationY(ul.M(16.0f) + (xuVar.getMeasuredHeight() - xuVar.getPaddingTop()));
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
        xu xuVar = this.c;
        if (this.f) {
            return;
        }
        a();
        float translationY = xuVar.getTranslationY();
        if (translationY <= 0.0f || i2 <= 0) {
            return;
        }
        float f = translationY - i2;
        iArr[1] = i2;
        xuVar.setTranslationY(f >= 0.0f ? f : 0.0f);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        xu xuVar = this.c;
        if (this.f) {
            return;
        }
        a();
        if (i4 != 0) {
            float translationY = xuVar.getTranslationY() - i4;
            if (translationY < 0.0f) {
                translationY = 0.0f;
            }
            xuVar.setTranslationY(translationY);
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
        if (this.c.getTranslationY() > ul.M(16.0f)) {
            c();
        } else {
            d(false);
        }
    }

    public void setBackgroundDrawable(lm0 lm0Var) {
        this.r = lm0Var;
        lm0Var.s(ul.M(22.0f));
        this.r.r(ul.M(5.0f));
        xu xuVar = this.c;
        fm0 fm0Var = lm0Var.U;
        if (fm0Var == null) {
            fm0Var = new fm0(lm0Var, (byte) 0);
            lm0Var.U = fm0Var;
        }
        xuVar.setOutlineProvider(fm0Var);
    }
}
