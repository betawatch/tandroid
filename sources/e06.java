// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e06 extends FrameLayout {
    public final d06 a;
    public final vg0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public e06(Activity activity) {
        super(activity);
        d06 d06Var = new d06(an.M(104.0f), an.M(111.0f), an.M(12.0f), 8);
        this.a = d06Var;
        d06Var.b(3.0d);
        if (!d06Var.e) {
            invalidate();
        }
        d06Var.e = true;
        vg0 vg0Var = new vg0(activity);
        this.b = vg0Var;
        addView(vg0Var, hyg.e(q28.S1, q28.S1, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, (Property<e06, Float>) View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, (Property<e06, Float>) View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(c93.g);
        this.c.setDuration(3000L);
        boolean e = gl6.e(512);
        this.f = e;
        if (e) {
            this.c.start();
        }
        setClipChildren(false);
    }

    public final void a() {
        if (this.d) {
            return;
        }
        AnimatorSet animatorSet = this.c;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.d = true;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.c = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<e06, Float>) View.SCALE_X, getScaleX(), 1.05f, 1.0f), ObjectAnimator.ofFloat(this, (Property<e06, Float>) View.SCALE_Y, getScaleY(), 1.05f, 1.0f));
        this.c.setInterpolator(c93.g);
        this.c.setDuration(400L);
        this.c.start();
    }

    public final void b(boolean z, boolean z2) {
        ValueAnimator ofFloat;
        if (this.e != z) {
            this.e = z;
            d06 d06Var = this.a;
            if (z) {
                d06Var.b(3.0d);
            }
            if (d06Var.h != z) {
                d06Var.h = z;
                ValueAnimator valueAnimator = d06Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    d06Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(d06Var.i, 0.0f);
                    d06Var.j = ofFloat;
                    d06Var.k = (int) (2000.0f / an.t);
                } else {
                    d06Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(d06Var.i, 1.0f);
                    d06Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new fh4((Object) d06Var, (byte) 24));
                ValueAnimator valueAnimator2 = d06Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                d06Var.j.start();
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            d06 d06Var = this.a;
            d06Var.c();
            d06Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        d06 d06Var = this.a;
        if (d > 1.5d) {
            d06Var.b(d);
        } else {
            d06Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        d06 d06Var = this.a;
        if (d06Var.e != z) {
            invalidate();
        }
        d06Var.e = z;
    }
}
