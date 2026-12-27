// default package

import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qud {
    public final View a;
    public final tjd b;
    public final go c;
    public boolean d;
    public float f;
    public float g;
    public float h;
    public float i;
    public boolean j;
    public long k;
    public boolean m;
    public long n;
    public boolean o;
    public boolean p;
    public float e = 1.0f;
    public float l = Float.NaN;
    public float q = Float.NaN;
    public final e2b r = new e2b((Object) this, (byte) 9);

    public qud(View view, tjd tjdVar) {
        this.a = view;
        this.b = tjdVar;
        this.c = new go(view, 0L, 320L, c93.h);
    }

    public static void c() {
        if (wp7.g1().getBoolean("timelinePrecisionTipShown", false)) {
            return;
        }
        wp7.g1().edit().putBoolean("timelinePrecisionTipShown", true).apply();
    }

    public final float a() {
        return ((this.e - 1.0f) * this.c.c) + 1.0f;
    }

    public final void b(float f) {
        if (!this.d || this.i <= 0.0f) {
            return;
        }
        float min = Math.min(an.M(14.0f) / this.i, 0.25f);
        float f2 = 1.0f - min;
        if (!Float.isNaN(this.q)) {
            float f3 = (this.e * f) + this.q;
            float min2 = Math.min(an.M(40.0f), this.i / 4.0f);
            float f4 = this.i;
            float f5 = min2 / f4;
            float f6 = 1.0f / f4;
            float f7 = this.f;
            float f8 = this.q;
            if (f7 < f8) {
                min = Math.max(min, Math.min(f3, 1.0f - f5) - f6);
            } else if (f7 > f8) {
                f2 = Math.min(f2, Math.max(f3, f5) + f6);
            }
        }
        float f9 = this.e;
        float f10 = f * f9;
        float f11 = this.f;
        float f12 = f10 + f11;
        if (f12 < min) {
            f11 = min - f10;
        } else if (f12 > f2) {
            f11 = f2 - f10;
        }
        float i = Utilities.i(f11, 0.0f, 1.0f - f9);
        if (i != this.f) {
            this.f = i;
            this.a.invalidate();
        }
    }

    public final void d(long j, boolean z) {
        if (this.d) {
            if (!this.o) {
                this.o = true;
                this.n = j;
            } else if (j != this.n) {
                this.p = false;
                this.n = j;
            } else {
                if (!z || this.p) {
                    return;
                }
                this.p = true;
                an.b4(this.a);
            }
        }
    }

    public final float e() {
        if (this.i > 0.0f && this.m) {
            float min = Math.min(an.M(40.0f), this.i / 4.0f);
            float f = this.g;
            float f2 = this.h;
            float f3 = f2 + min;
            if (f < f3) {
                return -Utilities.i((f3 - f) / min, 1.0f, 0.0f);
            }
            float f4 = (f2 + this.i) - min;
            if (f > f4) {
                return Utilities.i((f - f4) / min, 1.0f, 0.0f);
            }
        }
        return 0.0f;
    }

    public final void f(float f, float f2, float f3) {
        this.g = f;
        this.h = f2;
        this.i = f3;
        if (this.d && !this.m) {
            if (Float.isNaN(this.l)) {
                this.l = f;
            } else if (Math.abs(f - this.l) > an.e) {
                this.m = true;
            }
        }
        boolean z = this.d;
        e2b e2bVar = this.r;
        View view = this.a;
        if (!z || e() == 0.0f) {
            if (this.j) {
                this.j = false;
                view.removeCallbacks(e2bVar);
                return;
            }
            return;
        }
        if (this.j) {
            return;
        }
        this.j = true;
        this.k = SystemClock.uptimeMillis();
        view.postOnAnimation(e2bVar);
    }

    public final void g(float f, float f2) {
        View view = this.a;
        if (f2 <= 1.0f) {
            return;
        }
        this.e = f2;
        float f3 = 1.0f - f2;
        this.f = Utilities.i(f * f3, 0.0f, f3);
        this.d = true;
        this.l = Float.NaN;
        this.m = false;
        this.o = false;
        this.p = false;
        c();
        try {
            view.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        view.invalidate();
    }
}
