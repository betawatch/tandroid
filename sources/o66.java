// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class o66 extends pg0 {
    @Override // pg0
    public final m66 h(nl1 nl1Var) {
        return new m66(nl1Var, false, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x015d  */
    @Override // pg0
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
        ul1 ul1Var = this.h0;
        float f9 = ul1Var.l;
        float f10 = ul1Var.k;
        float f11 = f8 / (f9 - f10);
        float f12 = pg0.l1;
        float f13 = (f10 * f11) - f12;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i3 >= arrayList.size()) {
                return;
            }
            m66 m66Var = (m66) arrayList.get(i3);
            boolean z2 = m66Var.n;
            float[] fArr = m66Var.k;
            Paint paint = m66Var.c;
            if (z2 || m66Var.o != 0.0f) {
                float[] fArr2 = this.i0.b;
                float f14 = fArr2.length < 2 ? 0.0f : fArr2[1] * f11;
                long[] jArr = m66Var.a.a;
                int i4 = ((int) (f12 / f14)) + 1;
                m66Var.f.reset();
                int max = Math.max(i2, this.G - i4);
                int min = Math.min(this.i0.b.length - 1, this.H + i4);
                boolean z3 = true;
                int i5 = 0;
                while (true) {
                    z = pg0.B1;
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
                        float B = ow6.B((getMeasuredHeight() - this.s) - pg0.o1, strokeWidth, f17, (getMeasuredHeight() - this.s) - strokeWidth);
                        if (z) {
                            int i7 = i5 + 1;
                            if (i5 == 0) {
                                fArr[i5] = f15;
                                i5 += 2;
                                fArr[i7] = B;
                            } else {
                                fArr[i5] = f15;
                                fArr[i7] = B;
                                int i8 = i5 + 3;
                                fArr[i5 + 2] = f15;
                                i5 += 4;
                                fArr[i8] = B;
                            }
                        } else {
                            Path path = m66Var.f;
                            if (z3) {
                                path.moveTo(f15, B);
                                z3 = false;
                            } else {
                                path.lineTo(f15, B);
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
                    a6c a6cVar = this.A0;
                    float f19 = a6cVar.f;
                    f4 = f19 > 0.5f ? 0.0f : 1.0f - (f19 * 2.0f);
                    canvas.scale((f19 * 2.0f) + 1.0f, 1.0f, a6cVar.d, a6cVar.e);
                } else if (b == 1) {
                    float f20 = this.A0.f;
                    f4 = f20 < 0.3f ? 0.0f : f20;
                    canvas.save();
                    a6c a6cVar2 = this.A0;
                    float f21 = a6cVar2.f;
                    canvas.scale(f21, f21, a6cVar2.d, a6cVar2.e);
                } else {
                    if (b == 3) {
                        f18 = this.A0.f;
                    }
                    paint.setAlpha((int) (m66Var.o * 255.0f * f18));
                    if (this.H - this.G <= 100) {
                        paint.setStrokeCap(Paint.Cap.SQUARE);
                    } else {
                        paint.setStrokeCap(Paint.Cap.ROUND);
                    }
                    if (z) {
                        canvas.drawPath(m66Var.f, paint);
                        i = 0;
                    } else {
                        i = 0;
                        canvas.drawLines(fArr, 0, i5, paint);
                    }
                    canvas.restore();
                }
                f18 = f4;
                paint.setAlpha((int) (m66Var.o * 255.0f * f18));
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

    @Override // pg0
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
                m66 m66Var = (m66) arrayList3.get(i3);
                boolean z2 = m66Var.n;
                float[] fArr = m66Var.l;
                Paint paint = m66Var.b;
                float f4 = 0.0f;
                if (z2 || m66Var.o != 0.0f) {
                    m66Var.e.reset();
                    int length = this.i0.b.length;
                    long[] jArr = m66Var.a.a;
                    m66Var.f.reset();
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        z = pg0.B1;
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
                            ol1 ol1Var = this.i0;
                            arrayList2 = arrayList3;
                            float f6 = ol1Var.b[i4] * this.D0;
                            if (pg0.C1) {
                                f3 = this.k0;
                                f2 = this.l0;
                                i2 = size;
                            } else {
                                i2 = size;
                                float f7 = ol1Var.e;
                                f2 = ol1Var.f;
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
                                Path path = m66Var.e;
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
                    m66Var.j = i5;
                    if (m66Var.n || m66Var.o != f9) {
                        paint.setAlpha((int) (m66Var.o * 255.0f));
                        if (z) {
                            canvas.drawLines(fArr, 0, m66Var.j, paint);
                        } else {
                            canvas.drawPath(m66Var.e, paint);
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

    @Override // pg0
    public final void t() {
        this.Q0 = true;
        super.t();
    }
}
