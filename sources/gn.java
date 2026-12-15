// default package

import android.os.SystemClock;
import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gn {
    public View a;
    public final Runnable b;
    public float c;
    public float d;
    public boolean e;
    public short f;
    public long g;
    public final Interpolator h;
    public boolean i;
    public long j;
    public float k;

    /* JADX WARN: Type inference failed for: r4v1, types: [int, short] */
    public gn(float f, View view, long j, long j2, Interpolator interpolator) {
        this.f = (short) 0;
        this.g = 200L;
        f73 f73Var = f73.f;
        this.a = view;
        this.d = f;
        this.c = f;
        this.f = (int) j;
        this.g = j2;
        this.h = interpolator;
        this.e = false;
    }

    public final void a(boolean z) {
        e(true, z ? 1.0f : 0.0f);
    }

    public final float b() {
        if (this.i) {
            return m4f.a(((SystemClock.elapsedRealtime() - this.j) - this.f) / this.g, 0.0f, 1.0f);
        }
        return 0.0f;
    }

    public final float c() {
        if (this.i) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            float a = m4f.a(((elapsedRealtime - this.j) - this.f) / this.g, 0.0f, 1.0f);
            if (elapsedRealtime - this.j >= this.f) {
                float f = this.k;
                float f2 = this.d;
                Interpolator interpolator = this.h;
                if (interpolator == null) {
                    this.c = bm.U1(f, f2, a);
                } else {
                    this.c = bm.U1(f, f2, interpolator.getInterpolation(a));
                }
            }
            if (a >= 1.0f) {
                this.i = false;
            } else {
                View view = this.a;
                if (view != null) {
                    view.invalidate();
                }
                Runnable runnable = this.b;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
        return this.c;
    }

    public final float d(boolean z) {
        return e(false, z ? 1.0f : 0.0f);
    }

    public final float e(boolean z, float f) {
        if (z || this.g <= 0 || this.e) {
            this.d = f;
            this.c = f;
            this.i = false;
            this.e = false;
        } else if (Math.abs(this.d - f) > 1.0E-4f) {
            this.i = true;
            this.d = f;
            this.k = this.c;
            this.j = SystemClock.elapsedRealtime();
        }
        return c();
    }

    public final float f(boolean z, boolean z2) {
        return e(z2, z ? 1.0f : 0.0f);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public gn(long j, long j2, f73 f73Var) {
        this.f = (short) 0;
        this.g = 200L;
        f73 f73Var2 = f73.f;
        this.a = null;
        this.f = (int) j;
        this.g = j2;
        this.h = f73Var;
        this.e = true;
    }

    public gn(View view) {
        this.f = (short) 0;
        this.g = 200L;
        this.h = f73.f;
        this.a = view;
        this.e = true;
    }

    public gn(long j, View view, Interpolator interpolator) {
        this.f = (short) 0;
        this.g = 200L;
        f73 f73Var = f73.f;
        this.a = view;
        this.g = j;
        this.h = interpolator;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [int, short] */
    public gn(View view, long j, long j2, Interpolator interpolator) {
        this.f = (short) 0;
        this.g = 200L;
        f73 f73Var = f73.f;
        this.a = view;
        this.f = (int) j;
        this.g = j2;
        this.h = interpolator;
        this.e = true;
    }

    public gn(Runnable runnable) {
        this.f = (short) 0;
        this.g = 200L;
        this.h = f73.f;
        this.b = runnable;
        this.e = true;
    }

    public gn(Runnable runnable, long j, f73 f73Var) {
        this.f = (short) 0;
        this.g = 200L;
        f73 f73Var2 = f73.f;
        this.b = runnable;
        this.g = j;
        this.h = f73Var;
        this.e = true;
    }

    public gn(Runnable runnable, long j, f73 f73Var, int i) {
        this.f = (short) 0;
        this.g = 200L;
        f73 f73Var2 = f73.f;
        this.b = runnable;
        this.f = (short) 0;
        this.g = j;
        this.h = f73Var;
        this.e = true;
    }

    public gn(long j, Interpolator interpolator) {
        this.f = (short) 0;
        this.g = 200L;
        f73 f73Var = f73.f;
        this.a = null;
        this.g = j;
        this.h = interpolator;
        this.e = true;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [int, short] */
    public gn(float f, Runnable runnable, long j, long j2, f73 f73Var) {
        this.f = (short) 0;
        this.g = 200L;
        f73 f73Var2 = f73.f;
        this.b = runnable;
        this.d = f;
        this.c = f;
        this.f = (int) j;
        this.g = j2;
        this.h = f73Var;
        this.e = false;
    }
}
