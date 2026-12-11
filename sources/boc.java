// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class boc {
    public static Paint Q;
    public static Paint R;
    public static int S;
    public static float[] T;
    private static Path U;
    public int A;
    public final fn D;
    public float E;
    public ArrayList F;
    public CharSequence G;
    public long H;
    public StaticLayout[] K;
    public TextPaint L;
    public int N;
    public long O;
    public float a;
    public int h;
    public int i;
    public aoc j;
    public int k;
    public int l;
    public int m;
    public int n;
    public float p;
    public boolean q;
    public float s;
    public float t;
    public long u;
    public final View v;
    public float y;
    public int z;
    public int b = 0;
    public float c = 0.0f;
    public int d = 0;
    public int e = 0;
    public boolean f = false;
    public boolean g = false;
    public final RectF o = new RectF();
    public float r = 1.0f;
    public final int w = am.M(4.0f);
    public final int x = am.M(2.0f);
    public int B = 0;
    public float C = 1.0f;
    public float I = 0.0f;
    public int J = -1;
    public float M = 1.0f;
    public float P = -1.0f;

    public boc(View view) {
        if (Q == null) {
            Q = new Paint(1);
            Paint paint = new Paint(1);
            R = paint;
            paint.setStyle(Paint.Style.STROKE);
            R.setColor(-16777216);
            R.setStrokeWidth(1.0f);
        }
        this.v = view;
        S = am.M(24.0f);
        this.t = am.M(6.0f);
        this.D = new fn(0.0f, view, 0L, 300L, r63.h);
    }

    public static void g(float f, int i) {
        if (f < 1.0f) {
            i = vo2.o(i, (int) (Color.alpha(i) * f));
        }
        Q.setColor(i);
    }

    public final void a(Canvas canvas, View view) {
        float f;
        float f2;
        float f3;
        int i;
        float f4;
        float f5;
        float f6;
        float f7;
        char c;
        int i2;
        float U1 = am.U1(S / 2.0f, 0.0f, this.y) + this.z;
        RectF rectF = this.o;
        rectF.left = U1;
        int i3 = this.i;
        int i4 = this.w;
        rectF.top = am.U1((i3 - i4) / 2.0f, (i3 - am.M(3.0f)) - this.x, this.y);
        int i5 = this.i;
        rectF.bottom = am.U1((i5 + i4) / 2.0f, i5 - am.M(3.0f), this.y);
        float f8 = this.b;
        float min = Math.min(this.c, f8);
        this.c = min;
        float U12 = am.U1(min, f8, 0.5f);
        this.c = U12;
        float abs = Math.abs(f8 - U12);
        View view2 = this.v;
        if (abs > 0.005f) {
            view2.invalidate();
        }
        float f9 = this.c;
        float f10 = this.C;
        if (f10 != 1.0f) {
            float f11 = f10 + 0.07272727f;
            this.C = f11;
            if (f11 >= 1.0f) {
                this.C = 1.0f;
            } else {
                view.invalidate();
                float interpolation = r63.f.getInterpolation(this.C);
                f9 = (f9 * interpolation) + ((1.0f - interpolation) * this.B);
            }
        }
        float e = this.D.e(false, 0.0f);
        if (this.f) {
            e = 0.0f;
        }
        rectF.right = am.U1(this.h - (S / 2.0f), view2.getWidth() - (this.z * 2.0f), this.y) + this.z;
        g(1.0f - this.y, this.k);
        b(canvas, rectF, Q);
        float f12 = this.r;
        if (f12 != 1.0f) {
            float f13 = f12 + 0.16f;
            this.r = f13;
            if (f13 > 1.0f) {
                this.r = 1.0f;
            } else {
                view2.invalidate();
            }
        }
        boolean z = this.q;
        float f14 = this.p;
        if (z) {
            if (f14 > 0.0f) {
                f = 2.0f;
                rectF.right = am.U1((f14 * (this.h - r14)) + (S / 2.0f), view2.getWidth() - (this.z * 2.0f), this.y) + this.z;
                g((1.0f - this.r) * (1.0f - this.y), this.l);
                b(canvas, rectF, Q);
            } else {
                f = 2.0f;
            }
            float f15 = this.s;
            if (f15 > 0.0f) {
                rectF.right = am.U1((f15 * (this.h - r13)) + (S / f), view2.getWidth() - (this.z * f), this.y) + this.z;
                g(1.0f - this.y, this.l);
                b(canvas, rectF, Q);
            }
        } else {
            f = 2.0f;
            float f16 = this.r;
            float f17 = (this.s * f16) + ((1.0f - f16) * f14);
            if (f17 > 0.0f) {
                rectF.right = am.U1((f17 * (this.h - r12)) + (S / 2.0f), view2.getWidth() - (this.z * 2.0f), this.y) + this.z;
                g(1.0f - this.y, this.l);
                b(canvas, rectF, Q);
            }
        }
        float M = am.M(this.f ? 8.0f : 6.0f);
        if (this.t != M) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            f2 = 3.0f;
            f3 = e;
            long j = elapsedRealtime - this.u;
            this.u = elapsedRealtime;
            if (j > 18) {
                j = 16;
            }
            float f18 = this.t;
            i = 0;
            if (f18 < M) {
                float B = j10.B(j, 60.0f, am.M(1.0f), f18);
                this.t = B;
                if (B > M) {
                    this.t = M;
                }
            } else {
                float x = gp9.x(j, 60.0f, am.M(1.0f), f18);
                this.t = x;
                if (x < M) {
                    this.t = M;
                }
            }
            view2.invalidate();
        } else {
            f2 = 3.0f;
            f3 = e;
            i = 0;
        }
        float U13 = am.U1(this.t, 0.0f, this.y);
        if (f3 > 0.0f) {
            float f19 = rectF.left;
            f4 = 0.2f;
            f5 = 8.0f;
            float U14 = am.U1((S / f) + (this.h - r14), view2.getWidth() - (this.z * f), this.y) + this.z;
            rectF.right = U14;
            rectF.left = am.U1(f19, U14, 1.0f - f3);
            if (this.y > 0.0f && rectF.width() > 0.0f) {
                R.setAlpha((int) (this.y * 255.0f * 0.2f));
                b(canvas, rectF, R);
            }
            g(1.0f, vo2.f(this.y, this.n, this.A));
            b(canvas, rectF, Q);
            rectF.left = f19;
            g(1.0f - this.y, vo2.f(this.y, this.m, c() == 0.0f ? i : this.A));
            canvas.drawCircle(am.U1((S / f) + this.E, (this.E / (this.h - S)) * (view2.getWidth() - (this.z * f)), this.y) + this.z, rectF.centerY(), U13 * f3, Q);
        } else {
            f4 = 0.2f;
            f5 = 8.0f;
        }
        float f20 = this.z;
        float f21 = S / f;
        if (this.f) {
            f9 = this.d;
        }
        rectF.right = am.U1(f21 + f9, c() * (view2.getWidth() - (this.z * f)), this.y) + f20;
        if (this.y > 0.0f && rectF.width() > 0.0f) {
            R.setAlpha((int) (this.y * 255.0f * f4));
            b(canvas, rectF, R);
        }
        g(1.0f, vo2.f(this.y, this.n, this.A));
        b(canvas, rectF, Q);
        g(1.0f - this.y, vo2.f(this.y, this.m, c() == 0.0f ? i : this.A));
        canvas.drawCircle(rectF.right, rectF.centerY(), (1.0f - f3) * U13, Q);
        ArrayList arrayList = this.F;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        float f22 = ((this.f || this.g) ? this.d : this.c) / (this.h - S);
        int size = this.F.size() - 1;
        while (true) {
            if (size < 0) {
                size = -1;
                break;
            } else if (((Float) ((Pair) this.F.get(size)).first).floatValue() - 0.001f <= f22) {
                break;
            } else {
                size--;
            }
        }
        if (this.K == null) {
            this.K = new StaticLayout[2];
        }
        float U15 = am.U1(S / f, 0.0f, this.y) + this.z;
        float U16 = am.U1(this.h - (S / f), view2.getWidth() - (this.z * f), this.y) + this.z;
        float f23 = (this.h - (S / f)) + this.z;
        float abs2 = Math.abs(U15 - f23) - am.M(16.0f);
        float f24 = this.P;
        if (f24 <= 0.0f || Math.abs(f24 - abs2) <= 0.01f) {
            f6 = 255.0f;
            f7 = f2;
        } else {
            StaticLayout[] staticLayoutArr = this.K;
            StaticLayout staticLayout = staticLayoutArr[i];
            if (staticLayout != null) {
                f7 = f2;
                CharSequence text = staticLayout.getText();
                f6 = 255.0f;
                staticLayoutArr[i] = d((int) abs2, text);
            } else {
                f6 = 255.0f;
                f7 = f2;
            }
            StaticLayout[] staticLayoutArr2 = this.K;
            StaticLayout staticLayout2 = staticLayoutArr2[1];
            if (staticLayout2 != null) {
                staticLayoutArr2[1] = d((int) abs2, staticLayout2.getText());
            }
        }
        this.P = abs2;
        if (size != this.J) {
            StaticLayout[] staticLayoutArr3 = this.K;
            staticLayoutArr3[1] = staticLayoutArr3[i];
            if (this.f) {
                am.Z3(view2);
            }
            if (size < 0 || size >= this.F.size()) {
                this.K[i] = null;
            } else {
                CharSequence charSequence = (CharSequence) ((Pair) this.F.get(size)).second;
                StaticLayout[] staticLayoutArr4 = this.K;
                if (charSequence == null) {
                    staticLayoutArr4[i] = null;
                } else {
                    staticLayoutArr4[i] = d((int) abs2, charSequence);
                }
            }
            this.M = 0.0f;
            if (size == -1) {
                this.N = -1;
            } else {
                int i6 = this.J;
                if (i6 == -1) {
                    this.N = 1;
                } else if (size < i6) {
                    this.N = -1;
                } else if (size > i6) {
                    this.N = 1;
                }
            }
            this.J = size;
        }
        if (this.M < 1.0f) {
            c = 1;
            i2 = i4;
            this.M = Math.min((Math.min(17L, Math.abs(SystemClock.elapsedRealtime() - this.O)) / (this.F.size() > 8 ? 160.0f : 220.0f)) + this.M, 1.0f);
            view2.invalidate();
            this.O = SystemClock.elapsedRealtime();
        } else {
            c = 1;
            i2 = i4;
        }
        if (this.I < 1.0f) {
            this.I = Math.min((Math.min(17L, Math.abs(SystemClock.elapsedRealtime() - this.O)) / 200.0f) + this.I, 1.0f);
            view2.invalidate();
            SystemClock.elapsedRealtime();
        }
        float interpolation2 = r63.f.getInterpolation(this.M);
        canvas.save();
        int i7 = this.i;
        canvas.translate(((U16 - f23) * this.y) + U15, am.U1((i7 + i2) / f, i7 - am.M(f7), this.y) + am.M(12.0f));
        if (this.K[c] != null) {
            canvas.save();
            if (this.N != 0) {
                canvas.translate((am.M(16.0f) * (-this.N) * interpolation2) + am.M(f5), 0.0f);
            }
            canvas.translate(0.0f, (-this.K[c].getHeight()) / f);
            this.L.setAlpha((int) ((1.0f - interpolation2) * (1.0f - this.y) * f6 * this.I));
            this.K[c].draw(canvas);
            canvas.restore();
        }
        if (this.K[i] != null) {
            canvas.save();
            if (this.N != 0) {
                canvas.translate(ah4.A(1.0f, interpolation2, am.M(16.0f) * this.N, am.M(f5)), 0.0f);
            }
            canvas.translate(0.0f, (-this.K[i].getHeight()) / f);
            this.L.setAlpha((int) (ah4.z(1.0f, this.y, f6, interpolation2) * this.I));
            this.K[i].draw(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public final void b(Canvas canvas, RectF rectF, Paint paint) {
        int i;
        char c;
        char c2 = 2;
        boolean z = true;
        float M = am.M(am.X1(this.y, 2, 1));
        ArrayList arrayList = this.F;
        if (arrayList == null || arrayList.isEmpty()) {
            canvas.drawRoundRect(rectF, M, M, paint);
            return;
        }
        float f = 0.0f;
        float U1 = am.U1(S / 2.0f, 0.0f, this.y) + this.z;
        float U12 = am.U1(this.h - (S / 2.0f), this.v.getWidth() - (this.z * 2.0f), this.y) + this.z;
        am.P.set(rectF);
        float f2 = 1.0f;
        float M2 = am.M(this.I * 1.0f) / 2.0f;
        Path path = U;
        if (path == null) {
            path = new Path();
            U = path;
        }
        path.reset();
        float M3 = am.M(4.0f) / (U12 - U1);
        int i2 = 0;
        while (true) {
            i = -1;
            if (i2 >= this.F.size()) {
                i2 = -1;
                break;
            } else if (((Float) ((Pair) this.F.get(i2)).first).floatValue() >= M3) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            i2 = 0;
        }
        int size = this.F.size() - 1;
        while (true) {
            c = c2;
            if (size < 0) {
                break;
            }
            if (1.0f - ((Float) ((Pair) this.F.get(size)).first).floatValue() >= M3) {
                i = size + 1;
                break;
            } else {
                size--;
                c2 = c;
            }
        }
        if (i < 0) {
            i = this.F.size();
        }
        int i3 = i;
        int i4 = i2;
        while (i4 <= i3) {
            boolean z2 = z;
            float floatValue = i4 == i2 ? f : ((Float) ((Pair) this.F.get(i4 - 1)).first).floatValue();
            float floatValue2 = i4 == i3 ? f2 : ((Float) ((Pair) this.F.get(i4)).first).floatValue();
            while (i4 != i3 && i4 != 0 && i4 < this.F.size() - 1 && ((Float) ((Pair) this.F.get(i4)).first).floatValue() - floatValue <= M3) {
                i4++;
                floatValue2 = ((Float) ((Pair) this.F.get(i4)).first).floatValue();
            }
            RectF rectF2 = am.P;
            rectF2.left = am.U1(U1, U12, floatValue) + (i4 > 0 ? M2 : 0.0f);
            float U13 = am.U1(U1, U12, floatValue2) - (i4 < i3 ? M2 : 0.0f);
            rectF2.right = U13;
            float f3 = rectF.right;
            boolean z3 = U13 > f3 ? z2 ? 1 : 0 : false;
            if (z3) {
                rectF2.right = f3;
                U13 = f3;
            }
            float f4 = rectF.left;
            if (U13 >= f4) {
                float f5 = rectF2.left;
                if (f5 < f4) {
                    rectF2.left = f4;
                } else {
                    f4 = f5;
                }
                float[] fArr = T;
                if (fArr == null) {
                    fArr = new float[8];
                    T = fArr;
                }
                if (i4 == i2 || (z3 && f4 >= rectF.left)) {
                    fArr[7] = M;
                    fArr[6] = M;
                    fArr[z2 ? 1 : 0] = M;
                    fArr[0] = M;
                    float f6 = 0.7f * M * this.I;
                    fArr[5] = f6;
                    fArr[4] = f6;
                    fArr[3] = f6;
                    fArr[c] = f6;
                } else {
                    float f7 = 0.7f * M * this.I;
                    if (i4 >= i3) {
                        fArr[7] = f7;
                        fArr[6] = f7;
                        fArr[z2 ? 1 : 0] = f7;
                        fArr[0] = f7;
                        fArr[5] = M;
                        fArr[4] = M;
                        fArr[3] = M;
                        fArr[c] = M;
                    } else {
                        fArr[5] = f7;
                        fArr[4] = f7;
                        fArr[3] = f7;
                        fArr[c] = f7;
                        fArr[7] = f7;
                        fArr[6] = f7;
                        fArr[z2 ? 1 : 0] = f7;
                        fArr[0] = f7;
                    }
                }
                U.addRoundRect(rectF2, fArr, Path.Direction.CW);
                if (z3) {
                    break;
                }
            }
            i4++;
            z = z2 ? 1 : 0;
            f = 0.0f;
            f2 = 1.0f;
        }
        canvas.drawPath(U, paint);
    }

    public final float c() {
        return this.b / (this.h - S);
    }

    public final StaticLayout d(int i, CharSequence charSequence) {
        if (this.L == null) {
            TextPaint textPaint = new TextPaint(1);
            this.L = textPaint;
            textPaint.setTextSize(am.M(12.0f));
            this.L.setColor(-1);
        }
        if (charSequence == null) {
            charSequence = "";
        }
        return StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.L, i).setMaxLines(1).setAlignment(Layout.Alignment.ALIGN_CENTER).setEllipsize(TextUtils.TruncateAt.END).setEllipsizedWidth(Math.min(am.M(400.0f), i)).build();
    }

    public final boolean e(float f, float f2, int i) {
        aoc aocVar;
        int i2 = 0;
        if (i != 0) {
            byte b = 3;
            if (i == 1 || i == 3) {
                if (this.f) {
                    int i3 = this.d;
                    this.b = i3;
                    float f3 = i3;
                    this.c = f3;
                    if (i == 1 && (aocVar = this.j) != null) {
                        aocVar.f(f3 / (this.h - S));
                    }
                    this.f = false;
                    am.g3(new jnc(this, b), 50L);
                    return true;
                }
            } else if (i == 2 && this.f) {
                int i4 = (int) (f - this.e);
                this.d = i4;
                if (i4 < 0) {
                    this.d = 0;
                } else {
                    i2 = this.h - S;
                    if (i4 > i2) {
                        this.d = i2;
                    } else {
                        i2 = i4;
                    }
                }
                aoc aocVar2 = this.j;
                if (aocVar2 != null) {
                    aocVar2.g(i2 / (this.h - S));
                }
                return true;
            }
        } else if (this.y <= 0.0f) {
            int i5 = this.i;
            int i6 = S;
            int i7 = (i5 - i6) / 2;
            if (f >= (-i7)) {
                int i8 = this.h;
                if (f <= i8 + i7 && f2 >= 0.0f && f2 <= i5) {
                    int i9 = this.b;
                    if (i9 - i7 > f || f > i9 + i6 + i7) {
                        int i10 = ((int) f) - (i6 / 2);
                        this.b = i10;
                        if (i10 < 0) {
                            this.b = 0;
                        } else if (i10 > i8 - i6) {
                            i2 = i6 - i8;
                            this.b = i2;
                        } else {
                            i2 = i10;
                        }
                        this.c = i2;
                        i9 = i2;
                    }
                    this.g = true;
                    this.f = true;
                    this.d = i9;
                    this.e = (int) (f - i9);
                    return true;
                }
            }
        }
        return false;
    }

    public final void f(float f) {
        float f2 = this.s;
        if (f != f2) {
            this.p = f2;
            this.q = f < f2;
            this.s = f;
            this.r = 0.0f;
        }
    }

    public final void h(boolean z, float f) {
        if (Math.abs(this.a - 1.0f) < 0.04f && Math.abs(f) < 0.04f) {
            this.D.e(true, 1.0f);
            this.E = this.b;
        }
        this.a = f;
        int ceil = (int) Math.ceil((this.h - S) * f);
        if (z) {
            if (Math.abs(ceil - this.b) > am.M(10.0f)) {
                float interpolation = r63.f.getInterpolation(this.C);
                this.B = (int) ah4.A(1.0f, interpolation, this.B, this.b * interpolation);
                this.C = 0.0f;
            } else if (this.C == 1.0f) {
                this.C = 0.0f;
                this.B = this.b;
            }
        }
        this.b = ceil;
        if (ceil < 0) {
            ceil = 0;
            this.b = 0;
        } else {
            int i = this.h - S;
            if (ceil > i) {
                this.b = i;
                ceil = i;
            }
        }
        if (Math.abs(this.c - ceil) > am.M(8.0f)) {
            this.c = this.b;
        }
    }
}
