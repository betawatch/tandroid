// default package

import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class iq0 extends FrameLayout {
    public ObjectAnimator a;
    public t89 b;
    public cv c;
    public Paint d;
    public float e;
    public boolean f;
    public float h;
    public boolean n;
    public qm0 r;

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
        qm0 qm0Var = this.r;
        if (qm0Var != null) {
            qm0Var.setBounds(0, ((int) this.h) - bm.M(25.0f), getMeasuredWidth(), bm.M(5.0f) + getMeasuredHeight());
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
        this.a.setInterpolator(t63.f);
        this.a.start();
        mq0 mq0Var = ((cz1) this).w.m0;
        if (mq0Var != null) {
            mq0Var.setOpened(false);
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
            this.a.setInterpolator(t63.f);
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

    public hf9 getListView() {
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

    public void setBackgroundDrawable(qm0 qm0Var) {
        this.r = qm0Var;
        qm0Var.s(bm.M(22.0f));
        this.r.r(bm.M(5.0f));
        cv cvVar = this.c;
        km0 km0Var = qm0Var.U;
        if (km0Var == null) {
            km0Var = new km0(qm0Var, (byte) 0);
            qm0Var.U = km0Var;
        }
        cvVar.setOutlineProvider(km0Var);
    }
}
