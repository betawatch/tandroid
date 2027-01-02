// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dab {
    public final short a;
    public float b;
    public float c;
    public long d;

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public dab(long j) {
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
        return (q33.h.getInterpolation(uptimeMillis) * (this.c - f)) + f;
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

    public dab() {
        this(320L);
    }
}
