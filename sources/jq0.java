// default package

import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class jq0 extends FrameLayout {
    public ObjectAnimator a;
    public p99 b;
    public cv c;
    public Paint d;
    public float e;
    public boolean f;
    public float h;
    public boolean n;
    public rm0 r;

    public final void a() {
        ObjectAnimator objectAnimator = this.a;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.a.cancel();
            this.a = null;
        }
    }

    public final void b() {
        cv cvVar = this.c;
        rm0 rm0Var = this.r;
        if (rm0Var != null) {
            rm0Var.setBounds(0, ((int) this.h) - bm.M(25.0f), getMeasuredWidth(), bm.M(5.0f) + getMeasuredHeight());
            cvVar.invalidateOutline();
            cvVar.invalidate();
        }
    }

    public final void c() {
        if (this.f) {
            return;
        }
        this.f = true;
        a();
        cv cvVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cvVar, (Property<cv, Float>) FrameLayout.TRANSLATION_Y, cvVar.getTranslationY(), (getMeasuredHeight() - this.h) + bm.M(40.0f));
        this.a = ofFloat;
        ofFloat.addListener(new h0(this, (byte) 25));
        this.a.setDuration(150L);
        this.a.setInterpolator(f73.f);
        this.a.start();
        nq0 nq0Var = ((yy1) this).w.m0;
        if (nq0Var != null) {
            nq0Var.setOpened(false);
        }
    }

    public final void d(boolean z) {
        if (this.f) {
            return;
        }
        cv cvVar = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cvVar, (Property<cv, Float>) FrameLayout.TRANSLATION_Y, cvVar.getTranslationY(), 0.0f);
        this.a = ofFloat;
        if (z) {
            ofFloat.setDuration(320L);
            this.a.setInterpolator(new OvershootInterpolator(0.8f));
        } else {
            ofFloat.setDuration(150L);
            this.a.setInterpolator(f73.f);
        }
        this.a.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.h - bm.M(24.0f)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public eg9 getListView() {
        return this.c;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.b.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        cv cvVar = this.c;
        super.onMeasure(i, i2);
        if (this.n && !this.f) {
            cvVar.setTranslationY(bm.M(16.0f) + (cvVar.getMeasuredHeight() - cvVar.getPaddingTop()));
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
        cv cvVar = this.c;
        if (this.f) {
            return;
        }
        a();
        float translationY = cvVar.getTranslationY();
        if (translationY <= 0.0f || i2 <= 0) {
            return;
        }
        float f = translationY - i2;
        iArr[1] = i2;
        cvVar.setTranslationY(f >= 0.0f ? f : 0.0f);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        cv cvVar = this.c;
        if (this.f) {
            return;
        }
        a();
        if (i4 != 0) {
            float translationY = cvVar.getTranslationY() - i4;
            if (translationY < 0.0f) {
                translationY = 0.0f;
            }
            cvVar.setTranslationY(translationY);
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
        if (this.c.getTranslationY() > bm.M(16.0f)) {
            c();
        } else {
            d(false);
        }
    }

    public void setBackgroundDrawable(rm0 rm0Var) {
        this.r = rm0Var;
        rm0Var.s(bm.M(22.0f));
        this.r.r(bm.M(5.0f));
        cv cvVar = this.c;
        lm0 lm0Var = rm0Var.U;
        if (lm0Var == null) {
            lm0Var = new lm0(rm0Var, (byte) 0);
            rm0Var.U = lm0Var;
        }
        cvVar.setOutlineProvider(lm0Var);
    }
}
