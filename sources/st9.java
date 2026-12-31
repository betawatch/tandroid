// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class st9 {
    public final int a;
    public final int b;
    public final int c;
    public final gh0[] d;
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
    public st9(int i, int i2, int i3, ArrayList arrayList) {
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
        gh0[] gh0VarArr = new gh0[7];
        this.d = gh0VarArr;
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
        gh0VarArr[0] = new gh0(false, fArr2);
        int i7 = 2;
        int i8 = 3;
        gh0VarArr[1] = new gh0(false, new float[]{f4, f3, f, f2});
        gh0VarArr[2] = new gh0(false, new float[4]);
        gh0VarArr[3] = new gh0(false, new float[1]);
        gh0VarArr[4] = new gh0(true, new float[1]);
        char c2 = 5;
        gh0VarArr[5] = new gh0(false, new float[1]);
        char c3 = 6;
        gh0VarArr[6] = new gh0(false, new float[]{e8i.b(0.44f, 0), e8i.c(0.44f, 0)});
        wad[] wadVarArr = new wad[arrayList.size()];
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
            wad wadVar = (wad) obj;
            int i11 = i8;
            if (wadVar != null && wadVar.data != null) {
                wadVarArr[i9] = wadVar;
                i9++;
            }
            c3 = c;
            i8 = i11;
        }
        int i12 = i8;
        Arrays.sort(wadVarArr, 0, i9, new eh7((byte) 28));
        float[] fArr3 = new float[4];
        int i13 = 0;
        float f8 = 1.0f;
        long j4 = 0;
        int i14 = 0;
        long j5 = 0;
        while (i14 < i9) {
            wad wadVar2 = wadVarArr[i14];
            char c4 = c2;
            int i15 = i13;
            long j6 = j4;
            long min3 = (Math.min(Math.max(j4, wadVar2.pts), 9223372036854775L) * 1000) / this.c;
            long j7 = wadVar2.instant ? j6 : 300L;
            xad xadVar = wadVar2.data;
            float[] fArr4 = this.h;
            gh0[] gh0VarArr2 = this.d;
            float f9 = f8;
            int i16 = i7;
            if (xadVar instanceof cbd) {
                cbd cbdVar = (cbd) xadVar;
                if (h(cbdVar.primary, fArr3)) {
                    g(fArr3);
                    gh0VarArr2[1].a(min3, j7, fArr3);
                    i4 = i16;
                    i5 = i9;
                    f5 = f9;
                    long j8 = j7;
                    gh0VarArr2[i12].e(min3, fArr4);
                    int i17 = fArr4[i15] > 0.0f ? 1 : i15;
                    if (h(cbdVar.secondary, fArr3)) {
                        g(fArr3);
                        fArr = fArr3;
                        min3 = min3;
                        gh0VarArr2[i4].a(min3, i17 != 0 ? j8 : j6, fArr);
                        fArr[i15] = f5;
                    } else {
                        fArr = fArr3;
                        min3 = min3;
                        fArr[i15] = 0.0f;
                    }
                    gh0VarArr2[i12].a(min3, j8, fArr);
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
                if (xadVar instanceof yad) {
                    yad yadVar = (yad) xadVar;
                    fArr5[i15] = yadVar.swapped ? f5 : 0.0f;
                    gh0VarArr2[4].a(min3, j9 > j6 ? 460L : j6, fArr5);
                    fArr5[i15] = yadVar.pip ? f5 : 0.0f;
                    j = j9;
                    gh0VarArr2[c4].a(min3, j, fArr5);
                    fArr3 = fArr5;
                } else {
                    fArr3 = fArr5;
                    j = j9;
                    if (xadVar instanceof bbd) {
                        vad vadVar = ((bbd) xadVar).shape;
                        int i18 = vadVar == vad.a ? i15 : vadVar == vad.b ? 1 : vadVar == vad.c ? i4 : vadVar == vad.d ? i12 : -1;
                        if (i18 >= 0) {
                            float[] fArr6 = new float[4];
                            fArr6[i18] = f5;
                            gh0VarArr2[i15].a(min3, j, fArr6);
                        }
                    } else {
                        if (xadVar instanceof abd) {
                            abd abdVar = (abd) xadVar;
                            gh0VarArr2[4].d(fArr4);
                            if (fArr4[i15] > 0.5f) {
                                gh0VarArr2[i12].d(fArr4);
                                if (fArr4[i15] > 0.0f) {
                                    i6 = i4;
                                    gh0VarArr2[i6].d(fArr3);
                                    min = Math.min((fArr3[i4] - fArr3[i15]) * this.a, (fArr3[i12] - fArr3[1]) * this.b);
                                    if (min > 0.0f) {
                                        float f10 = (abdVar.x / 10.0f) / min;
                                        float f11 = (abdVar.y / 10.0f) / min;
                                        float[] fArr7 = new float[i4];
                                        fArr7[i15] = f10;
                                        fArr7[1] = f11;
                                        gh0VarArr2[c].a(min3, j, fArr7);
                                        j3 = j;
                                        i16 = 2;
                                    }
                                }
                            }
                            i6 = 1;
                            gh0VarArr2[i6].d(fArr3);
                            min = Math.min((fArr3[i4] - fArr3[i15]) * this.a, (fArr3[i12] - fArr3[1]) * this.b);
                            if (min > 0.0f) {
                            }
                        } else if (xadVar instanceof zad) {
                            zad zadVar = (zad) xadVar;
                            gh0 gh0Var = gh0VarArr2[c];
                            boolean z = zadVar.left;
                            boolean z2 = zadVar.bottom;
                            int i19 = z ? z2 ? 2 : i12 : z2 ? 1 : i15;
                            float b = e8i.b(0.44f, i19);
                            float c5 = e8i.c(0.44f, i19);
                            i16 = 2;
                            float[] fArr8 = new float[2];
                            fArr8[i15] = b;
                            fArr8[1] = c5;
                            gh0Var.a(min3, j, fArr8);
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
        return c50.y(f, f, f, (f5 * f * f * f3) + loa.C(f5, f4, f, f2));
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

    public static st9 c(tad tadVar, int i, int i2, int i3) {
        ArrayList<wad> arrayList;
        if (tadVar == null || (arrayList = tadVar.events) == null || arrayList.isEmpty() || tadVar.events.size() > 1024) {
            return null;
        }
        return new st9(i, i2, i3, tadVar.events);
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
            float A = of4.A(1.0f, f4, f7, of4.A(f4, f2, f6 * 6.0f * f5, loa.C(f6, 3.0f, f6, f2)));
            if (Math.abs(a) < 1.0E-5f || A == 0.0f) {
                break;
            }
            f5 = Math.max(0.0f, Math.min(1.0f, f5 - (a / A)));
        }
        return a(f5, f3, 1.0f);
    }

    public static void f(ot9 ot9Var, float[] fArr) {
        ot9Var.f = 0.5f;
        ot9Var.e = 0.5f;
        ot9Var.g = 1.0f;
        ot9Var.d(1.0f, fArr);
        ot9Var.i = 0.0f;
    }

    public static void i(ot9 ot9Var, float[] fArr, float[] fArr2, float f) {
        ot9Var.e = fArr[0];
        ot9Var.f = fArr[1];
        ot9Var.g = fArr[2] * 2.0f;
        ot9Var.d(f, fArr2);
        ot9Var.i = 1.0f - f;
    }

    public final void e(long j, pt9 pt9Var) {
        float[] fArr = pt9Var.a;
        float[] fArr2 = pt9Var.f;
        float[] fArr3 = pt9Var.g;
        float[] fArr4 = pt9Var.h;
        float[] fArr5 = pt9Var.i;
        float[] fArr6 = pt9Var.j;
        gh0[] gh0VarArr = this.d;
        gh0VarArr[0].e(j, fArr);
        gh0VarArr[1].e(j, fArr2);
        gh0VarArr[2].e(j, fArr3);
        gh0VarArr[3].e(j, fArr4);
        float f = fArr4[0];
        gh0VarArr[4].e(j, fArr4);
        float f2 = fArr4[0];
        gh0VarArr[5].e(j, fArr4);
        float f3 = fArr4[0];
        gh0VarArr[6].e(j, fArr5);
        ot9[] ot9VarArr = pt9Var.b;
        ot9 ot9Var = ot9VarArr[0];
        ot9 ot9Var2 = ot9VarArr[1];
        ot9Var.a = fArr2[0];
        ot9Var.b = fArr2[1];
        ot9Var.c = fArr2[2];
        ot9Var.d = fArr2[3];
        ot9Var2.a = fArr3[0];
        ot9Var2.b = fArr3[1];
        ot9Var2.c = fArr3[2];
        ot9Var2.d = fArr3[3];
        pt9Var.e = 0;
        if (f <= 0.0f) {
            f(ot9Var, fArr);
            ot9Var2.g = 0.0f;
            pt9Var.a(1.0f, 0);
            return;
        }
        float f4 = fArr5[0];
        float f5 = fArr5[1];
        float A = of4.A(f4, 0.5f, 0.6818182f, 0.5f);
        float A2 = of4.A(f5, 0.5f, 0.6818182f, 0.5f);
        float A3 = of4.A(f4, A, f3, A);
        fArr6[0] = A3;
        float A4 = of4.A(f5, A2, f3, A2);
        fArr6[1] = A4;
        float f6 = (0.16000001f * f3) + 0.02f;
        fArr6[2] = f6;
        if (f2 <= 0.001f) {
            f(ot9Var, fArr);
            i(ot9Var2, fArr6, fArr, 0.0f);
            pt9Var.a(1.0f, 0);
            if (f3 > 0.001f) {
                pt9Var.a(f, 1);
                return;
            }
            return;
        }
        if (f2 >= 0.999f) {
            f(ot9Var2, fArr);
            i(ot9Var, fArr6, fArr, 0.0f);
            pt9Var.a(1.0f, 1);
            if (f3 > 0.001f) {
                pt9Var.a(1.0f, 0);
                return;
            }
            return;
        }
        float[] fArr7 = pt9Var.k;
        float[] fArr8 = pt9Var.l;
        e8i.e(f2, A3, A4, f6, fArr7, fArr8);
        i(ot9Var2, fArr7, fArr, f2);
        i(ot9Var, fArr8, fArr, 1.0f - f2);
        float f7 = e8i.f(f2);
        if (f7 > 0.0f) {
            pt9Var.a(1.0f, 1);
        }
        pt9Var.a(1.0f, 0);
        if (f7 < 1.0f) {
            pt9Var.a(1.0f - f7, 1);
        }
    }

    public final void g(float[] fArr) {
        this.g = Math.max(this.g, Math.min((fArr[2] - fArr[0]) * this.a, (fArr[3] - fArr[1]) * this.b));
    }

    public final boolean h(uad uadVar, float[] fArr) {
        hrc hrcVar;
        int i;
        int i2;
        if (uadVar != null && (hrcVar = uadVar.rect) != null && hrcVar.w > 0 && hrcVar.h > 0 && (i = this.a) > 0 && (i2 = this.b) > 0) {
            float f = i * 10.0f;
            float f2 = i2 * 10.0f;
            fArr[0] = b(hrcVar.x / f);
            fArr[1] = b(uadVar.rect.y / f2);
            hrc hrcVar2 = uadVar.rect;
            fArr[2] = b((hrcVar2.x + hrcVar2.w) / f);
            hrc hrcVar3 = uadVar.rect;
            float b = b((hrcVar3.y + hrcVar3.h) / f2);
            fArr[3] = b;
            if (fArr[2] > fArr[0] && b > fArr[1]) {
                return true;
            }
        }
        return false;
    }
}
