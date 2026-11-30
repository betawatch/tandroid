// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class e94 {
    public final byte a;
    public final d94 b;
    public Interpolator c;
    public long d;
    public byte e;
    public float f;
    public float g;
    public boolean h;
    public ValueAnimator i;

    /* JADX WARN: Multi-variable type inference failed */
    public e94(int i, d94 d94Var, Interpolator interpolator, long j, float f) {
        this.a = i;
        this.b = d94Var;
        this.c = interpolator;
        this.d = j;
        this.f = f;
    }

    public final void a(float f) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            d85.g();
            return;
        }
        if (this.h) {
            b();
        }
        float f2 = this.f;
        byte b = this.a;
        d94 d94Var = this.b;
        if (f2 == f) {
            d94Var.X(f2, b);
            return;
        }
        if (!this.h) {
            this.h = true;
        }
        float f3 = f - f2;
        long j = this.d;
        if (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled()) {
            j = 0;
        }
        byte b2 = 0;
        if (j <= 0) {
            d(f, 1.0f);
            if (this.h) {
                this.h = false;
            }
            d94Var.X(f, b);
            return;
        }
        this.g = f;
        DecelerateInterpolator decelerateInterpolator = un.a;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.i = ofFloat;
        ofFloat.setDuration(j);
        this.i.setInterpolator(this.c);
        this.i.addUpdateListener(new jy1(this, f2, f3, (byte) 3));
        this.i.addListener(new c94(this, f2, f3, b2));
        long j2 = this.e;
        if (j2 != 0) {
            this.i.setStartDelay(j2);
        }
        try {
            this.i.start();
        } catch (Throwable th) {
            Log.e("tgx", "Cannot start animation", th);
            c(f);
        }
    }

    public final boolean b() {
        if (this.h) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                if (this.h) {
                    this.h = false;
                }
                ValueAnimator valueAnimator = this.i;
                if (valueAnimator == null) {
                    return true;
                }
                valueAnimator.cancel();
                this.i = null;
                return true;
            }
            d85.g();
        }
        return false;
    }

    public final void c(float f) {
        boolean b = b();
        if (d(f, 1.0f) || b) {
            this.b.X(f, this.a);
        }
    }

    public final boolean d(float f, float f2) {
        if (this.f == f) {
            return false;
        }
        this.f = f;
        this.b.B(this.a, f, f2, this);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e94(int i, d94 d94Var, Interpolator interpolator, long j) {
        this.a = i;
        this.b = d94Var;
        this.c = interpolator;
        this.d = j;
    }
}
