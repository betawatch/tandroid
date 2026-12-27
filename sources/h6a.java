// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class h6a {
    public final int a;
    public final int b;
    public final int c;
    public final fi0[] d;
    public final long e;
    public final float f;
    public float g;
    public final float[] h = new float[1];

    /* JADX WARN: Removed duplicated region for block: B:48:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0245  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h6a(int i, int i2, int i3, ArrayList arrayList) {
        float f;
        float f2;
        float f3;
        float f4;
        char c;
        int i4;
        int i5;
        float f5;
        long j;
        long j2;
        long j3;
        int i6;
        float min;
        float[] fArr;
        fi0[] fi0VarArr = new fi0[7];
        this.d = fi0VarArr;
        this.a = i;
        this.b = i2;
        this.c = i3 > 0 ? i3 : 30;
        float[] fArr2 = new float[4];
        fArr2[0] = 1.0f;
        if (i <= 0 || i2 <= 0) {
            f = 1.0f;
            f2 = 1.0f;
            f3 = 0.0f;
            f4 = 0.0f;
        } else {
            float min2 = Math.min(i, i2);
            float f6 = i;
            f4 = ((f6 - min2) / 2.0f) / f6;
            float f7 = i2;
            f3 = ((f7 - min2) / 2.0f) / f7;
            f = 1.0f - f4;
            f2 = 1.0f - f3;
        }
        fi0VarArr[0] = new fi0(false, fArr2);
        int i7 = 2;
        int i8 = 3;
        fi0VarArr[1] = new fi0(false, new float[]{f4, f3, f, f2});
        fi0VarArr[2] = new fi0(false, new float[4]);
        fi0VarArr[3] = new fi0(false, new float[1]);
        fi0VarArr[4] = new fi0(true, new float[1]);
        char c2 = 5;
        fi0VarArr[5] = new fi0(false, new float[1]);
        char c3 = 6;
        fi0VarArr[6] = new fi0(false, new float[]{h4h.b(0.44f, 0), h4h.c(0.44f, 0)});
        yec[] yecVarArr = new yec[arrayList.size()];
        int size = arrayList.size();
        int i9 = 0;
        int i10 = 0;
        while (true) {
            c = c3;
            if (i10 >= size) {
                break;
            }
            Object obj = arrayList.get(i10);
            i10++;
            yec yecVar = (yec) obj;
            int i11 = i8;
            if (yecVar != null && yecVar.data != null) {
                yecVarArr[i9] = yecVar;
                i9++;
            }
            c3 = c;
            i8 = i11;
        }
        int i12 = i8;
        Arrays.sort(yecVarArr, 0, i9, new ev7((byte) 24));
        float[] fArr3 = new float[4];
        int i13 = 0;
        float f8 = 1.0f;
        long j4 = 0;
        int i14 = 0;
        long j5 = 0;
        while (i14 < i9) {
            yec yecVar2 = yecVarArr[i14];
            char c4 = c2;
            int i15 = i13;
            long j6 = j4;
            long min3 = (Math.min(Math.max(j4, yecVar2.pts), 9223372036854775L) * 1000) / this.c;
            long j7 = yecVar2.instant ? j6 : 300L;
            zec zecVar = yecVar2.data;
            float[] fArr4 = this.h;
            fi0[] fi0VarArr2 = this.d;
            float f9 = f8;
            int i16 = i7;
            if (zecVar instanceof efc) {
                efc efcVar = (efc) zecVar;
                if (h(efcVar.primary, fArr3)) {
                    g(fArr3);
                    fi0VarArr2[1].a(min3, j7, fArr3);
                    i4 = i16;
                    i5 = i9;
                    f5 = f9;
                    long j8 = j7;
                    fi0VarArr2[i12].e(min3, fArr4);
                    int i17 = fArr4[i15] > 0.0f ? 1 : i15;
                    if (h(efcVar.secondary, fArr3)) {
                        g(fArr3);
                        fArr = fArr3;
                        min3 = min3;
                        fi0VarArr2[i4].a(min3, i17 != 0 ? j8 : j6, fArr);
                        fArr[i15] = f5;
                    } else {
                        fArr = fArr3;
                        min3 = min3;
                        fArr[i15] = 0.0f;
                    }
                    fi0VarArr2[i12].a(min3, j8, fArr);
                    j3 = j8;
                    fArr3 = fArr;
                    i16 = i4;
                    j5 = Math.max(j5, min3 + (j3 > j6 ? Math.max(j3, 460L) : j6));
                } else {
                    i5 = i9;
                    f5 = f9;
                    j2 = j5;
                    j5 = j2;
                }
            } else {
                float[] fArr5 = fArr3;
                i4 = i16;
                i5 = i9;
                f5 = f9;
                long j9 = j7;
                if (zecVar instanceof afc) {
                    afc afcVar = (afc) zecVar;
                    fArr5[i15] = afcVar.swapped ? f5 : 0.0f;
                    fi0VarArr2[4].a(min3, j9 > j6 ? 460L : j6, fArr5);
                    fArr5[i15] = afcVar.pip ? f5 : 0.0f;
                    j = j9;
                    fi0VarArr2[c4].a(min3, j, fArr5);
                    fArr3 = fArr5;
                } else {
                    fArr3 = fArr5;
                    j = j9;
                    if (zecVar instanceof dfc) {
                        xec xecVar = ((dfc) zecVar).shape;
                        int i18 = xecVar == xec.a ? i15 : xecVar == xec.b ? 1 : xecVar == xec.c ? i4 : xecVar == xec.d ? i12 : -1;
                        if (i18 >= 0) {
                            float[] fArr6 = new float[4];
                            fArr6[i18] = f5;
                            fi0VarArr2[i15].a(min3, j, fArr6);
                        }
                    } else {
                        if (zecVar instanceof cfc) {
                            cfc cfcVar = (cfc) zecVar;
                            fi0VarArr2[4].d(fArr4);
                            if (fArr4[i15] > 0.5f) {
                                fi0VarArr2[i12].d(fArr4);
                                if (fArr4[i15] > 0.0f) {
                                    i6 = i4;
                                    fi0VarArr2[i6].d(fArr3);
                                    min = Math.min((fArr3[i4] - fArr3[i15]) * this.a, (fArr3[i12] - fArr3[1]) * this.b);
                                    if (min > 0.0f) {
                                        float f10 = (cfcVar.x / 10.0f) / min;
                                        float f11 = (cfcVar.y / 10.0f) / min;
                                        float[] fArr7 = new float[i4];
                                        fArr7[i15] = f10;
                                        fArr7[1] = f11;
                                        fi0VarArr2[c].a(min3, j, fArr7);
                                        j3 = j;
                                        i16 = 2;
                                    }
                                }
                            }
                            i6 = 1;
                            fi0VarArr2[i6].d(fArr3);
                            min = Math.min((fArr3[i4] - fArr3[i15]) * this.a, (fArr3[i12] - fArr3[1]) * this.b);
                            if (min > 0.0f) {
                            }
                        } else if (zecVar instanceof bfc) {
                            bfc bfcVar = (bfc) zecVar;
                            fi0 fi0Var = fi0VarArr2[c];
                            boolean z = bfcVar.left;
                            boolean z2 = bfcVar.bottom;
                            int i19 = z ? z2 ? 2 : i12 : z2 ? 1 : i15;
                            float b = h4h.b(0.44f, i19);
                            float c5 = h4h.c(0.44f, i19);
                            i16 = 2;
                            float[] fArr8 = new float[2];
                            fArr8[i15] = b;
                            fArr8[1] = c5;
                            fi0Var.a(min3, j, fArr8);
                            j3 = j;
                        } else {
                            j2 = j5;
                            i16 = 2;
                            j5 = j2;
                        }
                        j5 = Math.max(j5, min3 + (j3 > j6 ? Math.max(j3, 460L) : j6));
                    }
                    j2 = j5;
                    i16 = i4;
                    j5 = j2;
                }
                j3 = j;
                i16 = i4;
                j5 = Math.max(j5, min3 + (j3 > j6 ? Math.max(j3, 460L) : j6));
            }
            i14++;
            i13 = i15;
            i9 = i5;
            i7 = i16;
            c2 = c4;
            f8 = f5;
            j4 = j6;
        }
        float f12 = f8;
        this.e = j5;
        int min4 = Math.min(i, i2);
        float f13 = this.g;
        this.f = (f13 <= 0.0f || min4 <= 0) ? f12 : Math.min(f12, f13 / min4);
    }

    public static float a(float f, float f2, float f3) {
        float f4 = 1.0f - f;
        float f5 = 3.0f * f4;
        return w50.y(f, f, f, (f5 * f * f * f3) + uwb.C(f5, f4, f, f2));
    }

    public static float b(float f) {
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    public static h6a c(vec vecVar, int i, int i2, int i3) {
        ArrayList<yec> arrayList;
        if (vecVar == null || (arrayList = vecVar.events) == null || arrayList.isEmpty() || vecVar.events.size() > 1024) {
            return null;
        }
        return new h6a(i, i2, i3, vecVar.events);
    }

    public static float d(float f, float f2, float f3, float f4) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        float f5 = f;
        for (int i = 0; i < 8; i++) {
            float a = a(f5, f2, f4) - f;
            float f6 = 1.0f - f5;
            float f7 = 3.0f * f5 * f5;
            float z = jl4.z(1.0f, f4, f7, jl4.z(f4, f2, f6 * 6.0f * f5, uwb.C(f6, 3.0f, f6, f2)));
            if (Math.abs(a) < 1.0E-5f || z == 0.0f) {
                break;
            }
            f5 = Math.max(0.0f, Math.min(1.0f, f5 - (a / z)));
        }
        return a(f5, f3, 1.0f);
    }

    public static void f(c6a c6aVar, float[] fArr) {
        c6aVar.f = 0.5f;
        c6aVar.e = 0.5f;
        c6aVar.g = 1.0f;
        c6aVar.d(1.0f, fArr);
        c6aVar.i = 0.0f;
    }

    public static void i(c6a c6aVar, float[] fArr, float[] fArr2, float f) {
        c6aVar.e = fArr[0];
        c6aVar.f = fArr[1];
        c6aVar.g = fArr[2] * 2.0f;
        c6aVar.d(f, fArr2);
        c6aVar.i = 1.0f - f;
    }

    public final void e(long j, d6a d6aVar) {
        float[] fArr = d6aVar.a;
        float[] fArr2 = d6aVar.f;
        float[] fArr3 = d6aVar.g;
        float[] fArr4 = d6aVar.h;
        float[] fArr5 = d6aVar.i;
        float[] fArr6 = d6aVar.j;
        fi0[] fi0VarArr = this.d;
        fi0VarArr[0].e(j, fArr);
        fi0VarArr[1].e(j, fArr2);
        fi0VarArr[2].e(j, fArr3);
        fi0VarArr[3].e(j, fArr4);
        float f = fArr4[0];
        fi0VarArr[4].e(j, fArr4);
        float f2 = fArr4[0];
        fi0VarArr[5].e(j, fArr4);
        float f3 = fArr4[0];
        fi0VarArr[6].e(j, fArr5);
        c6a[] c6aVarArr = d6aVar.b;
        c6a c6aVar = c6aVarArr[0];
        c6a c6aVar2 = c6aVarArr[1];
        c6aVar.a = fArr2[0];
        c6aVar.b = fArr2[1];
        c6aVar.c = fArr2[2];
        c6aVar.d = fArr2[3];
        c6aVar2.a = fArr3[0];
        c6aVar2.b = fArr3[1];
        c6aVar2.c = fArr3[2];
        c6aVar2.d = fArr3[3];
        d6aVar.e = 0;
        if (f <= 0.0f) {
            f(c6aVar, fArr);
            c6aVar2.g = 0.0f;
            d6aVar.a(1.0f, 0);
            return;
        }
        float f4 = fArr5[0];
        float f5 = fArr5[1];
        float z = jl4.z(f4, 0.5f, 0.6818182f, 0.5f);
        float z2 = jl4.z(f5, 0.5f, 0.6818182f, 0.5f);
        float z3 = jl4.z(f4, z, f3, z);
        fArr6[0] = z3;
        float z4 = jl4.z(f5, z2, f3, z2);
        fArr6[1] = z4;
        float f6 = (0.16000001f * f3) + 0.02f;
        fArr6[2] = f6;
        if (f2 <= 0.001f) {
            f(c6aVar, fArr);
            i(c6aVar2, fArr6, fArr, 0.0f);
            d6aVar.a(1.0f, 0);
            if (f3 > 0.001f) {
                d6aVar.a(f, 1);
                return;
            }
            return;
        }
        if (f2 >= 0.999f) {
            f(c6aVar2, fArr);
            i(c6aVar, fArr6, fArr, 0.0f);
            d6aVar.a(1.0f, 1);
            if (f3 > 0.001f) {
                d6aVar.a(1.0f, 0);
                return;
            }
            return;
        }
        float[] fArr7 = d6aVar.k;
        float[] fArr8 = d6aVar.l;
        h4h.e(f2, z3, z4, f6, fArr7, fArr8);
        i(c6aVar2, fArr7, fArr, f2);
        i(c6aVar, fArr8, fArr, 1.0f - f2);
        float f7 = h4h.f(f2);
        if (f7 > 0.0f) {
            d6aVar.a(1.0f, 1);
        }
        d6aVar.a(1.0f, 0);
        if (f7 < 1.0f) {
            d6aVar.a(1.0f - f7, 1);
        }
    }

    public final void g(float[] fArr) {
        this.g = Math.max(this.g, Math.min((fArr[2] - fArr[0]) * this.a, (fArr[3] - fArr[1]) * this.b));
    }

    public final boolean h(wec wecVar, float[] fArr) {
        d6c d6cVar;
        int i;
        int i2;
        if (wecVar != null && (d6cVar = wecVar.rect) != null && d6cVar.w > 0 && d6cVar.h > 0 && (i = this.a) > 0 && (i2 = this.b) > 0) {
            float f = i * 10.0f;
            float f2 = i2 * 10.0f;
            fArr[0] = b(d6cVar.x / f);
            fArr[1] = b(wecVar.rect.y / f2);
            d6c d6cVar2 = wecVar.rect;
            fArr[2] = b((d6cVar2.x + d6cVar2.w) / f);
            d6c d6cVar3 = wecVar.rect;
            float b = b((d6cVar3.y + d6cVar3.h) / f2);
            fArr[3] = b;
            if (fArr[2] > fArr[0] && b > fArr[1]) {
                return true;
            }
        }
        return false;
    }
}
