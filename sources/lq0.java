// default package

import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class lq0 extends FrameLayout {
    public ObjectAnimator a;
    public a29 b;
    public pv c;
    public Paint d;
    public float e;
    public boolean f;
    public float h;
    public boolean n;
    public zm0 r;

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
        zm0 zm0Var = this.r;
        if (zm0Var != null) {
            zm0Var.setBounds(0, ((int) this.h) - pm.M(25.0f), getMeasuredWidth(), pm.M(5.0f) + getMeasuredHeight());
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
        this.a.setInterpolator(q33.f);
        this.a.start();
        pq0 pq0Var = ((gx1) this).w.p0;
        if (pq0Var != null) {
            pq0Var.setOpened(false);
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
            this.a.setInterpolator(q33.f);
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

    public a89 getListView() {
        return this.c;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.b.d();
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

    public void setBackgroundDrawable(zm0 zm0Var) {
        this.r = zm0Var;
        zm0Var.s(pm.M(22.0f));
        this.r.r(pm.M(5.0f));
        pv pvVar = this.c;
        tm0 tm0Var = zm0Var.W;
        if (tm0Var == null) {
            tm0Var = new tm0(zm0Var, (byte) 0);
            zm0Var.W = tm0Var;
        }
        pvVar.setOutlineProvider(tm0Var);
    }
}
