// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class an {
    public final String a;
    public final Class b;
    public final int c;
    public final int d;
    public final int e;
    public final RectF f;
    public final boolean g;
    public final float h;
    public final float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public long n;
    public long o;
    public long p;
    public ym[] q;

    public an(String str, Class cls, int i, int i2, int i3, RectF rectF, boolean z) {
        this.a = str;
        this.b = cls;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = rectF;
        this.g = z;
        float f = 0.0f + rectF.left;
        this.h = f;
        float f2 = rectF.top;
        this.i = f2;
        this.j = f;
        this.k = f2;
        this.l = 1.0f;
        this.m = 1.0f;
    }

    public final boolean a(long j) {
        if (this.q != null) {
            return j < this.p;
        }
        long j2 = this.o;
        return j2 > 0 && j < this.n + j2;
    }

    public final float b(long j) {
        float f;
        float f2;
        if (this.q != null) {
            long j2 = this.p;
            long j3 = this.n;
            long j4 = j2 - j3;
            if (j4 <= 0) {
                return 1.0f;
            }
            if (j <= j3) {
                return 0.0f;
            }
            if (j >= j2) {
                return 1.0f;
            }
            f = j - j3;
            f2 = j4;
        } else {
            long j5 = this.o;
            if (j5 <= 0) {
                return 1.0f;
            }
            long j6 = this.n;
            if (j <= j6) {
                return 0.0f;
            }
            if (j >= j6 + j5) {
                return 1.0f;
            }
            f = j - j6;
            f2 = j5;
        }
        return f / f2;
    }
}
