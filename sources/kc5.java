// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class kc5 {
    public float A;
    public float B;
    public boolean f;
    public boolean g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public float l;
    public float m;
    public float n;
    public float o;
    public int p;
    public float q;
    public float s;
    public float t;
    public int u;
    public int v;
    public float w;
    public float x;
    public float y;
    public float z;
    public int r = -1;
    public final int[] a = new int[7];
    public final int[] b = new int[7];
    public final int[] c = new int[7];
    public final int[] d = new int[7];
    public final int[] e = new int[7];

    public static float g(float f, float f2, float f3) {
        return jo4.z(f2, f, f3, f);
    }

    public final float a(int i) {
        float f = this.B;
        return i == 0 ? (this.u * this.y) + f : f;
    }

    public final float b(float f, int i) {
        int i2;
        float f2 = this.m;
        if (i < 1) {
            i2 = 0;
        } else {
            i2 = ((((n(i) ? 1 : 0) + (((this.g ? 1 : 0) + this.h) + (this.f ? 1 : 0))) + i) - 1) / i;
        }
        float j = f2 - (((j(i) * i2) + this.e[i]) + this.j);
        if (f < j) {
            f = j;
        }
        float f3 = this.l;
        return f > f3 ? f3 : f;
    }

    public final int c(int i) {
        int i2 = this.r;
        return i == 0 ? i2 : i2 + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i, int i2) {
        int c = c(i);
        if (i2 != -2) {
            if (i2 != -1) {
                if (l(c, i2) < 0) {
                    return 0;
                }
                float f = this.z;
                if (i != 1) {
                    if (f <= 0.0f) {
                        return 0;
                    }
                    if (f < 1.0f) {
                        return 3;
                    }
                } else {
                    if (f >= 1.0f) {
                        return 0;
                    }
                    if (f > 0.0f) {
                        if (i2 == -2) {
                            return 2;
                        }
                        int l = l(c, i2);
                        int i3 = (l / c) + this.u;
                        int i4 = (l % c) + this.v;
                        int i5 = c + 1;
                        if (i4 < 0 || i4 >= i5 || i3 < 0) {
                            return 2;
                        }
                        if ((i3 * i5) + i4 >= (n(i5) ? 1 : 0) + (this.g ? 1 : 0) + this.h + (this.f ? 1 : 0)) {
                            return 2;
                        }
                    }
                }
            }
            if (!this.f) {
                return 0;
            }
        } else if (this.i <= 0) {
            return 0;
        }
        if (this.u == 0 && (i2 == -2 || this.v == 0)) {
            return i == 0 ? 1 : 0;
        }
        float f2 = this.z;
        if (i != 1) {
        }
    }

    public final float e() {
        int i = this.r;
        int[] iArr = this.c;
        return g(iArr[i], iArr[i + 1], this.z);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(float f, int[] iArr) {
        int i;
        int max;
        int floor;
        if (this.h > 0 && this.y > 0.0f) {
            int i2 = (this.g ? 1 : 0) + (this.f ? 1 : 0);
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i4 = TLObject.FLAG_31;
            for (0; i <= 1; i + 1) {
                float f2 = this.z;
                if (i == 0) {
                    i = f2 >= 1.0f ? i + 1 : 0;
                    int c = c(i);
                    float a = a(i);
                    max = Math.max(0, (int) Math.floor((0.0f - a) / this.y));
                    floor = (int) Math.floor((f - a) / this.y);
                    if (floor < max) {
                        i3 = Math.min(i3, Math.max(0, i(c, max * c) - i2));
                        i4 = Math.max(i4, Math.min(this.h - 1, i(c, ((floor + 1) * c) - 1) - i2));
                    }
                } else {
                    if (f2 <= 0.0f) {
                    }
                    int c2 = c(i);
                    float a2 = a(i);
                    max = Math.max(0, (int) Math.floor((0.0f - a2) / this.y));
                    floor = (int) Math.floor((f - a2) / this.y);
                    if (floor < max) {
                    }
                }
            }
            if (i4 >= i3) {
                iArr[0] = i3;
                iArr[1] = i4;
                return true;
            }
        }
        return false;
    }

    public final int h(float f) {
        float f2 = Float.MAX_VALUE;
        int i = 2;
        for (int i2 = 2; i2 <= 6; i2++) {
            float abs = Math.abs((float) Math.log(f / this.a[i2]));
            if (abs < f2) {
                i = i2;
                f2 = abs;
            }
        }
        return i;
    }

    public final int i(int i, int i2) {
        int max = Math.max(0, Math.min(((n(i) ? 1 : 0) + (((this.g ? 1 : 0) + this.h) + (this.f ? 1 : 0))) - 1, i2));
        if (!n(i)) {
            return max;
        }
        if (max == i) {
            return 0;
        }
        return max > i ? max - 1 : max;
    }

    public final float j(int i) {
        return this.a[i] + this.b[i];
    }

    public final boolean k(int i, int i2, float[] fArr) {
        int i3;
        int i4;
        if (i2 == -2) {
            if (this.i <= 0) {
                return false;
            }
            fArr[0] = e();
            fArr[1] = (((i == 0 ? this.u : 0) * this.y) + this.B) - this.i;
            return true;
        }
        int c = c(i);
        int l = l(c, i2);
        if (l < 0) {
            return false;
        }
        int i5 = l / c;
        int i6 = l % c;
        if (i == 0) {
            i3 = this.u;
            i4 = this.v;
        } else {
            i3 = 0;
            i4 = 0;
        }
        float f = this.A;
        float f2 = i6 + i4;
        float f3 = this.y;
        fArr[0] = (f2 * f3) + f;
        fArr[1] = ((i5 + i3) * f3) + this.B;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0019, code lost:
    
        if (r1 < r2.g) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int l(int i, int i2) {
        int i3;
        if (i2 == -1) {
            if (this.f) {
                return 0;
            }
        } else if (i2 >= 0) {
            if (i2 < this.h) {
                i3 = (this.g ? 1 : 0) + i2;
                if (i3 >= 0) {
                    int i4 = i3 + (this.f ? 1 : 0);
                    return (!n(i) || i4 < i) ? i4 : i4 + 1;
                }
            }
            i3 = -1;
            if (i3 >= 0) {
            }
        } else {
            if (i2 <= -3) {
                i3 = (-3) - i2;
            }
            i3 = -1;
            if (i3 >= 0) {
            }
        }
        return -1;
    }

    public final void m(float f) {
        float f2;
        int[] iArr;
        float f3;
        int i;
        int i2;
        int i3;
        float b;
        float f4;
        int[] iArr2 = this.a;
        int i4 = 6;
        float max = Math.max(iArr2[6], Math.min(iArr2[2], f));
        this.w = max;
        while (true) {
            int i5 = this.r;
            int[] iArr3 = this.c;
            if (i5 < 0) {
                int i6 = this.p;
                int i7 = (max > ((float) iArr2[i6]) || i6 == i4) ? i6 - 1 : i6;
                this.r = i7;
                int i8 = i7 + 1;
                int i9 = i6 == i7 ? i8 : i7;
                this.v = this.f ? 0 : Math.round(Math.max(0.0f, Math.min(1.0f, (this.n - iArr3[i7]) / Math.max(1, this.d[i7]))));
                if (this.k) {
                    this.u = 0;
                    b = this.q;
                    f2 = max;
                    iArr = iArr3;
                } else {
                    float j = j(this.p);
                    float B = zu2.B(this.o, this.q, j, 0.0f);
                    iArr = iArr3;
                    int floor = (int) Math.floor(B);
                    int i10 = this.p;
                    float f5 = (this.n - iArr[i10]) / j;
                    f2 = max;
                    int max2 = Math.max(0, Math.min(i10 - 1, (int) Math.floor(f5)));
                    int i11 = this.p;
                    int i12 = i(i11, (floor * i11) + max2);
                    if (n(i9) && i12 >= i9) {
                        i12++;
                    }
                    int i13 = i12 / i9;
                    if (this.p == i7) {
                        i3 = i13;
                        i2 = floor;
                    } else {
                        i2 = i13;
                        i3 = floor;
                    }
                    this.u = i3 - i2;
                    float j2 = this.o - (j(i9) * ((B - floor) + i13));
                    b = b(j2, i9);
                    if (b != j2) {
                        int i14 = this.p;
                        float f6 = this.q;
                        if (i14 == i7) {
                            f4 = f6;
                            f6 = b;
                        } else {
                            f4 = b;
                        }
                        this.u = Math.round(((f4 - f6) * 2.0f) / (j(i8) + j(i7)));
                    }
                }
                if (this.p == i7) {
                    this.s = this.q;
                    this.t = b;
                } else {
                    this.s = b;
                    this.t = this.q;
                }
            } else {
                f2 = max;
                iArr = iArr3;
            }
            int i15 = this.r;
            f3 = iArr2[i15];
            if (f2 <= f3 || i15 <= 2) {
                int i16 = i15 + 1;
                i = iArr2[i16];
                if (f2 >= i || i16 >= 6) {
                    break;
                }
                this.p = i16;
                this.q = this.t;
                this.r = -1;
                i4 = 6;
                max = f2;
            } else {
                this.p = i15;
                this.q = this.s;
                this.r = -1;
                max = f2;
                i4 = 6;
            }
        }
        float f7 = i;
        float max3 = f3 > f7 ? Math.max(0.0f, Math.min(1.0f, (f3 - f2) / (f3 - f7))) : 0.0f;
        this.z = max3;
        int i17 = this.r;
        int[] iArr4 = this.b;
        float g = g(iArr4[i17], iArr4[i17 + 1], max3);
        this.x = g;
        this.y = f2 + g;
        this.A = g(iArr[r1] - (j(this.r) * this.v), iArr[this.r + 1], this.z);
        this.B = g(this.s - (j(this.r) * this.u), this.t, this.z);
    }

    public final boolean n(int i) {
        if (this.f) {
            return ((this.g ? 1 : 0) + this.h) + 1 > i;
        }
        return false;
    }
}
