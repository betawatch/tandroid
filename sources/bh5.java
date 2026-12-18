// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class bh5 {
    public int A;
    public float B;
    public float C;
    public float D;
    public float E;
    public float F;
    public float G;
    public float H;
    public float I;
    public final int a;
    public final int b;
    public final int[] c;
    public final int[] d;
    public final int[] e;
    public final int[] f;
    public final int[] g;
    public final int[] h;
    public final int[] i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public boolean o;
    public float p;
    public float q;
    public float r;
    public float s;
    public int t;
    public float u;
    public int v = -1;
    public int w = -1;
    public float x;
    public float y;
    public int z;

    public bh5(int[] iArr) {
        if (iArr.length < 2) {
            nn6.k("two counts at least");
            throw null;
        }
        for (int i = 1; i < iArr.length; i++) {
            int i2 = iArr[i];
            int i3 = iArr[i - 1];
            if (i2 <= i3 || i3 < 1) {
                nn6.k("counts ascend from 1");
                throw null;
            }
        }
        this.c = (int[]) iArr.clone();
        this.a = iArr[0];
        int i4 = iArr[iArr.length - 1];
        this.b = i4;
        int i5 = i4 + 1;
        this.d = new int[i5];
        this.e = new int[i5];
        this.f = new int[i5];
        this.g = new int[i5];
        this.h = new int[i5];
        this.i = new int[i5];
    }

    public static float i(float f, float f2, float f3) {
        return nk4.z(f2, f, f3, f);
    }

    public final float a(int i) {
        float f = this.I;
        return i == 0 ? (this.z * this.F) + f : f;
    }

    public final float b(float f, int i) {
        int i2;
        float f2 = this.q;
        if (i < 1) {
            i2 = 0;
        } else {
            i2 = ((((q(i) ? 1 : 0) + (((this.k ? 1 : 0) + this.l) + (this.j ? 1 : 0))) + i) - 1) / i;
        }
        float n = f2 - (((n(i) * i2) + this.i[i]) + this.n);
        if (f < n) {
            f = n;
        }
        float f3 = this.p;
        return f > f3 ? f3 : f;
    }

    public final int c(int i) {
        return i == 0 ? this.v : this.w;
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
                if (m(c, i2) < 0) {
                    return 0;
                }
                float f = this.G;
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
                        int m = m(c, i2);
                        int i3 = (m / c) + this.z;
                        int i4 = (m % c) + this.A;
                        int i5 = this.w;
                        if (i4 < 0 || i4 >= i5 || i3 < 0) {
                            return 2;
                        }
                        if ((i3 * i5) + i4 >= (q(i5) ? 1 : 0) + (this.k ? 1 : 0) + this.l + (this.j ? 1 : 0)) {
                            return 2;
                        }
                    }
                }
            }
            if (!this.j) {
                return 0;
            }
        } else if (this.m <= 0) {
            return 0;
        }
        if (this.z == 0 && (i2 == -2 || this.A == 0)) {
            return i == 0 ? 1 : 0;
        }
        float f2 = this.G;
        if (i != 1) {
        }
    }

    public final void e(int i, float[] fArr) {
        float f = ((i == 0 ? this.A : 0) * this.E) + this.H;
        fArr[0] = f;
        fArr[1] = ((i == 0 ? this.z : 0) * this.F) + this.I;
        fArr[2] = ((c(i) * this.E) + f) - this.D;
    }

    public final float f() {
        int i = this.v;
        int[] iArr = this.g;
        return i(iArr[i], iArr[this.w], this.G);
    }

    public final int g(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = this.c;
            if (i2 >= iArr.length) {
                return -1;
            }
            if (iArr[i2] == i) {
                return i2;
            }
            i2++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(float f, int[] iArr) {
        int i;
        int max;
        int floor;
        if (this.l > 0 && this.F > 0.0f) {
            int i2 = (this.k ? 1 : 0) + (this.j ? 1 : 0);
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i4 = TLObject.FLAG_31;
            for (0; i <= 1; i + 1) {
                float f2 = this.G;
                if (i == 0) {
                    i = f2 >= 1.0f ? i + 1 : 0;
                    int c = c(i);
                    float a = a(i);
                    max = Math.max(0, (int) Math.floor((0.0f - a) / this.F));
                    floor = (int) Math.floor((f - a) / this.F);
                    if (floor < max) {
                        i3 = Math.min(i3, Math.max(0, k(c, max * c) - i2));
                        i4 = Math.max(i4, Math.min(this.l - 1, k(c, ((floor + 1) * c) - 1) - i2));
                    }
                } else {
                    if (f2 <= 0.0f) {
                    }
                    int c2 = c(i);
                    float a2 = a(i);
                    max = Math.max(0, (int) Math.floor((0.0f - a2) / this.F));
                    floor = (int) Math.floor((f - a2) / this.F);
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

    public final int j(float f) {
        int[] iArr = this.c;
        int i = this.a;
        float f2 = Float.MAX_VALUE;
        for (int i2 : iArr) {
            float abs = Math.abs((float) Math.log(f / this.d[i2]));
            if (abs < f2) {
                i = i2;
                f2 = abs;
            }
        }
        return i;
    }

    public final int k(int i, int i2) {
        int max = Math.max(0, Math.min(((q(i) ? 1 : 0) + (((this.k ? 1 : 0) + this.l) + (this.j ? 1 : 0))) - 1, i2));
        if (!q(i)) {
            return max;
        }
        if (max == i) {
            return 0;
        }
        return max > i ? max - 1 : max;
    }

    public final boolean l(int i, int i2, float[] fArr) {
        int i3;
        int i4;
        if (i2 == -2) {
            if (this.m <= 0) {
                return false;
            }
            fArr[0] = f();
            fArr[1] = (((i == 0 ? this.z : 0) * this.F) + this.I) - this.m;
            return true;
        }
        int c = c(i);
        int m = m(c, i2);
        if (m < 0) {
            return false;
        }
        int i5 = m / c;
        int i6 = m % c;
        if (i == 0) {
            i3 = this.z;
            i4 = this.A;
        } else {
            i3 = 0;
            i4 = 0;
        }
        fArr[0] = ((i6 + i4) * this.E) + this.H;
        fArr[1] = ((i5 + i3) * this.F) + this.I;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0019, code lost:
    
        if (r1 < r2.k) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m(int i, int i2) {
        int i3;
        if (i2 == -1) {
            if (this.j) {
                return 0;
            }
        } else if (i2 >= 0) {
            if (i2 < this.l) {
                i3 = (this.k ? 1 : 0) + i2;
                if (i3 >= 0) {
                    int i4 = i3 + (this.j ? 1 : 0);
                    return (!q(i) || i4 < i) ? i4 : i4 + 1;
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

    public final float n(int i) {
        return this.e[i] + this.f[i];
    }

    public final void o(float f) {
        int[] iArr;
        int[] iArr2;
        float f2;
        float f3;
        int g;
        int i;
        int i2;
        float f4;
        float f5;
        int i3;
        int[] iArr3 = this.d;
        int i4 = this.b;
        float f6 = iArr3[i4];
        int i5 = this.a;
        float max = Math.max(f6, Math.min(iArr3[i5], f));
        this.B = max;
        while (true) {
            int i6 = this.v;
            int[] iArr4 = this.f;
            iArr = this.g;
            if (i6 < 0) {
                int i7 = this.t;
                float f7 = iArr3[i7];
                int[] iArr5 = this.c;
                if ((max > f7 || i7 == i4) && (g = g(i7)) > 0) {
                    i7 = iArr5[g - 1];
                }
                this.v = i7;
                int g2 = g(i7);
                int i8 = (g2 < 0 || (i3 = g2 + 1) >= iArr5.length) ? i7 : iArr5[i3];
                this.w = i8;
                int i9 = this.t == i7 ? i8 : i7;
                this.A = this.j ? 0 : Math.round(ny6.x(this.r - iArr[i7], Math.max(1, this.h[i7]), 1.0f, 0.0f) * (i8 - i7));
                if (this.o) {
                    this.z = 0;
                    f4 = this.u;
                    iArr2 = iArr4;
                } else {
                    float max2 = Math.max(0.0f, (this.s - this.u) / n(this.t));
                    int floor = (int) Math.floor(max2);
                    iArr2 = iArr4;
                    int max3 = Math.max(0, Math.min(this.t - 1, (int) Math.floor((this.r - iArr[r15]) / (iArr3[r15] + iArr4[r15]))));
                    int i10 = this.t;
                    int k = k(i10, (floor * i10) + max3);
                    if (q(i9) && k >= i9) {
                        k++;
                    }
                    int i11 = k / i9;
                    if (this.t == i7) {
                        i2 = i11;
                        i = floor;
                    } else {
                        i = i11;
                        i2 = floor;
                    }
                    this.z = i2 - i;
                    float n = this.s - (n(i9) * ((max2 - floor) + i11));
                    float b = b(n, i9);
                    if (b != n) {
                        int i12 = this.t;
                        float f8 = this.u;
                        if (i12 == i7) {
                            f5 = f8;
                            f8 = b;
                        } else {
                            f5 = b;
                        }
                        this.z = Math.round(((f5 - f8) * 2.0f) / (n(i8) + n(i7)));
                    }
                    f4 = b;
                }
                if (this.t == i7) {
                    this.x = this.u;
                    this.y = f4;
                } else {
                    this.x = f4;
                    this.y = this.u;
                }
            } else {
                iArr2 = iArr4;
            }
            int i13 = this.v;
            f2 = iArr3[i13];
            if (max <= f2 || i13 <= i5) {
                int i14 = this.w;
                f3 = iArr3[i14];
                if (max >= f3 || i14 >= i4) {
                    break;
                }
                this.t = i14;
                this.u = this.y;
                this.v = -1;
            } else {
                this.t = i13;
                this.u = this.x;
                this.v = -1;
            }
        }
        float max4 = f2 > f3 ? Math.max(0.0f, Math.min(1.0f, (f2 - max) / (f2 - f3))) : 0.0f;
        this.G = max4;
        this.D = i(iArr2[this.v], iArr2[this.w], max4);
        int i15 = this.v;
        int[] iArr6 = this.e;
        float i16 = i(iArr6[i15], iArr6[this.w], this.G);
        this.C = i16;
        float f9 = this.D;
        this.E = max + f9;
        this.F = i16 + f9;
        int i17 = this.v;
        this.H = i(iArr[i17] - ((iArr3[i17] + iArr2[i17]) * this.A), iArr[this.w], this.G);
        this.I = i(this.x - (n(this.v) * this.z), this.y, this.G);
    }

    public final void p(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.d[i] = i2;
        this.e[i] = i3;
        this.f[i] = i4;
        this.g[i] = i5;
        this.h[i] = i6;
        this.i[i] = i7;
    }

    public final boolean q(int i) {
        if (this.j) {
            return ((this.k ? 1 : 0) + this.l) + 1 > i;
        }
        return false;
    }
}
