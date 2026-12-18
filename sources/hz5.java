// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hz5 extends FrameLayout {
    public final gz5 a;
    public final xf0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public hz5(Activity activity) {
        super(activity);
        gz5 gz5Var = new gz5(cm.M(104.0f), cm.M(111.0f), cm.M(12.0f), 8);
        this.a = gz5Var;
        gz5Var.b(3.0d);
        if (!gz5Var.e) {
            invalidate();
        }
        gz5Var.e = true;
        xf0 xf0Var = new xf0(activity);
        this.b = xf0Var;
        addView(xf0Var, zdf.e(v18.S1, v18.S1, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, (Property<hz5, Float>) View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, (Property<hz5, Float>) View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(i83.g);
        this.c.setDuration(3000L);
        boolean e = fk6.e(512);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<hz5, Float>) View.SCALE_X, getScaleX(), 1.05f, 1.0f), ObjectAnimator.ofFloat(this, (Property<hz5, Float>) View.SCALE_Y, getScaleY(), 1.05f, 1.0f));
        this.c.setInterpolator(i83.g);
        this.c.setDuration(400L);
        this.c.start();
    }

    public final void b(boolean z, boolean z2) {
        ValueAnimator ofFloat;
        if (this.e != z) {
            this.e = z;
            gz5 gz5Var = this.a;
            if (z) {
                gz5Var.b(3.0d);
            }
            if (gz5Var.h != z) {
                gz5Var.h = z;
                ValueAnimator valueAnimator = gz5Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    gz5Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(gz5Var.i, 0.0f);
                    gz5Var.j = ofFloat;
                    gz5Var.k = (int) (2000.0f / cm.t);
                } else {
                    gz5Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(gz5Var.i, 1.0f);
                    gz5Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new kg4((Object) gz5Var, (byte) 22));
                ValueAnimator valueAnimator2 = gz5Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                gz5Var.j.start();
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            gz5 gz5Var = this.a;
            gz5Var.c();
            gz5Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        gz5 gz5Var = this.a;
        if (d > 1.5d) {
            gz5Var.b(d);
        } else {
            gz5Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        gz5 gz5Var = this.a;
        if (gz5Var.e != z) {
            invalidate();
        }
        gz5Var.e = z;
    }
}
