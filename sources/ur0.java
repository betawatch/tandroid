// default package

import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ur0 extends FrameLayout {
    public ObjectAnimator a;
    public bh9 b;
    public cw c;
    public Paint d;
    public float e;
    public boolean f;
    public float h;
    public boolean n;
    public eo0 r;

    public final void a() {
        ObjectAnimator objectAnimator = this.a;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.a.cancel();
            this.a = null;
        }
    }

    public final void b() {
        cw cwVar = this.c;
        eo0 eo0Var = this.r;
        if (eo0Var != null) {
            eo0Var.setBounds(0, ((int) this.h) - an.M(25.0f), getMeasuredWidth(), an.M(5.0f) + getMeasuredHeight());
            cwVar.invalidateOutline();
            cwVar.invalidate();
        }
    }

    public final void c() {
        if (this.f) {
            return;
        }
        this.f = true;
        a();
        cw cwVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cwVar, (Property<cw, Float>) FrameLayout.TRANSLATION_Y, cwVar.getTranslationY(), (getMeasuredHeight() - this.h) + an.M(40.0f));
        this.a = ofFloat;
        ofFloat.addListener(new g0(this, (byte) 27));
        this.a.setDuration(150L);
        this.a.setInterpolator(c93.f);
        this.a.start();
        yr0 yr0Var = ((m02) this).w.p0;
        if (yr0Var != null) {
            yr0Var.setOpened(false);
        }
    }

    public final void d(boolean z) {
        if (this.f) {
            return;
        }
        cw cwVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cwVar, (Property<cw, Float>) FrameLayout.TRANSLATION_Y, cwVar.getTranslationY(), 0.0f);
        this.a = ofFloat;
        if (z) {
            ofFloat.setDuration(320L);
            this.a.setInterpolator(new OvershootInterpolator(0.8f));
        } else {
            ofFloat.setDuration(150L);
            this.a.setInterpolator(c93.f);
        }
        this.a.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.h - an.M(24.0f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public pn9 getListView() {
        return this.c;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.b.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        cw cwVar = this.c;
        super.onMeasure(i, i2);
        if (this.n && !this.f) {
            cwVar.setTranslationY(an.M(16.0f) + (cwVar.getMeasuredHeight() - cwVar.getPaddingTop()));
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
        cw cwVar = this.c;
        if (this.f) {
            return;
        }
        a();
        float translationY = cwVar.getTranslationY();
        if (translationY <= 0.0f || i2 <= 0) {
            return;
        }
        float f = translationY - i2;
        iArr[1] = i2;
        cwVar.setTranslationY(f >= 0.0f ? f : 0.0f);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        cw cwVar = this.c;
        if (this.f) {
            return;
        }
        a();
        if (i4 != 0) {
            float translationY = cwVar.getTranslationY() - i4;
            if (translationY < 0.0f) {
                translationY = 0.0f;
            }
            cwVar.setTranslationY(translationY);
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
        if (this.c.getTranslationY() > an.M(16.0f)) {
            c();
        } else {
            d(false);
        }
    }

    public void setBackgroundDrawable(eo0 eo0Var) {
        this.r = eo0Var;
        eo0Var.s(an.M(22.0f));
        this.r.r(an.M(5.0f));
        cw cwVar = this.c;
        yn0 yn0Var = eo0Var.W;
        if (yn0Var == null) {
            yn0Var = new yn0(eo0Var, (byte) 0);
            eo0Var.W = yn0Var;
        }
        cwVar.setOutlineProvider(yn0Var);
    }
}
