// default package

import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ag4 {
    public final byte a;
    public final zf4 b;
    public Interpolator c;
    public long d;
    public byte e;
    public float f;
    public float g;
    public boolean h;
    public ValueAnimator i;

    /* JADX WARN: Multi-variable type inference failed */
    public ag4(int i, zf4 zf4Var, Interpolator interpolator, long j, float f) {
        this.a = i;
        this.b = zf4Var;
        this.c = interpolator;
        this.d = j;
        this.f = f;
    }

    public final void a(float f) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            we5.i();
            return;
        }
        if (this.h) {
            b();
        }
        float f2 = this.f;
        byte b = this.a;
        zf4 zf4Var = this.b;
        if (f2 == f) {
            zf4Var.e0(f2, b);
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
            zf4Var.e0(f, b);
            return;
        }
        this.g = f;
        DecelerateInterpolator decelerateInterpolator = up.a;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.i = ofFloat;
        ofFloat.setDuration(j);
        this.i.setInterpolator(this.c);
        this.i.addUpdateListener(new c12(this, f2, f3, (byte) 3));
        this.i.addListener(new yf4(this, f2, f3, b2));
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
            we5.i();
        }
        return false;
    }

    public final void c(float f) {
        boolean b = b();
        if (d(f, 1.0f) || b) {
            this.b.e0(f, this.a);
        }
    }

    public final boolean d(float f, float f2) {
        if (this.f == f) {
            return false;
        }
        this.f = f;
        this.b.P(this.a, f, f2, this);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ag4(int i, zf4 zf4Var, Interpolator interpolator, long j) {
        this.a = i;
        this.b = zf4Var;
        this.c = interpolator;
        this.d = j;
    }
}
