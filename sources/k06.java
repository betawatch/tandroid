// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k06 extends FrameLayout {
    public final j06 a;
    public final yg0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public k06(Activity activity) {
        super(activity);
        j06 j06Var = new j06(cn.M(104.0f), cn.M(111.0f), cn.M(12.0f), 8);
        this.a = j06Var;
        j06Var.b(3.0d);
        if (!j06Var.e) {
            invalidate();
        }
        j06Var.e = true;
        yg0 yg0Var = new yg0(activity);
        this.b = yg0Var;
        addView(yg0Var, eff.e(v28.S1, v28.S1, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, (Property<k06, Float>) View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, (Property<k06, Float>) View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(k93.g);
        this.c.setDuration(3000L);
        boolean e = ml6.e(512);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<k06, Float>) View.SCALE_X, getScaleX(), 1.05f, 1.0f), ObjectAnimator.ofFloat(this, (Property<k06, Float>) View.SCALE_Y, getScaleY(), 1.05f, 1.0f));
        this.c.setInterpolator(k93.g);
        this.c.setDuration(400L);
        this.c.start();
    }

    public final void b(boolean z, boolean z2) {
        ValueAnimator ofFloat;
        if (this.e != z) {
            this.e = z;
            j06 j06Var = this.a;
            if (z) {
                j06Var.b(3.0d);
            }
            if (j06Var.h != z) {
                j06Var.h = z;
                ValueAnimator valueAnimator = j06Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    j06Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(j06Var.i, 0.0f);
                    j06Var.j = ofFloat;
                    j06Var.k = (int) (2000.0f / cn.t);
                } else {
                    j06Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(j06Var.i, 1.0f);
                    j06Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new lh4((Object) j06Var, (byte) 24));
                ValueAnimator valueAnimator2 = j06Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                j06Var.j.start();
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            j06 j06Var = this.a;
            j06Var.c();
            j06Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        j06 j06Var = this.a;
        if (d > 1.5d) {
            j06Var.b(d);
        } else {
            j06Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        j06 j06Var = this.a;
        if (j06Var.e != z) {
            invalidate();
        }
        j06Var.e = z;
    }
}
