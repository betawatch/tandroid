// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jr5 extends FrameLayout {
    public final ir5 a;
    public final wf0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public jr5(Activity activity) {
        super(activity);
        ir5 ir5Var = new ir5(pm.M(104.0f), pm.M(111.0f), pm.M(12.0f), 8);
        this.a = ir5Var;
        ir5Var.b(3.0d);
        if (!ir5Var.e) {
            invalidate();
        }
        ir5Var.e = true;
        wf0 wf0Var = new wf0(activity);
        this.b = wf0Var;
        addView(wf0Var, g2i.e(ws7.S1, ws7.S1, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, (Property<jr5, Float>) View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, (Property<jr5, Float>) View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(t43.g);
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
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, (Property<jr5, Float>) View.SCALE_X, getScaleX(), 1.05f, 1.0f), ObjectAnimator.ofFloat(this, (Property<jr5, Float>) View.SCALE_Y, getScaleY(), 1.05f, 1.0f));
        this.c.setInterpolator(t43.g);
        this.c.setDuration(400L);
        this.c.start();
    }

    public final void b(boolean z, boolean z2) {
        ValueAnimator ofFloat;
        if (this.e != z) {
            this.e = z;
            ir5 ir5Var = this.a;
            if (z) {
                ir5Var.b(3.0d);
            }
            if (ir5Var.h != z) {
                ir5Var.h = z;
                ValueAnimator valueAnimator = ir5Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    ir5Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(ir5Var.i, 0.0f);
                    ir5Var.j = ofFloat;
                    ir5Var.k = (int) (2000.0f / pm.t);
                } else {
                    ir5Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(ir5Var.i, 1.0f);
                    ir5Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new nb4((Object) ir5Var, (byte) 24));
                ValueAnimator valueAnimator2 = ir5Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                ir5Var.j.start();
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            ir5 ir5Var = this.a;
            ir5Var.c();
            ir5Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        ir5 ir5Var = this.a;
        if (d > 1.5d) {
            ir5Var.b(d);
        } else {
            ir5Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        ir5 ir5Var = this.a;
        if (ir5Var.e != z) {
            invalidate();
        }
        ir5Var.e = z;
    }
}
