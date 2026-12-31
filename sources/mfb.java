// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mfb {
    public final short a;
    public float b;
    public float c;
    public long d;

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public mfb(long j) {
        this.a = (int) j;
    }

    public final float a() {
        if (this.d == 0) {
            return this.c;
        }
        float uptimeMillis = (SystemClock.uptimeMillis() - this.d) / this.a;
        if (uptimeMillis >= 1.0f) {
            this.d = 0L;
            return this.c;
        }
        float f = this.b;
        return (t43.h.getInterpolation(uptimeMillis) * (this.c - f)) + f;
    }

    public final boolean b() {
        return this.d != 0 && SystemClock.uptimeMillis() < this.d + ((long) this.a);
    }

    public final void c(boolean z, float f) {
        if (f == this.c && (z || this.d == 0)) {
            return;
        }
        if (!z || Math.abs(f - a()) <= 0.001f) {
            this.d = 0L;
        } else {
            this.b = a();
            this.d = SystemClock.uptimeMillis();
        }
        this.c = f;
    }

    public mfb() {
        this(320L);
    }
}
