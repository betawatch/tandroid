// default package

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ooa extends gh0 {
    public long[] H1;

    public ooa(Context context, ave aveVar) {
        super(context, aveVar);
        this.A0 = true;
        this.B0 = true;
    }

    @Override // gh0
    public final void C(int i, int i2) {
        int b;
        el1 el1Var = this.l0;
        if (el1Var != null) {
            int i3 = this.w0;
            float f = this.K0;
            float f2 = (this.k0.k * f) - gh0.o1;
            noa noaVar = (noa) el1Var;
            float[] fArr = noaVar.b;
            float f3 = (i + f2) / (f - (fArr.length < 2 ? 1.0f : fArr[1] * f));
            if (f3 < 0.0f) {
                this.w0 = 0;
                b = 0;
            } else if (f3 > 1.0f) {
                b = noaVar.a.length - 1;
                this.w0 = b;
            } else {
                b = noaVar.b(f3, this.J, this.K);
                this.w0 = b;
                int i4 = this.K;
                if (b > i4) {
                    this.w0 = i4;
                    b = i4;
                }
                int i5 = this.J;
                if (b < i5) {
                    this.w0 = i5;
                    b = i5;
                }
            }
            if (i3 != b) {
                this.y0 = true;
                c(true);
                x(f2);
                eh0 eh0Var = this.U0;
                if (eh0Var != null) {
                    getSelectedDate();
                    gza gzaVar = (gza) ((mr9) eh0Var).b;
                    gzaVar.f();
                    gzaVar.b.x0.d(false, false);
                }
                invalidate();
                B();
            }
        }
    }

    @Override // gh0
    public final void K() {
        if (gh0.F1) {
            int length = ((noa) this.l0).a.length;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            long j = 0;
            for (int i = 0; i < length; i++) {
                long j2 = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    poa poaVar = (poa) arrayList.get(i2);
                    if (poaVar.n) {
                        j2 += poaVar.a.a[i];
                    }
                }
                if (j2 > j) {
                    j = j2;
                }
            }
            if (j > 0) {
                float f = j;
                if (f != this.p0) {
                    this.p0 = f;
                    Animator animator = this.h0;
                    if (animator != null) {
                        animator.cancel();
                    }
                    ValueAnimator e = gh0.e(this.n0, this.p0, new uf0(this, (byte) 13));
                    this.h0 = e;
                    e.start();
                }
            }
        }
    }

    @Override // gh0
    public float getMinDistance() {
        return 0.1f;
    }

    @Override // gh0
    public final x56 h(dl1 dl1Var) {
        return new poa(dl1Var, this.a1);
    }

    @Override // gh0
    public final void k(Canvas canvas) {
        float f;
        float f2;
        ArrayList arrayList;
        float f3;
        float f4;
        int i;
        float f5;
        float f6;
        int i2;
        int i3;
        Canvas canvas2 = canvas;
        el1 el1Var = this.l0;
        if (el1Var == null) {
            return;
        }
        float f7 = this.J0;
        kl1 kl1Var = this.k0;
        float f8 = kl1Var.l;
        float f9 = kl1Var.k;
        float f10 = f7 / (f8 - f9);
        float f11 = gh0.o1;
        float f12 = (f9 * f10) - f11;
        float[] fArr = ((noa) el1Var).b;
        if (fArr.length < 2) {
            f2 = 1.0f;
            f = 1.0f;
        } else {
            float f13 = fArr[1];
            float f14 = f13 * f10;
            f = (f10 - f14) * f13;
            f2 = f14;
        }
        int i4 = ((int) (f11 / f2)) + 1;
        int i5 = 0;
        int max = Math.max(0, (this.J - i4) - 2);
        int min = Math.min(((noa) this.l0).b.length - 1, this.K + i4 + 2);
        int i6 = 0;
        while (true) {
            arrayList = this.d;
            if (i6 >= arrayList.size()) {
                break;
            }
            ((x56) arrayList.get(i6)).j = 0;
            i6++;
        }
        canvas2.save();
        byte b = this.C0;
        float f15 = 0.0f;
        if (b == 2) {
            this.j0 = true;
            this.z0 = 0.0f;
            y9f y9fVar = this.D0;
            float f16 = y9fVar.f;
            f4 = 1.0f - f16;
            f3 = 2.0f;
            canvas2.scale((f16 * 2.0f) + 1.0f, 1.0f, y9fVar.d, y9fVar.e);
        } else {
            f3 = 2.0f;
            if (b == 1) {
                y9f y9fVar2 = this.D0;
                float f17 = y9fVar2.f;
                canvas2.scale(f17, 1.0f, y9fVar2.d, y9fVar2.e);
                f4 = f17;
            } else {
                f4 = b == 3 ? this.D0.f : 1.0f;
            }
        }
        boolean z = this.w0 >= 0 && this.y0;
        while (true) {
            i = gh0.r1;
            if (max > min) {
                break;
            }
            if (this.w0 == max && z) {
                f6 = f15;
            } else {
                int i7 = i5;
                float f18 = f15;
                f6 = f18;
                while (i7 < arrayList.size()) {
                    x56 x56Var = (x56) arrayList.get(i7);
                    if (x56Var.n || x56Var.o != f6) {
                        long[] jArr = x56Var.a.a;
                        float f19 = (((f10 - f2) * ((noa) this.l0).b[max]) + (f2 / f3)) - f12;
                        i2 = min;
                        i3 = max;
                        float measuredHeight = (jArr[i3] / this.w) * ((getMeasuredHeight() - this.s) - i) * x56Var.o;
                        float measuredHeight2 = (getMeasuredHeight() - this.s) - measuredHeight;
                        float[] fArr2 = x56Var.k;
                        int i8 = x56Var.j;
                        int i9 = i8 + 1;
                        x56Var.j = i9;
                        fArr2[i8] = f19;
                        int i10 = i8 + 2;
                        x56Var.j = i10;
                        fArr2[i9] = measuredHeight2 - f18;
                        int i11 = i8 + 3;
                        x56Var.j = i11;
                        fArr2[i10] = f19;
                        x56Var.j = i8 + 4;
                        fArr2[i11] = (getMeasuredHeight() - this.s) - f18;
                        f18 += measuredHeight;
                    } else {
                        i2 = min;
                        i3 = max;
                    }
                    i7++;
                    min = i2;
                    max = i3;
                }
            }
            max++;
            min = min;
            f15 = f6;
            i5 = 0;
        }
        float f20 = f15;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            poa poaVar = (poa) arrayList.get(i12);
            Paint paint = (z || this.j0) ? poaVar.q : poaVar.c;
            if (z) {
                f5 = 255.0f;
                poaVar.q.setColor(im2.f(this.z0, poaVar.m, poaVar.r));
            } else {
                f5 = 255.0f;
            }
            if (this.j0) {
                poaVar.q.setColor(im2.f(1.0f, poaVar.m, poaVar.r));
            }
            paint.setAlpha((int) (f4 * f5));
            paint.setStrokeWidth(f);
            canvas2.drawLines(poaVar.k, 0, poaVar.j, paint);
        }
        if (z) {
            int i13 = 0;
            float f21 = f20;
            while (i13 < arrayList.size()) {
                x56 x56Var2 = (x56) arrayList.get(i13);
                boolean z2 = x56Var2.n;
                Paint paint2 = x56Var2.c;
                if (z2 || x56Var2.o != f20) {
                    long[] jArr2 = x56Var2.a.a;
                    float f22 = (((f10 - f2) * ((noa) this.l0).b[this.w0]) + (f2 / f3)) - f12;
                    float measuredHeight3 = (jArr2[r15] / this.w) * ((getMeasuredHeight() - this.s) - i) * x56Var2.o;
                    paint2.setStrokeWidth(f);
                    paint2.setAlpha((int) (f4 * 255.0f));
                    canvas2.drawLine(f22, ((getMeasuredHeight() - this.s) - measuredHeight3) - f21, f22, (getMeasuredHeight() - this.s) - f21, paint2);
                    f21 += measuredHeight3;
                }
                i13++;
                canvas2 = canvas;
            }
        }
        canvas.restore();
    }

    @Override // gh0
    public final void n(Canvas canvas) {
        el1 el1Var;
        float f;
        float f2;
        boolean z;
        el1 el1Var2 = this.l0;
        if (el1Var2 != null) {
            int length = ((noa) el1Var2).b.length;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((x56) arrayList.get(i2)).j = 0;
            }
            boolean z2 = true;
            int f3 = dja.f(length, 200.0f, 1);
            long[] jArr = this.H1;
            if (jArr == null || jArr.length < size) {
                this.H1 = new long[size];
            }
            int i3 = 0;
            while (true) {
                el1Var = this.l0;
                if (i3 >= length) {
                    break;
                }
                float f4 = ((noa) el1Var).b[i3] * this.G0;
                int i4 = i;
                while (true) {
                    f = 0.0f;
                    if (i4 >= size) {
                        break;
                    }
                    x56 x56Var = (x56) arrayList.get(i4);
                    if (x56Var.n || x56Var.o != 0.0f) {
                        long j = x56Var.a.a[i3];
                        long[] jArr2 = this.H1;
                        if (j > jArr2[i4]) {
                            jArr2[i4] = j;
                        }
                    }
                    i4++;
                }
                if (i3 % f3 == 0) {
                    int i5 = i;
                    float f5 = 0.0f;
                    while (i5 < size) {
                        x56 x56Var2 = (x56) arrayList.get(i5);
                        if (x56Var2.n || x56Var2.o != f) {
                            float f6 = gh0.F1 ? this.n0 : ((noa) this.l0).e;
                            long[] jArr3 = this.H1;
                            boolean z3 = z2;
                            f2 = f4;
                            float f7 = (jArr3[i5] / f6) * x56Var2.o;
                            float f8 = this.F0;
                            float f9 = f7 * f8;
                            float[] fArr = x56Var2.k;
                            int i6 = x56Var2.j;
                            z = z3;
                            int i7 = i6 + 1;
                            x56Var2.j = i7;
                            fArr[i6] = f2;
                            int i8 = i6 + 2;
                            x56Var2.j = i8;
                            fArr[i7] = (f8 - f9) - f5;
                            int i9 = i6 + 3;
                            x56Var2.j = i9;
                            fArr[i8] = f2;
                            x56Var2.j = i6 + 4;
                            fArr[i9] = f8 - f5;
                            f5 += f9;
                            jArr3[i5] = 0;
                        } else {
                            z = z2;
                            f2 = f4;
                        }
                        i5++;
                        f4 = f2;
                        z2 = z;
                        f = 0.0f;
                    }
                }
                i3++;
                z2 = z2;
                i = 0;
            }
            boolean z4 = z2;
            float[] fArr2 = ((noa) el1Var).b;
            float f10 = fArr2.length < 2 ? 1.0f : this.G0 * fArr2[z4 ? 1 : 0];
            for (int i10 = 0; i10 < size; i10++) {
                x56 x56Var3 = (x56) arrayList.get(i10);
                Paint paint = x56Var3.c;
                paint.setStrokeWidth(f3 * f10);
                paint.setAlpha(jq7.d4);
                canvas.drawLines(x56Var3.k, 0, x56Var3.j, paint);
            }
        }
    }

    @Override // gh0, android.view.View
    public final void onDraw(Canvas canvas) {
        F();
        k(canvas);
        i(canvas);
        ArrayList arrayList = this.b;
        this.q0 = arrayList.size();
        int i = 0;
        while (true) {
            this.r0 = i;
            int i2 = this.r0;
            if (i2 >= this.q0) {
                j(canvas);
                m(canvas);
                super.onDraw(canvas);
                return;
            } else {
                l(canvas, (hl1) arrayList.get(i2));
                p(canvas, (hl1) arrayList.get(this.r0));
                i = this.r0 + 1;
            }
        }
    }

    @Override // gh0
    public final long r(int i, int i2) {
        return ((noa) this.l0).m.W(i, i2);
    }

    @Override // gh0
    public final void u() {
        super.u();
        this.n0 = 0.0f;
        int length = ((noa) this.l0).a.length;
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < size; i2++) {
                poa poaVar = (poa) arrayList.get(i2);
                if (poaVar.n) {
                    j += poaVar.a.a[i];
                }
            }
            float f = j;
            if (f > this.n0) {
                this.n0 = f;
            }
        }
    }

    @Override // gh0
    public final void z() {
        int length = ((dl1) ((noa) this.l0).d.get(0)).a.length;
        int size = ((noa) this.l0).d.size();
        ((noa) this.l0).l = new long[length];
        int i = 0;
        while (true) {
            el1 el1Var = this.l0;
            if (i >= length) {
                ((noa) el1Var).m = new u38(((noa) el1Var).l);
                super.z();
                return;
            }
            ((noa) el1Var).l[i] = 0;
            for (int i2 = 0; i2 < size; i2++) {
                if (((poa) this.d.get(i2)).n) {
                    el1 el1Var2 = this.l0;
                    long[] jArr = ((noa) el1Var2).l;
                    jArr[i] = jArr[i] + ((dl1) ((noa) el1Var2).d.get(i2)).a[i];
                }
            }
            i++;
        }
    }

    @Override // gh0
    public final void o(Canvas canvas) {
    }
}
