// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g06 extends FrameLayout {
    public final f06 a;
    public final vg0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public g06(Activity activity) {
        super(activity);
        f06 f06Var = new f06(an.M(104.0f), an.M(111.0f), an.M(12.0f), 8);
        this.a = f06Var;
        f06Var.b(3.0d);
        if (!f06Var.e) {
            invalidate();
        }
        f06Var.e = true;
        vg0 vg0Var = new vg0(activity);
        this.b = vg0Var;
        addView(vg0Var, tzg.e(e38.S1, e38.S1, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, (Property<g06, Float>) View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, (Property<g06, Float>) View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(d93.g);
        this.c.setDuration(3000L);
        boolean e = il6.e(512);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<g06, Float>) View.SCALE_X, getScaleX(), 1.05f, 1.0f), ObjectAnimator.ofFloat(this, (Property<g06, Float>) View.SCALE_Y, getScaleY(), 1.05f, 1.0f));
        this.c.setInterpolator(d93.g);
        this.c.setDuration(400L);
        this.c.start();
    }

    public final void b(boolean z, boolean z2) {
        ValueAnimator ofFloat;
        if (this.e != z) {
            this.e = z;
            f06 f06Var = this.a;
            if (z) {
                f06Var.b(3.0d);
            }
            if (f06Var.h != z) {
                f06Var.h = z;
                ValueAnimator valueAnimator = f06Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    f06Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(f06Var.i, 0.0f);
                    f06Var.j = ofFloat;
                    f06Var.k = (int) (2000.0f / an.t);
                } else {
                    f06Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(f06Var.i, 1.0f);
                    f06Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new gh4((Object) f06Var, (byte) 24));
                ValueAnimator valueAnimator2 = f06Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                f06Var.j.start();
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            f06 f06Var = this.a;
            f06Var.c();
            f06Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        f06 f06Var = this.a;
        if (d > 1.5d) {
            f06Var.b(d);
        } else {
            f06Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        f06 f06Var = this.a;
        if (f06Var.e != z) {
            invalidate();
        }
        f06Var.e = z;
    }
}
