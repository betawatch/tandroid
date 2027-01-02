// default package

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.TextPaint;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jq3 extends gh0 {
    @Override // gh0
    public final void K() {
        if (gh0.F1) {
            ArrayList arrayList = this.d;
            int i = 0;
            if (((x56) arrayList.get(0)).n) {
                super.K();
                return;
            }
            int size = arrayList.size();
            long j = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                x56 x56Var = (x56) obj;
                if (x56Var.n) {
                    long j2 = x56Var.a.e;
                    if (j2 > j) {
                        j = j2;
                    }
                }
            }
            if (arrayList.size() > 1) {
                j = (long) (j * ((iq3) this.l0).l[1]);
            }
            if (j > 0) {
                float f = j;
                if (f != this.p0) {
                    this.p0 = f;
                    Animator animator = this.h0;
                    if (animator != null) {
                        animator.cancel();
                    }
                    ValueAnimator e = gh0.e(this.n0, this.p0, new uf0(this, (byte) 4));
                    this.h0 = e;
                    e.start();
                }
            }
        }
    }

    @Override // gh0
    public final hl1 f(long j, int i, long j2) {
        float[] fArr = ((iq3) this.l0).l;
        float f = 1.0f;
        if (fArr.length >= 2) {
            f = fArr[fArr[0] == 1.0f ? (char) 1 : (char) 0];
        }
        return new hl1(j, j2, this.T0, f, i, this.R, this.S);
    }

    @Override // gh0
    public final x56 h(dl1 dl1Var) {
        return new x56(dl1Var, false, this.a1);
    }

    @Override // gh0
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
        int i5 = gh0.u1;
        int i6 = measuredHeight - i5;
        int measuredHeight2 = (getMeasuredHeight() - this.F0) - i5;
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        if (this.l0 != null) {
            int i7 = 0;
            while (i7 < size) {
                x56 x56Var = (x56) arrayList3.get(i7);
                boolean z2 = x56Var.n;
                float[] fArr = x56Var.l;
                Paint paint = x56Var.b;
                float f2 = 0.0f;
                if (z2 || x56Var.o != 0.0f) {
                    x56Var.e.reset();
                    int length = ((iq3) this.l0).b.length;
                    long[] jArr = x56Var.a.a;
                    x56Var.f.reset();
                    int i8 = 0;
                    int i9 = 0;
                    while (true) {
                        z = gh0.E1;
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
                            iq3 iq3Var = (iq3) this.l0;
                            i3 = i6;
                            float f4 = this.G0 * iq3Var.b[i8];
                            if (gh0.F1) {
                                arrayList2 = arrayList3;
                                f = this.n0;
                                i4 = measuredHeight2;
                            } else {
                                arrayList2 = arrayList3;
                                i4 = measuredHeight2;
                                f = iq3Var.e;
                            }
                            float f5 = (1.0f - ((j * iq3Var.l[i7]) / f)) * (i3 - i4);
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
                                Path path = x56Var.e;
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
                    x56Var.j = i9;
                    if (x56Var.n || x56Var.o != f6) {
                        paint.setAlpha((int) (x56Var.o * 255.0f));
                        if (z) {
                            canvas.drawLines(fArr, 0, x56Var.j, paint);
                        } else {
                            canvas.drawPath(x56Var.e, paint);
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

    @Override // gh0
    public final void o(Canvas canvas) {
        int i = this.w0;
        if (i < 0 || !this.y0) {
            return;
        }
        int i2 = (int) (this.r * this.z0);
        float f = this.J0;
        kl1 kl1Var = this.k0;
        float f2 = kl1Var.l;
        float f3 = kl1Var.k;
        float f4 = f / (f2 - f3);
        float f5 = (((iq3) this.l0).b[i] * f4) - ((f3 * f4) - gh0.o1);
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
            x56 x56Var = (x56) arrayList.get(i4);
            boolean z = x56Var.n;
            Paint paint2 = x56Var.d;
            if (z || x56Var.o != 0.0f) {
                float f6 = x56Var.a.a[this.w0] * ((iq3) this.l0).l[this.r0];
                float f7 = this.x;
                float measuredHeight = (getMeasuredHeight() - this.s) - (((f6 - f7) / (this.w - f7)) * ((getMeasuredHeight() - this.s) - gh0.r1));
                paint2.setAlpha((int) (x56Var.o * 255.0f * this.z0));
                int i5 = (int) (x56Var.o * 255.0f * this.z0);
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
    @Override // gh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(Canvas canvas, hl1 hl1Var) {
        float f;
        byte b;
        int i;
        int i2;
        TextPaint textPaint;
        int i3;
        int i4;
        hl1 hl1Var2 = hl1Var;
        long[] jArr = hl1Var2.a;
        CharSequence[] charSequenceArr = hl1Var2.c;
        int length = jArr.length;
        int i5 = 0;
        float f2 = 1.0f;
        int i6 = ((iq3) this.l0).l[0] == 1.0f ? 1 : 0;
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
                this.P.setAlpha((int) (hl1Var2.f * 0.1f * f4));
                int measuredHeight = getMeasuredHeight() - this.s;
                int i8 = gh0.r1;
                int i9 = measuredHeight - i8;
                TextPaint textPaint2 = this.R;
                int textSize = (int) (i8 - textPaint2.getTextSize());
                while (i5 < length) {
                    float measuredHeight2 = getMeasuredHeight() - this.s;
                    int i10 = i7;
                    float f5 = hl1Var2.a[i5];
                    float f6 = this.x;
                    int i11 = (int) (measuredHeight2 - (((f5 - f6) / (this.w - f6)) * i9));
                    CharSequence[] charSequenceArr2 = hl1Var2.b;
                    ArrayList arrayList = this.d;
                    if (charSequenceArr2 == null || arrayList.size() <= 0) {
                        i = i9;
                        i2 = textSize;
                        textPaint = textPaint2;
                        i3 = i10;
                    } else {
                        if (charSequenceArr == null || arrayList.size() < 2) {
                            i4 = i10;
                            textPaint2.setColor(eve.u0(eve.Hj, this.a1));
                            textPaint2.setAlpha((int) dja.B(hl1Var2.f, this.f, f4, f));
                        } else {
                            i4 = i10;
                            textPaint2.setColor(((x56) arrayList.get(i4)).m);
                            textPaint2.setAlpha((int) dja.B(hl1Var2.f, ((x56) arrayList.get(i4)).o, f4, f));
                        }
                        i3 = i4;
                        i2 = textSize;
                        i = i9;
                        hl1Var2.a(canvas, 0, i5, gh0.o1, i11 - textSize, textPaint2);
                        textPaint = textPaint2;
                    }
                    if (charSequenceArr != null && arrayList.size() > 1) {
                        int i12 = ((x56) arrayList.get(i6)).m;
                        TextPaint textPaint3 = this.S;
                        textPaint3.setColor(i12);
                        textPaint3.setAlpha((int) dja.B(hl1Var2.f, ((x56) arrayList.get(i6)).o, f4, f));
                        hl1Var2.a(canvas, 1, i5, getMeasuredWidth() - gh0.o1, i11 - i2, textPaint3);
                    }
                    i5++;
                    hl1Var2 = hl1Var;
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
        this.P.setAlpha((int) (hl1Var2.f * 0.1f * f42));
        int measuredHeight3 = getMeasuredHeight() - this.s;
        int i82 = gh0.r1;
        int i92 = measuredHeight3 - i82;
        TextPaint textPaint22 = this.R;
        int textSize2 = (int) (i82 - textPaint22.getTextSize());
        while (i5 < length) {
        }
    }

    @Override // gh0
    public final long r(int i, int i2) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        int size = arrayList.size();
        long j = 0;
        for (int i3 = 0; i3 < size; i3++) {
            long W = ((x56) arrayList.get(i3)).n ? (long) (((dl1) ((iq3) this.l0).d.get(i3)).b.W(i, i2) * ((iq3) this.l0).l[i3]) : 0L;
            if (W > j) {
                j = W;
            }
        }
        return j;
    }

    @Override // gh0
    public final long s(int i, int i2) {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        int size = arrayList.size();
        long j = Long.MAX_VALUE;
        for (int i3 = 0; i3 < size; i3++) {
            long a0 = ((x56) arrayList.get(i3)).n ? (int) (((dl1) ((iq3) this.l0).d.get(i3)).b.a0(i, i2) * ((iq3) this.l0).l[i3]) : 2147483647L;
            if (a0 < j) {
                j = a0;
            }
        }
        return j;
    }

    @Override // gh0
    public final void t() {
        this.T0 = true;
        super.t();
    }
}
