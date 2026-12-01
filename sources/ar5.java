// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ar5 extends FrameLayout {
    public final zq5 a;
    public final ne0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public ar5(Activity activity) {
        super(activity);
        zq5 zq5Var = new zq5(gl.M(104.0f), gl.M(111.0f), gl.M(12.0f), 8);
        this.a = zq5Var;
        zq5Var.b(3.0d);
        if (!zq5Var.e) {
            invalidate();
        }
        zq5Var.e = true;
        ne0 ne0Var = new ne0(activity);
        this.b = ne0Var;
        addView(ne0Var, vxe.e(135, 135, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, (Property<ar5, Float>) View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, (Property<ar5, Float>) View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(q53.g);
        this.c.setDuration(3000L);
        boolean e = mb6.e(512);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<ar5, Float>) View.SCALE_X, getScaleX(), 1.05f, 1.0f), ObjectAnimator.ofFloat(this, (Property<ar5, Float>) View.SCALE_Y, getScaleY(), 1.05f, 1.0f));
        this.c.setInterpolator(q53.g);
        this.c.setDuration(400L);
        this.c.start();
    }

    public final void b(boolean z, boolean z2) {
        ValueAnimator ofFloat;
        if (this.e != z) {
            this.e = z;
            zq5 zq5Var = this.a;
            if (z) {
                zq5Var.b(3.0d);
            }
            if (zq5Var.h != z) {
                zq5Var.h = z;
                ValueAnimator valueAnimator = zq5Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    zq5Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(zq5Var.i, 0.0f);
                    zq5Var.j = ofFloat;
                    zq5Var.k = (int) (2000.0f / gl.t);
                } else {
                    zq5Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(zq5Var.i, 1.0f);
                    zq5Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new ch4((Object) zq5Var, (byte) 15));
                ValueAnimator valueAnimator2 = zq5Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                zq5Var.j.start();
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            zq5 zq5Var = this.a;
            zq5Var.c();
            zq5Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        zq5 zq5Var = this.a;
        if (d > 1.5d) {
            zq5Var.b(d);
        } else {
            zq5Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        zq5 zq5Var = this.a;
        if (zq5Var.e != z) {
            invalidate();
        }
        zq5Var.e = z;
    }
}
