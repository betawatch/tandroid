// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lp5 extends FrameLayout {
    public final kp5 a;
    public final vf0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public lp5(Activity activity) {
        super(activity);
        kp5 kp5Var = new kp5(pm.M(104.0f), pm.M(111.0f), pm.M(12.0f), 8);
        this.a = kp5Var;
        kp5Var.b(3.0d);
        if (!kp5Var.e) {
            invalidate();
        }
        kp5Var.e = true;
        vf0 vf0Var = new vf0(activity);
        this.b = vf0Var;
        addView(vf0Var, f2i.e(jq7.S1, jq7.S1, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, (Property<lp5, Float>) View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, (Property<lp5, Float>) View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(q33.g);
        this.c.setDuration(3000L);
        boolean e = a3i.e(512);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<lp5, Float>) View.SCALE_X, getScaleX(), 1.05f, 1.0f), ObjectAnimator.ofFloat(this, (Property<lp5, Float>) View.SCALE_Y, getScaleY(), 1.05f, 1.0f));
        this.c.setInterpolator(q33.g);
        this.c.setDuration(400L);
        this.c.start();
    }

    public final void b(boolean z, boolean z2) {
        ValueAnimator ofFloat;
        if (this.e != z) {
            this.e = z;
            kp5 kp5Var = this.a;
            if (z) {
                kp5Var.b(3.0d);
            }
            if (kp5Var.h != z) {
                kp5Var.h = z;
                ValueAnimator valueAnimator = kp5Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    kp5Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(kp5Var.i, 0.0f);
                    kp5Var.j = ofFloat;
                    kp5Var.k = (int) (2000.0f / pm.t);
                } else {
                    kp5Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(kp5Var.i, 1.0f);
                    kp5Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new v94((Object) kp5Var, (byte) 24));
                ValueAnimator valueAnimator2 = kp5Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                kp5Var.j.start();
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            kp5 kp5Var = this.a;
            kp5Var.c();
            kp5Var.a(getWidth() / 2, getHeight() / 2, canvas, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        kp5 kp5Var = this.a;
        if (d > 1.5d) {
            kp5Var.b(d);
        } else {
            kp5Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        kp5 kp5Var = this.a;
        if (kp5Var.e != z) {
            invalidate();
        }
        kp5Var.e = z;
    }
}
