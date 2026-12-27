// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class g7a {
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
    public g7a(int i, int i2, int i3, ArrayList arrayList) {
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
        fi0VarArr[6] = new fi0(false, new float[]{v5h.b(0.44f, 0), v5h.c(0.44f, 0)});
        ggc[] ggcVarArr = new ggc[arrayList.size()];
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
            ggc ggcVar = (ggc) obj;
            int i11 = i8;
            if (ggcVar != null && ggcVar.data != null) {
                ggcVarArr[i9] = ggcVar;
                i9++;
            }
            c3 = c;
            i8 = i11;
        }
        int i12 = i8;
        Arrays.sort(ggcVarArr, 0, i9, new sv7((byte) 24));
        float[] fArr3 = new float[4];
        int i13 = 0;
        float f8 = 1.0f;
        long j4 = 0;
        int i14 = 0;
        long j5 = 0;
        while (i14 < i9) {
            ggc ggcVar2 = ggcVarArr[i14];
            char c4 = c2;
            int i15 = i13;
            long j6 = j4;
            long min3 = (Math.min(Math.max(j4, ggcVar2.pts), 9223372036854775L) * 1000) / this.c;
            long j7 = ggcVar2.instant ? j6 : 300L;
            hgc hgcVar = ggcVar2.data;
            float[] fArr4 = this.h;
            fi0[] fi0VarArr2 = this.d;
            float f9 = f8;
            int i16 = i7;
            if (hgcVar instanceof mgc) {
                mgc mgcVar = (mgc) hgcVar;
                if (h(mgcVar.primary, fArr3)) {
                    g(fArr3);
                    fi0VarArr2[1].a(min3, j7, fArr3);
                    i4 = i16;
                    i5 = i9;
                    f5 = f9;
                    long j8 = j7;
                    fi0VarArr2[i12].e(min3, fArr4);
                    int i17 = fArr4[i15] > 0.0f ? 1 : i15;
                    if (h(mgcVar.secondary, fArr3)) {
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
                if (hgcVar instanceof igc) {
                    igc igcVar = (igc) hgcVar;
                    fArr5[i15] = igcVar.swapped ? f5 : 0.0f;
                    fi0VarArr2[4].a(min3, j9 > j6 ? 460L : j6, fArr5);
                    fArr5[i15] = igcVar.pip ? f5 : 0.0f;
                    j = j9;
                    fi0VarArr2[c4].a(min3, j, fArr5);
                    fArr3 = fArr5;
                } else {
                    fArr3 = fArr5;
                    j = j9;
                    if (hgcVar instanceof lgc) {
                        fgc fgcVar = ((lgc) hgcVar).shape;
                        int i18 = fgcVar == fgc.a ? i15 : fgcVar == fgc.b ? 1 : fgcVar == fgc.c ? i4 : fgcVar == fgc.d ? i12 : -1;
                        if (i18 >= 0) {
                            float[] fArr6 = new float[4];
                            fArr6[i18] = f5;
                            fi0VarArr2[i15].a(min3, j, fArr6);
                        }
                    } else {
                        if (hgcVar instanceof kgc) {
                            kgc kgcVar = (kgc) hgcVar;
                            fi0VarArr2[4].d(fArr4);
                            if (fArr4[i15] > 0.5f) {
                                fi0VarArr2[i12].d(fArr4);
                                if (fArr4[i15] > 0.0f) {
                                    i6 = i4;
                                    fi0VarArr2[i6].d(fArr3);
                                    min = Math.min((fArr3[i4] - fArr3[i15]) * this.a, (fArr3[i12] - fArr3[1]) * this.b);
                                    if (min > 0.0f) {
                                        float f10 = (kgcVar.x / 10.0f) / min;
                                        float f11 = (kgcVar.y / 10.0f) / min;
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
                        } else if (hgcVar instanceof jgc) {
                            jgc jgcVar = (jgc) hgcVar;
                            fi0 fi0Var = fi0VarArr2[c];
                            boolean z = jgcVar.left;
                            boolean z2 = jgcVar.bottom;
                            int i19 = z ? z2 ? 2 : i12 : z2 ? 1 : i15;
                            float b = v5h.b(0.44f, i19);
                            float c5 = v5h.c(0.44f, i19);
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
        return w50.y(f, f, f, (f5 * f * f * f3) + ayb.C(f5, f4, f, f2));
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

    public static g7a c(dgc dgcVar, int i, int i2, int i3) {
        ArrayList<ggc> arrayList;
        if (dgcVar == null || (arrayList = dgcVar.events) == null || arrayList.isEmpty() || dgcVar.events.size() > 1024) {
            return null;
        }
        return new g7a(i, i2, i3, dgcVar.events);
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
            float z = kl4.z(1.0f, f4, f7, kl4.z(f4, f2, f6 * 6.0f * f5, ayb.C(f6, 3.0f, f6, f2)));
            if (Math.abs(a) < 1.0E-5f || z == 0.0f) {
                break;
            }
            f5 = Math.max(0.0f, Math.min(1.0f, f5 - (a / z)));
        }
        return a(f5, f3, 1.0f);
    }

    public static void f(c7a c7aVar, float[] fArr) {
        c7aVar.f = 0.5f;
        c7aVar.e = 0.5f;
        c7aVar.g = 1.0f;
        c7aVar.d(1.0f, fArr);
        c7aVar.i = 0.0f;
    }

    public static void i(c7a c7aVar, float[] fArr, float[] fArr2, float f) {
        c7aVar.e = fArr[0];
        c7aVar.f = fArr[1];
        c7aVar.g = fArr[2] * 2.0f;
        c7aVar.d(f, fArr2);
        c7aVar.i = 1.0f - f;
    }

    public final void e(long j, d7a d7aVar) {
        float[] fArr = d7aVar.a;
        float[] fArr2 = d7aVar.f;
        float[] fArr3 = d7aVar.g;
        float[] fArr4 = d7aVar.h;
        float[] fArr5 = d7aVar.i;
        float[] fArr6 = d7aVar.j;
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
        c7a[] c7aVarArr = d7aVar.b;
        c7a c7aVar = c7aVarArr[0];
        c7a c7aVar2 = c7aVarArr[1];
        c7aVar.a = fArr2[0];
        c7aVar.b = fArr2[1];
        c7aVar.c = fArr2[2];
        c7aVar.d = fArr2[3];
        c7aVar2.a = fArr3[0];
        c7aVar2.b = fArr3[1];
        c7aVar2.c = fArr3[2];
        c7aVar2.d = fArr3[3];
        d7aVar.e = 0;
        if (f <= 0.0f) {
            f(c7aVar, fArr);
            c7aVar2.g = 0.0f;
            d7aVar.a(1.0f, 0);
            return;
        }
        float f4 = fArr5[0];
        float f5 = fArr5[1];
        float z = kl4.z(f4, 0.5f, 0.6818182f, 0.5f);
        float z2 = kl4.z(f5, 0.5f, 0.6818182f, 0.5f);
        float z3 = kl4.z(f4, z, f3, z);
        fArr6[0] = z3;
        float z4 = kl4.z(f5, z2, f3, z2);
        fArr6[1] = z4;
        float f6 = (0.16000001f * f3) + 0.02f;
        fArr6[2] = f6;
        if (f2 <= 0.001f) {
            f(c7aVar, fArr);
            i(c7aVar2, fArr6, fArr, 0.0f);
            d7aVar.a(1.0f, 0);
            if (f3 > 0.001f) {
                d7aVar.a(f, 1);
                return;
            }
            return;
        }
        if (f2 >= 0.999f) {
            f(c7aVar2, fArr);
            i(c7aVar, fArr6, fArr, 0.0f);
            d7aVar.a(1.0f, 1);
            if (f3 > 0.001f) {
                d7aVar.a(1.0f, 0);
                return;
            }
            return;
        }
        float[] fArr7 = d7aVar.k;
        float[] fArr8 = d7aVar.l;
        v5h.e(f2, z3, z4, f6, fArr7, fArr8);
        i(c7aVar2, fArr7, fArr, f2);
        i(c7aVar, fArr8, fArr, 1.0f - f2);
        float f7 = v5h.f(f2);
        if (f7 > 0.0f) {
            d7aVar.a(1.0f, 1);
        }
        d7aVar.a(1.0f, 0);
        if (f7 < 1.0f) {
            d7aVar.a(1.0f - f7, 1);
        }
    }

    public final void g(float[] fArr) {
        this.g = Math.max(this.g, Math.min((fArr[2] - fArr[0]) * this.a, (fArr[3] - fArr[1]) * this.b));
    }

    public final boolean h(egc egcVar, float[] fArr) {
        l7c l7cVar;
        int i;
        int i2;
        if (egcVar != null && (l7cVar = egcVar.rect) != null && l7cVar.w > 0 && l7cVar.h > 0 && (i = this.a) > 0 && (i2 = this.b) > 0) {
            float f = i * 10.0f;
            float f2 = i2 * 10.0f;
            fArr[0] = b(l7cVar.x / f);
            fArr[1] = b(egcVar.rect.y / f2);
            l7c l7cVar2 = egcVar.rect;
            fArr[2] = b((l7cVar2.x + l7cVar2.w) / f);
            l7c l7cVar3 = egcVar.rect;
            float b = b((l7cVar3.y + l7cVar3.h) / f2);
            fArr[3] = b;
            if (fArr[2] > fArr[0] && b > fArr[1]) {
                return true;
            }
        }
        return false;
    }
}
