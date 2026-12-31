// default package

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tr3 extends hh0 {
    @Override // hh0
    public final void K() {
        if (hh0.F1) {
            ArrayList arrayList = this.d;
            int i = 0;
            if (((c86) arrayList.get(0)).n) {
                super.K();
                return;
            }
            int size = arrayList.size();
            long j = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                c86 c86Var = (c86) obj;
                if (c86Var.n) {
                    long j2 = c86Var.a.e;
                    if (j2 > j) {
                        j = j2;
                    }
                }
            }
            if (arrayList.size() > 1) {
                j = (long) (j * ((sr3) this.l0).l[1]);
            }
            if (j > 0) {
                float f = j;
                if (f != this.p0) {
                    this.p0 = f;
                    Animator animator = this.h0;
                    if (animator != null) {
                        animator.cancel();
                    }
                    ValueAnimator e = hh0.e(this.n0, this.p0, new vf0(this, (byte) 4));
                    this.h0 = e;
                    e.start();
                }
            }
        }
    }

    @Override // hh0
    public final ol1 f(long j, int i, long j2) {
        float[] fArr = ((sr3) this.l0).l;
        float f = 1.0f;
        if (fArr.length >= 2) {
            f = fArr[fArr[0] == 1.0f ? (char) 1 : (char) 0];
        }
        return new ol1(j, j2, this.T0, f, i, this.R, this.S);
    }

    @Override // hh0
    public final c86 h(kl1 kl1Var) {
        return new c86(kl1Var, false, this.a1);
    }

    @Override // hh0
    public final void n(Canvas canvas) {
        boolean z;
        int i;
        ArrayList arrayList;
        int i2;
        int i3;
        ArrayList arrayList2;
        int i4;
        float f;
        int measuredHeight = getMeasuredHeight();
        int i5 = hh0.u1;
        int i6 = measuredHeight - i5;
        int measuredHeight2 = (getMeasuredHeight() - this.F0) - i5;
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        if (this.l0 != null) {
            int i7 = 0;
            while (i7 < size) {
                c86 c86Var = (c86) arrayList3.get(i7);
                boolean z2 = c86Var.n;
                float[] fArr = c86Var.l;
                Paint paint = c86Var.b;
                float f2 = 0.0f;
                if (z2 || c86Var.o != 0.0f) {
                    c86Var.e.reset();
                    int length = ((sr3) this.l0).b.length;
                    long[] jArr = c86Var.a.a;
                    c86Var.f.reset();
                    int i8 = 0;
                    int i9 = 0;
                    while (true) {
                        z = hh0.E1;
                        if (i8 >= length) {
                            break;
                        }
                        float f3 = f2;
                        long[] jArr2 = jArr;
                        long j = jArr2[i8];
                        if (j < 0) {
                            i3 = i6;
                            arrayList2 = arrayList3;
                            i4 = measuredHeight2;
                        } else {
                            sr3 sr3Var = (sr3) this.l0;
                            i3 = i6;
                            float f4 = this.G0 * sr3Var.b[i8];
                            if (hh0.F1) {
                                arrayList2 = arrayList3;
                                f = this.n0;
                                i4 = measuredHeight2;
                            } else {
                                arrayList2 = arrayList3;
                                i4 = measuredHeight2;
                                f = sr3Var.e;
                            }
                            float f5 = (1.0f - ((j * sr3Var.l[i7]) / f)) * (i3 - i4);
                            if (z) {
                                int i10 = i9 + 1;
                                if (i9 == 0) {
                                    fArr[i9] = f4;
                                    i9 += 2;
                                    fArr[i10] = f5;
                                } else {
                                    fArr[i9] = f4;
                                    fArr[i10] = f5;
                                    int i11 = i9 + 3;
                                    fArr[i9 + 2] = f4;
                                    i9 += 4;
                                    fArr[i11] = f5;
                                }
                            } else {
                                Path path = c86Var.e;
                                if (i8 == 0) {
                                    path.moveTo(f4, f5);
                                } else {
                                    path.lineTo(f4, f5);
                                }
                            }
                        }
                        i8++;
                        f2 = f3;
                        jArr = jArr2;
                        i6 = i3;
                        arrayList3 = arrayList2;
                        measuredHeight2 = i4;
                    }
                    i = i6;
                    arrayList = arrayList3;
                    i2 = measuredHeight2;
                    float f6 = f2;
                    c86Var.j = i9;
                    if (c86Var.n || c86Var.o != f6) {
                        paint.setAlpha((int) (c86Var.o * 255.0f));
                        if (z) {
                            canvas.drawLines(fArr, 0, c86Var.j, paint);
                        } else {
                            canvas.drawPath(c86Var.e, paint);
                        }
                    }
                } else {
                    i = i6;
                    arrayList = arrayList3;
                    i2 = measuredHeight2;
                }
                i7++;
                i6 = i;
                arrayList3 = arrayList;
                measuredHeight2 = i2;
            }
        }
    }

    @Override // hh0
    public final void o(Canvas canvas) {
        int i = this.w0;
        if (i < 0 || !this.y0) {
            return;
        }
        int i2 = (int) (this.r * this.z0);
        float f = this.J0;
        rl1 rl1Var = this.k0;
        float f2 = rl1Var.l;
        float f3 = rl1Var.k;
        float f4 = f / (f2 - f3);
        float f5 = (((sr3) this.l0).b[i] * f4) - ((f3 * f4) - hh0.o1);
        Paint paint = this.Q;
        paint.setAlpha(i2);
        canvas.drawLine(f5, 0.0f, f5, this.L0.bottom, paint);
        ArrayList arrayList = this.d;
        this.q0 = arrayList.size();
        int i3 = 0;
        while (true) {
            this.r0 = i3;
            int i4 = this.r0;
            if (i4 >= this.q0) {
                return;
            }
            c86 c86Var = (c86) arrayList.get(i4);
            boolean z = c86Var.n;
            Paint paint2 = c86Var.d;
            if (z || c86Var.o != 0.0f) {
                float f6 = c86Var.a.a[this.w0] * ((sr3) this.l0).l[this.r0];
                float f7 = this.x;
                float measuredHeight = (getMeasuredHeight() - this.s) - (((f6 - f7) / (this.w - f7)) * ((getMeasuredHeight() - this.s) - hh0.r1));
                paint2.setAlpha((int) (c86Var.o * 255.0f * this.z0));
                int i5 = (int) (c86Var.o * 255.0f * this.z0);
                Paint paint3 = this.W;
                paint3.setAlpha(i5);
                canvas.drawPoint(f5, measuredHeight, paint2);
                canvas.drawPoint(f5, measuredHeight, paint3);
            }
            i3 = this.r0 + 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004b  */
    @Override // hh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(Canvas canvas, ol1 ol1Var) {
        float f;
        byte b;
        int i;
        int i2;
        TextPaint textPaint;
        int i3;
        int i4;
        ol1 ol1Var2 = ol1Var;
        long[] jArr = ol1Var2.a;
        CharSequence[] charSequenceArr = ol1Var2.c;
        int length = jArr.length;
        int i5 = 0;
        float f2 = 1.0f;
        int i6 = ((sr3) this.l0).l[0] == 1.0f ? 1 : 0;
        int i7 = (i6 + 1) % 2;
        if (length > 2) {
            float f3 = (jArr[1] - jArr[0]) / (this.w - this.x);
            if (f3 < 0.1d) {
                f = f3 / 0.1f;
                b = this.C0;
                if (b != 2) {
                    f2 = 1.0f - this.D0.f;
                } else if (b == 1) {
                    f2 = this.D0.f;
                } else if (b == 3) {
                    f2 = this.D0.f;
                }
                float f4 = f2;
                this.P.setAlpha((int) (ol1Var2.f * 0.1f * f4));
                int measuredHeight = getMeasuredHeight() - this.s;
                int i8 = hh0.r1;
                int i9 = measuredHeight - i8;
                TextPaint textPaint2 = this.R;
                int textSize = (int) (i8 - textPaint2.getTextSize());
                while (i5 < length) {
                    float measuredHeight2 = getMeasuredHeight() - this.s;
                    int i10 = i7;
                    float f5 = ol1Var2.a[i5];
                    float f6 = this.x;
                    int i11 = (int) (measuredHeight2 - (((f5 - f6) / (this.w - f6)) * i9));
                    CharSequence[] charSequenceArr2 = ol1Var2.b;
                    ArrayList arrayList = this.d;
                    if (charSequenceArr2 == null || arrayList.size() <= 0) {
                        i = i9;
                        i2 = textSize;
                        textPaint = textPaint2;
                        i3 = i10;
                    } else {
                        if (charSequenceArr == null || arrayList.size() < 2) {
                            i4 = i10;
                            textPaint2.setColor(ave.u0(ave.Hj, this.a1));
                            textPaint2.setAlpha((int) loa.C(ol1Var2.f, this.f, f4, f));
                        } else {
                            i4 = i10;
                            textPaint2.setColor(((c86) arrayList.get(i4)).m);
                            textPaint2.setAlpha((int) loa.C(ol1Var2.f, ((c86) arrayList.get(i4)).o, f4, f));
                        }
                        i3 = i4;
                        i2 = textSize;
                        i = i9;
                        ol1Var2.a(canvas, 0, i5, hh0.o1, i11 - textSize, textPaint2);
                        textPaint = textPaint2;
                    }
                    if (charSequenceArr != null && arrayList.size() > 1) {
                        int i12 = ((c86) arrayList.get(i6)).m;
                        TextPaint textPaint3 = this.S;
                        textPaint3.setColor(i12);
                        textPaint3.setAlpha((int) loa.C(ol1Var2.f, ((c86) arrayList.get(i6)).o, f4, f));
                        ol1Var2.a(canvas, 1, i5, getMeasuredWidth() - hh0.o1, i11 - i2, textPaint3);
                    }
                    i5++;
                    ol1Var2 = ol1Var;
                    i9 = i;
                    i7 = i3;
                    textSize = i2;
                    textPaint2 = textPaint;
                }
            }
        }
        f = 1.0f;
        b = this.C0;
        if (b != 2) {
        }
        float f42 = f2;
        this.P.setAlpha((int) (ol1Var2.f * 0.1f * f42));
        int measuredHeight3 = getMeasuredHeight() - this.s;
        int i82 = hh0.r1;
        int i92 = measuredHeight3 - i82;
        TextPaint textPaint22 = this.R;
        int textSize2 = (int) (i82 - textPaint22.getTextSize());
        while (i5 < length) {
        }
    }

    @Override // hh0
    public final long r(int i, int i2) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        int size = arrayList.size();
        long j = 0;
        for (int i3 = 0; i3 < size; i3++) {
            long a0 = ((c86) arrayList.get(i3)).n ? (long) (((kl1) ((sr3) this.l0).d.get(i3)).b.a0(i, i2) * ((sr3) this.l0).l[i3]) : 0L;
            if (a0 > j) {
                j = a0;
            }
        }
        return j;
    }

    @Override // hh0
    public final long s(int i, int i2) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        int size = arrayList.size();
        long j = Long.MAX_VALUE;
        for (int i3 = 0; i3 < size; i3++) {
            long l0 = ((c86) arrayList.get(i3)).n ? (int) (((kl1) ((sr3) this.l0).d.get(i3)).b.l0(i, i2) * ((sr3) this.l0).l[i3]) : 2147483647L;
            if (l0 < j) {
                j = l0;
            }
        }
        return j;
    }

    @Override // hh0
    public final void t() {
        this.T0 = true;
        super.t();
    }
}
