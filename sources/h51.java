// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class h51 {
    public View a;
    public final float b;
    public final float c;
    public final float d;
    public byte e;
    public Runnable f;
    public ValueAnimator g;
    public final float h;
    public boolean i;
    public float j;

    public h51(l18 l18Var) {
        this.e = (byte) 0;
        this.h = 1.0f;
        this.a = l18Var;
        this.b = 1.5f;
        this.c = 1.0f;
        this.d = 2.0f;
    }

    public final float a(float f) {
        return nf4.A(1.0f, this.j, f, 1.0f - f) * this.h;
    }

    public void b() {
        View view = this.a;
        if (view != null) {
            view.invalidate();
        }
        Runnable runnable = this.f;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void c(boolean z) {
        if (this.i != z) {
            this.i = z;
            ValueAnimator valueAnimator = this.g;
            this.g = null;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.j, z ? 1.0f : 0.0f);
            this.g = ofFloat;
            ofFloat.addUpdateListener(new g0(this, (byte) 23));
            this.g.addListener(new y7((byte) 9, (Object) this, z));
            boolean z2 = this.i;
            ValueAnimator valueAnimator2 = this.g;
            if (z2) {
                valueAnimator2.setInterpolator(q53.f);
                this.g.setDuration((long) (this.b * 60.0f));
                this.g.setStartDelay(0L);
            } else {
                valueAnimator2.setInterpolator(new OvershootInterpolator(this.d));
                this.g.setDuration((long) (this.c * 350.0f));
                this.g.setStartDelay(this.e);
            }
            this.g.start();
        }
    }

    public h51(View view, float f, float f2) {
        this.e = (byte) 0;
        this.h = 1.0f;
        this.a = view;
        this.c = f;
        this.b = f;
        this.d = f2;
    }

    public h51(View view) {
        this(view, 1.0f, 5.0f);
    }
}
