// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class jp9 {
    public final int a;
    public final int b;
    public final int c;
    public final fh0[] d;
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
    public jp9(int i, int i2, int i3, ArrayList arrayList) {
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
        fh0[] fh0VarArr = new fh0[7];
        this.d = fh0VarArr;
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
        fh0VarArr[0] = new fh0(false, fArr2);
        int i7 = 2;
        int i8 = 3;
        fh0VarArr[1] = new fh0(false, new float[]{f4, f3, f, f2});
        fh0VarArr[2] = new fh0(false, new float[4]);
        fh0VarArr[3] = new fh0(false, new float[1]);
        fh0VarArr[4] = new fh0(true, new float[1]);
        char c2 = 5;
        fh0VarArr[5] = new fh0(false, new float[1]);
        char c3 = 6;
        fh0VarArr[6] = new fh0(false, new float[]{o8i.b(0.44f, 0), o8i.c(0.44f, 0)});
        abd[] abdVarArr = new abd[arrayList.size()];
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
            abd abdVar = (abd) obj;
            int i11 = i8;
            if (abdVar != null && abdVar.data != null) {
                abdVarArr[i9] = abdVar;
                i9++;
            }
            c3 = c;
            i8 = i11;
        }
        int i12 = i8;
        Arrays.sort(abdVarArr, 0, i9, new pe7((byte) 28));
        float[] fArr3 = new float[4];
        int i13 = 0;
        float f8 = 1.0f;
        long j4 = 0;
        int i14 = 0;
        long j5 = 0;
        while (i14 < i9) {
            abd abdVar2 = abdVarArr[i14];
            char c4 = c2;
            int i15 = i13;
            long j6 = j4;
            long min3 = (Math.min(Math.max(j4, abdVar2.pts), 9223372036854775L) * 1000) / this.c;
            long j7 = abdVar2.instant ? j6 : 300L;
            bbd bbdVar = abdVar2.data;
            float[] fArr4 = this.h;
            fh0[] fh0VarArr2 = this.d;
            float f9 = f8;
            int i16 = i7;
            if (bbdVar instanceof gbd) {
                gbd gbdVar = (gbd) bbdVar;
                if (h(gbdVar.primary, fArr3)) {
                    g(fArr3);
                    fh0VarArr2[1].a(min3, j7, fArr3);
                    i4 = i16;
                    i5 = i9;
                    f5 = f9;
                    long j8 = j7;
                    fh0VarArr2[i12].e(min3, fArr4);
                    int i17 = fArr4[i15] > 0.0f ? 1 : i15;
                    if (h(gbdVar.secondary, fArr3)) {
                        g(fArr3);
                        fArr = fArr3;
                        min3 = min3;
                        fh0VarArr2[i4].a(min3, i17 != 0 ? j8 : j6, fArr);
                        fArr[i15] = f5;
                    } else {
                        fArr = fArr3;
                        min3 = min3;
                        fArr[i15] = 0.0f;
                    }
                    fh0VarArr2[i12].a(min3, j8, fArr);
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
                if (bbdVar instanceof cbd) {
                    cbd cbdVar = (cbd) bbdVar;
                    fArr5[i15] = cbdVar.swapped ? f5 : 0.0f;
                    fh0VarArr2[4].a(min3, j9 > j6 ? 460L : j6, fArr5);
                    fArr5[i15] = cbdVar.pip ? f5 : 0.0f;
                    j = j9;
                    fh0VarArr2[c4].a(min3, j, fArr5);
                    fArr3 = fArr5;
                } else {
                    fArr3 = fArr5;
                    j = j9;
                    if (bbdVar instanceof fbd) {
                        zad zadVar = ((fbd) bbdVar).shape;
                        int i18 = zadVar == zad.a ? i15 : zadVar == zad.b ? 1 : zadVar == zad.c ? i4 : zadVar == zad.d ? i12 : -1;
                        if (i18 >= 0) {
                            float[] fArr6 = new float[4];
                            fArr6[i18] = f5;
                            fh0VarArr2[i15].a(min3, j, fArr6);
                        }
                    } else {
                        if (bbdVar instanceof ebd) {
                            ebd ebdVar = (ebd) bbdVar;
                            fh0VarArr2[4].d(fArr4);
                            if (fArr4[i15] > 0.5f) {
                                fh0VarArr2[i12].d(fArr4);
                                if (fArr4[i15] > 0.0f) {
                                    i6 = i4;
                                    fh0VarArr2[i6].d(fArr3);
                                    min = Math.min((fArr3[i4] - fArr3[i15]) * this.a, (fArr3[i12] - fArr3[1]) * this.b);
                                    if (min > 0.0f) {
                                        float f10 = (ebdVar.x / 10.0f) / min;
                                        float f11 = (ebdVar.y / 10.0f) / min;
                                        float[] fArr7 = new float[i4];
                                        fArr7[i15] = f10;
                                        fArr7[1] = f11;
                                        fh0VarArr2[c].a(min3, j, fArr7);
                                        j3 = j;
                                        i16 = 2;
                                    }
                                }
                            }
                            i6 = 1;
                            fh0VarArr2[i6].d(fArr3);
                            min = Math.min((fArr3[i4] - fArr3[i15]) * this.a, (fArr3[i12] - fArr3[1]) * this.b);
                            if (min > 0.0f) {
                            }
                        } else if (bbdVar instanceof dbd) {
                            dbd dbdVar = (dbd) bbdVar;
                            fh0 fh0Var = fh0VarArr2[c];
                            boolean z = dbdVar.left;
                            boolean z2 = dbdVar.bottom;
                            int i19 = z ? z2 ? 2 : i12 : z2 ? 1 : i15;
                            float b = o8i.b(0.44f, i19);
                            float c5 = o8i.c(0.44f, i19);
                            i16 = 2;
                            float[] fArr8 = new float[2];
                            fArr8[i15] = b;
                            fArr8[1] = c5;
                            fh0Var.a(min3, j, fArr8);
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
        return b50.y(f, f, f, (f5 * f * f * f3) + dja.B(f5, f4, f, f2));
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

    public static jp9 c(xad xadVar, int i, int i2, int i3) {
        ArrayList<abd> arrayList;
        if (xadVar == null || (arrayList = xadVar.events) == null || arrayList.isEmpty() || xadVar.events.size() > 1024) {
            return null;
        }
        return new jp9(i, i2, i3, xadVar.events);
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
            float A = vd4.A(1.0f, f4, f7, vd4.A(f4, f2, f6 * 6.0f * f5, dja.B(f6, 3.0f, f6, f2)));
            if (Math.abs(a) < 1.0E-5f || A == 0.0f) {
                break;
            }
            f5 = Math.max(0.0f, Math.min(1.0f, f5 - (a / A)));
        }
        return a(f5, f3, 1.0f);
    }

    public static void f(fp9 fp9Var, float[] fArr) {
        fp9Var.f = 0.5f;
        fp9Var.e = 0.5f;
        fp9Var.g = 1.0f;
        fp9Var.d(1.0f, fArr);
        fp9Var.i = 0.0f;
    }

    public static void i(fp9 fp9Var, float[] fArr, float[] fArr2, float f) {
        fp9Var.e = fArr[0];
        fp9Var.f = fArr[1];
        fp9Var.g = fArr[2] * 2.0f;
        fp9Var.d(f, fArr2);
        fp9Var.i = 1.0f - f;
    }

    public final void e(long j, gp9 gp9Var) {
        float[] fArr = gp9Var.a;
        float[] fArr2 = gp9Var.f;
        float[] fArr3 = gp9Var.g;
        float[] fArr4 = gp9Var.h;
        float[] fArr5 = gp9Var.i;
        float[] fArr6 = gp9Var.j;
        fh0[] fh0VarArr = this.d;
        fh0VarArr[0].e(j, fArr);
        fh0VarArr[1].e(j, fArr2);
        fh0VarArr[2].e(j, fArr3);
        fh0VarArr[3].e(j, fArr4);
        float f = fArr4[0];
        fh0VarArr[4].e(j, fArr4);
        float f2 = fArr4[0];
        fh0VarArr[5].e(j, fArr4);
        float f3 = fArr4[0];
        fh0VarArr[6].e(j, fArr5);
        fp9[] fp9VarArr = gp9Var.b;
        fp9 fp9Var = fp9VarArr[0];
        fp9 fp9Var2 = fp9VarArr[1];
        fp9Var.a = fArr2[0];
        fp9Var.b = fArr2[1];
        fp9Var.c = fArr2[2];
        fp9Var.d = fArr2[3];
        fp9Var2.a = fArr3[0];
        fp9Var2.b = fArr3[1];
        fp9Var2.c = fArr3[2];
        fp9Var2.d = fArr3[3];
        gp9Var.e = 0;
        if (f <= 0.0f) {
            f(fp9Var, fArr);
            fp9Var2.g = 0.0f;
            gp9Var.a(1.0f, 0);
            return;
        }
        float f4 = fArr5[0];
        float f5 = fArr5[1];
        float A = vd4.A(f4, 0.5f, 0.6818182f, 0.5f);
        float A2 = vd4.A(f5, 0.5f, 0.6818182f, 0.5f);
        float A3 = vd4.A(f4, A, f3, A);
        fArr6[0] = A3;
        float A4 = vd4.A(f5, A2, f3, A2);
        fArr6[1] = A4;
        float f6 = (0.16000001f * f3) + 0.02f;
        fArr6[2] = f6;
        if (f2 <= 0.001f) {
            f(fp9Var, fArr);
            i(fp9Var2, fArr6, fArr, 0.0f);
            gp9Var.a(1.0f, 0);
            if (f3 > 0.001f) {
                gp9Var.a(f, 1);
                return;
            }
            return;
        }
        if (f2 >= 0.999f) {
            f(fp9Var2, fArr);
            i(fp9Var, fArr6, fArr, 0.0f);
            gp9Var.a(1.0f, 1);
            if (f3 > 0.001f) {
                gp9Var.a(1.0f, 0);
                return;
            }
            return;
        }
        float[] fArr7 = gp9Var.k;
        float[] fArr8 = gp9Var.l;
        o8i.e(f2, A3, A4, f6, fArr7, fArr8);
        i(fp9Var2, fArr7, fArr, f2);
        i(fp9Var, fArr8, fArr, 1.0f - f2);
        float f7 = o8i.f(f2);
        if (f7 > 0.0f) {
            gp9Var.a(1.0f, 1);
        }
        gp9Var.a(1.0f, 0);
        if (f7 < 1.0f) {
            gp9Var.a(1.0f - f7, 1);
        }
    }

    public final void g(float[] fArr) {
        this.g = Math.max(this.g, Math.min((fArr[2] - fArr[0]) * this.a, (fArr[3] - fArr[1]) * this.b));
    }

    public final boolean h(yad yadVar, float[] fArr) {
        qqc qqcVar;
        int i;
        int i2;
        if (yadVar != null && (qqcVar = yadVar.rect) != null && qqcVar.w > 0 && qqcVar.h > 0 && (i = this.a) > 0 && (i2 = this.b) > 0) {
            float f = i * 10.0f;
            float f2 = i2 * 10.0f;
            fArr[0] = b(qqcVar.x / f);
            fArr[1] = b(yadVar.rect.y / f2);
            qqc qqcVar2 = yadVar.rect;
            fArr[2] = b((qqcVar2.x + qqcVar2.w) / f);
            qqc qqcVar3 = yadVar.rect;
            float b = b((qqcVar3.y + qqcVar3.h) / f2);
            fArr[3] = b;
            if (fArr[2] > fArr[0] && b > fArr[1]) {
                return true;
            }
        }
        return false;
    }
}
