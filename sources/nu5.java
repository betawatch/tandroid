// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nu5 extends FrameLayout {
    public final mu5 a;
    public final mf0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public nu5(Activity activity) {
        super(activity);
        mu5 mu5Var = new mu5(bm.M(104.0f), bm.M(111.0f), bm.M(12.0f), 8);
        this.a = mu5Var;
        mu5Var.b(3.0d);
        if (!mu5Var.e) {
            invalidate();
        }
        mu5Var.e = true;
        mf0 mf0Var = new mf0(activity);
        this.b = mf0Var;
        addView(mf0Var, l3f.e(uv7.S1, uv7.S1, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, (Property<nu5, Float>) View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, (Property<nu5, Float>) View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(f73.g);
        this.c.setDuration(3000L);
        boolean e = bf6.e(512);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<nu5, Float>) View.SCALE_X, getScaleX(), 1.05f, 1.0f), ObjectAnimator.ofFloat(this, (Property<nu5, Float>) View.SCALE_Y, getScaleY(), 1.05f, 1.0f));
        this.c.setInterpolator(f73.g);
        this.c.setDuration(400L);
        this.c.start();
    }

    public final void b(boolean z, boolean z2) {
        ValueAnimator ofFloat;
        if (this.e != z) {
            this.e = z;
            mu5 mu5Var = this.a;
            if (z) {
                mu5Var.b(3.0d);
            }
            if (mu5Var.h != z) {
                mu5Var.h = z;
                ValueAnimator valueAnimator = mu5Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    mu5Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(mu5Var.i, 0.0f);
                    mu5Var.j = ofFloat;
                    mu5Var.k = (int) (2000.0f / bm.t);
                } else {
                    mu5Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(mu5Var.i, 1.0f);
                    mu5Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new nd4((Object) mu5Var, (byte) 21));
                ValueAnimator valueAnimator2 = mu5Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                mu5Var.j.start();
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            mu5 mu5Var = this.a;
            mu5Var.c();
            mu5Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        mu5 mu5Var = this.a;
        if (d > 1.5d) {
            mu5Var.b(d);
        } else {
            mu5Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        mu5 mu5Var = this.a;
        if (mu5Var.e != z) {
            invalidate();
        }
        mu5Var.e = z;
    }
}
