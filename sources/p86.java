// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class p86 extends ng0 {
    @Override // ng0
    public final n86 h(pl1 pl1Var) {
        return new n86(pl1Var, false, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x015d  */
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        if (this.i0 == null) {
            return;
        }
        float f8 = this.G0;
        wl1 wl1Var = this.h0;
        float f9 = wl1Var.l;
        float f10 = wl1Var.k;
        float f11 = f8 / (f9 - f10);
        float f12 = ng0.l1;
        float f13 = (f10 * f11) - f12;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i3 >= arrayList.size()) {
                return;
            }
            n86 n86Var = (n86) arrayList.get(i3);
            boolean z2 = n86Var.n;
            float[] fArr = n86Var.k;
            Paint paint = n86Var.c;
            if (z2 || n86Var.o != 0.0f) {
                float[] fArr2 = this.i0.b;
                float f14 = fArr2.length < 2 ? 0.0f : fArr2[1] * f11;
                long[] jArr = n86Var.a.a;
                int i4 = ((int) (f12 / f14)) + 1;
                n86Var.f.reset();
                int max = Math.max(i2, this.G - i4);
                int min = Math.min(this.i0.b.length - 1, this.H + i4);
                boolean z3 = true;
                int i5 = 0;
                while (true) {
                    z = ng0.B1;
                    if (max > min) {
                        break;
                    }
                    int i6 = max;
                    long j = jArr[i6];
                    if (j < 0) {
                        f5 = f11;
                        f6 = f13;
                        f7 = f12;
                    } else {
                        float f15 = (this.i0.b[i6] * f11) - f13;
                        float f16 = this.x;
                        f5 = f11;
                        float f17 = (j - f16) / (this.w - f16);
                        float strokeWidth = paint.getStrokeWidth() / 2.0f;
                        f6 = f13;
                        f7 = f12;
                        float z4 = x07.z((getMeasuredHeight() - this.s) - ng0.o1, strokeWidth, f17, (getMeasuredHeight() - this.s) - strokeWidth);
                        if (z) {
                            int i7 = i5 + 1;
                            if (i5 == 0) {
                                fArr[i5] = f15;
                                i5 += 2;
                                fArr[i7] = z4;
                            } else {
                                fArr[i5] = f15;
                                fArr[i7] = z4;
                                int i8 = i5 + 3;
                                fArr[i5 + 2] = f15;
                                i5 += 4;
                                fArr[i8] = z4;
                            }
                        } else {
                            Path path = n86Var.f;
                            if (z3) {
                                path.moveTo(f15, z4);
                                z3 = false;
                            } else {
                                path.lineTo(f15, z4);
                            }
                        }
                    }
                    max = i6 + 1;
                    f11 = f5;
                    f13 = f6;
                    f12 = f7;
                }
                f = f11;
                f2 = f13;
                f3 = f12;
                canvas.save();
                byte b = this.z0;
                float f18 = 1.0f;
                if (b == 2) {
                    x8c x8cVar = this.A0;
                    float f19 = x8cVar.f;
                    f4 = f19 > 0.5f ? 0.0f : 1.0f - (f19 * 2.0f);
                    canvas.scale((f19 * 2.0f) + 1.0f, 1.0f, x8cVar.d, x8cVar.e);
                } else if (b == 1) {
                    float f20 = this.A0.f;
                    f4 = f20 < 0.3f ? 0.0f : f20;
                    canvas.save();
                    x8c x8cVar2 = this.A0;
                    float f21 = x8cVar2.f;
                    canvas.scale(f21, f21, x8cVar2.d, x8cVar2.e);
                } else {
                    if (b == 3) {
                        f18 = this.A0.f;
                    }
                    paint.setAlpha((int) (n86Var.o * 255.0f * f18));
                    if (this.H - this.G <= 100) {
                        paint.setStrokeCap(Paint.Cap.SQUARE);
                    } else {
                        paint.setStrokeCap(Paint.Cap.ROUND);
                    }
                    if (z) {
                        canvas.drawPath(n86Var.f, paint);
                        i = 0;
                    } else {
                        i = 0;
                        canvas.drawLines(fArr, 0, i5, paint);
                    }
                    canvas.restore();
                }
                f18 = f4;
                paint.setAlpha((int) (n86Var.o * 255.0f * f18));
                if (this.H - this.G <= 100) {
                }
                if (z) {
                }
                canvas.restore();
            } else {
                f = f11;
                f2 = f13;
                f3 = f12;
                i = i2;
            }
            i3++;
            i2 = i;
            f11 = f;
            f13 = f2;
            f12 = f3;
        }
    }

    @Override // ng0
    public final void n(Canvas canvas) {
        boolean z;
        ArrayList arrayList;
        int i;
        float f;
        ArrayList arrayList2;
        int i2;
        float f2;
        float f3;
        getMeasuredHeight();
        getMeasuredHeight();
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        if (this.i0 != null) {
            int i3 = 0;
            while (i3 < size) {
                n86 n86Var = (n86) arrayList3.get(i3);
                boolean z2 = n86Var.n;
                float[] fArr = n86Var.l;
                Paint paint = n86Var.b;
                float f4 = 0.0f;
                if (z2 || n86Var.o != 0.0f) {
                    n86Var.e.reset();
                    int length = this.i0.b.length;
                    long[] jArr = n86Var.a.a;
                    n86Var.f.reset();
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        z = ng0.B1;
                        if (i4 >= length) {
                            break;
                        }
                        float f5 = f4;
                        long[] jArr2 = jArr;
                        long j = jArr2[i4];
                        if (j < 0) {
                            arrayList2 = arrayList3;
                            i2 = size;
                            f = f5;
                        } else {
                            f = f5;
                            ql1 ql1Var = this.i0;
                            arrayList2 = arrayList3;
                            float f6 = ql1Var.b[i4] * this.D0;
                            if (ng0.C1) {
                                f3 = this.k0;
                                f2 = this.l0;
                                i2 = size;
                            } else {
                                i2 = size;
                                float f7 = ql1Var.e;
                                f2 = ql1Var.f;
                                f3 = f7;
                            }
                            float f8 = (1.0f - ((j - f2) / (f3 - f2))) * this.C0;
                            if (z) {
                                int i6 = i5 + 1;
                                if (i5 == 0) {
                                    fArr[i5] = f6;
                                    i5 += 2;
                                    fArr[i6] = f8;
                                } else {
                                    fArr[i5] = f6;
                                    fArr[i6] = f8;
                                    int i7 = i5 + 3;
                                    fArr[i5 + 2] = f6;
                                    i5 += 4;
                                    fArr[i7] = f8;
                                }
                            } else {
                                Path path = n86Var.e;
                                if (i4 == 0) {
                                    path.moveTo(f6, f8);
                                } else {
                                    path.lineTo(f6, f8);
                                }
                            }
                        }
                        i4++;
                        jArr = jArr2;
                        f4 = f;
                        arrayList3 = arrayList2;
                        size = i2;
                    }
                    arrayList = arrayList3;
                    i = size;
                    float f9 = f4;
                    n86Var.j = i5;
                    if (n86Var.n || n86Var.o != f9) {
                        paint.setAlpha((int) (n86Var.o * 255.0f));
                        if (z) {
                            canvas.drawLines(fArr, 0, n86Var.j, paint);
                        } else {
                            canvas.drawPath(n86Var.e, paint);
                        }
                    }
                } else {
                    arrayList = arrayList3;
                    i = size;
                }
                i3++;
                arrayList3 = arrayList;
                size = i;
            }
        }
    }

    @Override // ng0
    public final void t() {
        this.Q0 = true;
        super.t();
    }
}
