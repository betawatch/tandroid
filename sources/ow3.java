// default package

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ow3 extends ji0 {
    @Override // ji0
    public final void K() {
        if (ji0.F1) {
            ArrayList arrayList = this.d;
            int i = 0;
            if (((sh6) arrayList.get(0)).n) {
                super.K();
                return;
            }
            int size = arrayList.size();
            long j = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                sh6 sh6Var = (sh6) obj;
                if (sh6Var.n) {
                    long j2 = sh6Var.a.e;
                    if (j2 > j) {
                        j = j2;
                    }
                }
            }
            if (arrayList.size() > 1) {
                j = (long) (j * ((nw3) this.l0).l[1]);
            }
            if (j > 0) {
                float f = j;
                if (f != this.p0) {
                    this.p0 = f;
                    Animator animator = this.h0;
                    if (animator != null) {
                        animator.cancel();
                    }
                    ValueAnimator e = ji0.e(this.n0, this.p0, new xg0(this, (byte) 4));
                    this.h0 = e;
                    e.start();
                }
            }
        }
    }

    @Override // ji0
    public final vn1 f(long j, int i, long j2) {
        float[] fArr = ((nw3) this.l0).l;
        float f = 1.0f;
        if (fArr.length >= 2) {
            f = fArr[fArr[0] == 1.0f ? (char) 1 : (char) 0];
        }
        return new vn1(j, j2, this.T0, f, i, this.R, this.S);
    }

    @Override // ji0
    public final sh6 h(rn1 rn1Var) {
        return new sh6(rn1Var, false, this.a1);
    }

    @Override // ji0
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
        int i5 = ji0.u1;
        int i6 = measuredHeight - i5;
        int measuredHeight2 = (getMeasuredHeight() - this.F0) - i5;
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        if (this.l0 != null) {
            int i7 = 0;
            while (i7 < size) {
                sh6 sh6Var = (sh6) arrayList3.get(i7);
                boolean z2 = sh6Var.n;
                float[] fArr = sh6Var.l;
                Paint paint = sh6Var.b;
                float f2 = 0.0f;
                if (z2 || sh6Var.o != 0.0f) {
                    sh6Var.e.reset();
                    int length = ((nw3) this.l0).b.length;
                    long[] jArr = sh6Var.a.a;
                    sh6Var.f.reset();
                    int i8 = 0;
                    int i9 = 0;
                    while (true) {
                        z = ji0.E1;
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
                            nw3 nw3Var = (nw3) this.l0;
                            i3 = i6;
                            float f4 = this.G0 * nw3Var.b[i8];
                            if (ji0.F1) {
                                arrayList2 = arrayList3;
                                f = this.n0;
                                i4 = measuredHeight2;
                            } else {
                                arrayList2 = arrayList3;
                                i4 = measuredHeight2;
                                f = nw3Var.e;
                            }
                            float f5 = (1.0f - ((j * nw3Var.l[i7]) / f)) * (i3 - i4);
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
                                Path path = sh6Var.e;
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
                    sh6Var.j = i9;
                    if (sh6Var.n || sh6Var.o != f6) {
                        paint.setAlpha((int) (sh6Var.o * 255.0f));
                        if (z) {
                            canvas.drawLines(fArr, 0, sh6Var.j, paint);
                        } else {
                            canvas.drawPath(sh6Var.e, paint);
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

    @Override // ji0
    public final void o(Canvas canvas) {
        int i = this.w0;
        if (i < 0 || !this.y0) {
            return;
        }
        int i2 = (int) (this.r * this.z0);
        float f = this.J0;
        yn1 yn1Var = this.k0;
        float f2 = yn1Var.l;
        float f3 = yn1Var.k;
        float f4 = f / (f2 - f3);
        float f5 = (((nw3) this.l0).b[i] * f4) - ((f3 * f4) - ji0.o1);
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
            sh6 sh6Var = (sh6) arrayList.get(i4);
            boolean z = sh6Var.n;
            Paint paint2 = sh6Var.d;
            if (z || sh6Var.o != 0.0f) {
                float f6 = sh6Var.a.a[this.w0] * ((nw3) this.l0).l[this.r0];
                float f7 = this.x;
                float measuredHeight = (getMeasuredHeight() - this.s) - (((f6 - f7) / (this.w - f7)) * ((getMeasuredHeight() - this.s) - ji0.r1));
                paint2.setAlpha((int) (sh6Var.o * 255.0f * this.z0));
                int i5 = (int) (sh6Var.o * 255.0f * this.z0);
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
    @Override // ji0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(Canvas canvas, vn1 vn1Var) {
        float f;
        byte b;
        int i;
        int i2;
        TextPaint textPaint;
        int i3;
        int i4;
        vn1 vn1Var2 = vn1Var;
        long[] jArr = vn1Var2.a;
        CharSequence[] charSequenceArr = vn1Var2.c;
        int length = jArr.length;
        int i5 = 0;
        float f2 = 1.0f;
        int i6 = ((nw3) this.l0).l[0] == 1.0f ? 1 : 0;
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
                this.P.setAlpha((int) (vn1Var2.f * 0.1f * f4));
                int measuredHeight = getMeasuredHeight() - this.s;
                int i8 = ji0.r1;
                int i9 = measuredHeight - i8;
                TextPaint textPaint2 = this.R;
                int textSize = (int) (i8 - textPaint2.getTextSize());
                while (i5 < length) {
                    float measuredHeight2 = getMeasuredHeight() - this.s;
                    int i10 = i7;
                    float f5 = vn1Var2.a[i5];
                    float f6 = this.x;
                    int i11 = (int) (measuredHeight2 - (((f5 - f6) / (this.w - f6)) * i9));
                    CharSequence[] charSequenceArr2 = vn1Var2.b;
                    ArrayList arrayList = this.d;
                    if (charSequenceArr2 == null || arrayList.size() <= 0) {
                        i = i9;
                        i2 = textSize;
                        textPaint = textPaint2;
                        i3 = i10;
                    } else {
                        if (charSequenceArr == null || arrayList.size() < 2) {
                            i4 = i10;
                            textPaint2.setColor(d7c.u0(d7c.Hj, this.a1));
                            textPaint2.setAlpha((int) bxb.C(vn1Var2.f, this.f, f4, f));
                        } else {
                            i4 = i10;
                            textPaint2.setColor(((sh6) arrayList.get(i4)).m);
                            textPaint2.setAlpha((int) bxb.C(vn1Var2.f, ((sh6) arrayList.get(i4)).o, f4, f));
                        }
                        i3 = i4;
                        i2 = textSize;
                        i = i9;
                        vn1Var2.a(canvas, 0, i5, ji0.o1, i11 - textSize, textPaint2);
                        textPaint = textPaint2;
                    }
                    if (charSequenceArr != null && arrayList.size() > 1) {
                        int i12 = ((sh6) arrayList.get(i6)).m;
                        TextPaint textPaint3 = this.S;
                        textPaint3.setColor(i12);
                        textPaint3.setAlpha((int) bxb.C(vn1Var2.f, ((sh6) arrayList.get(i6)).o, f4, f));
                        vn1Var2.a(canvas, 1, i5, getMeasuredWidth() - ji0.o1, i11 - i2, textPaint3);
                    }
                    i5++;
                    vn1Var2 = vn1Var;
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
        this.P.setAlpha((int) (vn1Var2.f * 0.1f * f42));
        int measuredHeight3 = getMeasuredHeight() - this.s;
        int i82 = ji0.r1;
        int i92 = measuredHeight3 - i82;
        TextPaint textPaint22 = this.R;
        int textSize2 = (int) (i82 - textPaint22.getTextSize());
        while (i5 < length) {
        }
    }

    @Override // ji0
    public final long r(int i, int i2) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        int size = arrayList.size();
        long j = 0;
        for (int i3 = 0; i3 < size; i3++) {
            long t = ((sh6) arrayList.get(i3)).n ? (long) (((rn1) ((nw3) this.l0).d.get(i3)).b.t(i, i2) * ((nw3) this.l0).l[i3]) : 0L;
            if (t > j) {
                j = t;
            }
        }
        return j;
    }

    @Override // ji0
    public final long s(int i, int i2) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        int size = arrayList.size();
        long j = Long.MAX_VALUE;
        for (int i3 = 0; i3 < size; i3++) {
            long v = ((sh6) arrayList.get(i3)).n ? (int) (((rn1) ((nw3) this.l0).d.get(i3)).b.v(i, i2) * ((nw3) this.l0).l[i3]) : 2147483647L;
            if (v < j) {
                j = v;
            }
        }
        return j;
    }

    @Override // ji0
    public final void t() {
        this.T0 = true;
        super.t();
    }
}
