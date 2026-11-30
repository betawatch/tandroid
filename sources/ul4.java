// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.View;
import java.util.HashSet;
import java.util.Random;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class ul4 extends View implements qrb {
    public boolean E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public final trb M;
    public float[] N;
    public Paint O;
    public int P;
    public int Q;
    public float R;
    public ul4 S;
    public boolean T;
    public float U;
    public int a;
    public LinearGradient b;
    public final Paint c;
    public final Paint d;
    public long e;
    public int f;
    public final Matrix h;
    public final RectF n;
    public int r;
    public int s;
    public int w;
    public boolean x;
    public boolean y;

    public ul4(Context context, trb trbVar) {
        super(context);
        this.c = new Paint();
        this.d = new Paint();
        this.n = new RectF();
        this.x = true;
        this.I = xrb.G8;
        this.J = xrb.i6;
        this.K = -1;
        this.L = 1;
        this.M = trbVar;
        this.h = new Matrix();
    }

    public final float a(float f) {
        return xd6.a0 ? getMeasuredWidth() - f : f;
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.I));
        hashSet.add(Integer.valueOf(this.J));
    }

    public final void b(RectF rectF) {
        if (xd6.a0) {
            rectF.left = getMeasuredWidth() - rectF.left;
            rectF.right = getMeasuredWidth() - rectF.right;
        }
    }

    public final int c(int i) {
        switch (getViewType()) {
            case 1:
                return hl.M(78.0f) + 1;
            case 2:
                return hl.M(2.0f) + ((i - ((getColumnsCount() - 1) * hl.M(2.0f))) / getColumnsCount());
            case 3:
            case 4:
                return hl.M(56.0f);
            case 5:
                return hl.M(80.0f);
            case 6:
            case 18:
                return hl.M(64.0f);
            case 7:
                return hl.M((qia.l1 ? 78 : 72) + 1);
            case 8:
                return hl.M(61.0f);
            case 9:
                return hl.M(66.0f);
            case 10:
                return hl.M(58.0f);
            case 11:
                return hl.M(36.0f);
            case 12:
                return hl.M(103.0f);
            case 13:
            case 14:
            case 17:
            case 20:
            case 27:
            default:
                return 0;
            case 15:
                return hl.M(107.0f);
            case 16:
            case 23:
                return hl.M(50.0f);
            case 19:
                return hl.M(58.0f);
            case 21:
                return hl.M(58.0f);
            case 22:
                return hl.M(60.0f);
            case 24:
                return hl.M((qia.l1 ? 76 : 64) + 1);
            case 25:
                return hl.M(51.0f);
            case 26:
                return hl.M(50.0f) + 1;
            case 28:
                return hl.M(58.0f);
            case 29:
                return hl.M(60.0f) + 1;
            case lq7.S /* 30 */:
                return hl.M(32.0f);
            case 31:
                return hl.M(48.0f) + 1;
            case 32:
                return hl.M(56.0f) + 1;
            case 33:
                return hl.M(58.0f);
            case 34:
                return hl.M(140.0f);
            case 35:
                return hl.M(112.0f);
            case 36:
                return hl.M(108.0f);
            case 37:
                return hl.M(73.0f);
            case 38:
                return hl.M(58.0f);
            case 39:
                return hl.M(99.0f);
        }
    }

    public final int d(int i) {
        return xrb.v0(i, this.M);
    }

    public final void e(int i, int i2, int i3) {
        this.I = i;
        this.J = i2;
        this.K = i3;
        invalidate();
    }

    public final void f() {
        ul4 ul4Var = this.S;
        if (ul4Var != null) {
            ul4Var.f();
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long abs = Math.abs(this.e - elapsedRealtime);
        if (abs > 17) {
            abs = 16;
        }
        if (abs < 4) {
            abs = 0;
        }
        int i = this.P;
        if (i == 0) {
            i = getMeasuredWidth();
        }
        int i2 = this.F;
        if (i2 == 34 || i2 == 35 || i2 == 36) {
            i = Math.max(i, hl.q.x);
        }
        int i3 = this.Q;
        if (i3 == 0) {
            i3 = getMeasuredHeight();
        }
        this.e = elapsedRealtime;
        boolean z = this.E;
        Matrix matrix = this.h;
        if (z || this.F == 13 || getViewType() == 14 || getViewType() == 17) {
            int i4 = (int) (((abs * i) / 400.0f) + this.f);
            this.f = i4;
            if (i4 >= (i << 1)) {
                i4 = (-this.a) << 1;
                this.f = i4;
            }
            matrix.setTranslate(i4 + this.R, 0.0f);
        } else {
            int i5 = (int) (((abs * i3) / 400.0f) + this.f);
            this.f = i5;
            if (i5 >= (i3 << 1)) {
                i5 = (-this.a) << 1;
                this.f = i5;
            }
            matrix.setTranslate(this.R, i5);
        }
        LinearGradient linearGradient = this.b;
        if (linearGradient != null) {
            linearGradient.setLocalMatrix(matrix);
        }
    }

    public int getAdditionalHeight() {
        return 0;
    }

    public int getColumnsCount() {
        return 2;
    }

    public Paint getPaint() {
        return this.c;
    }

    public int getViewType() {
        return this.F;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Paint paint;
        Canvas canvas2;
        Paint paint2;
        float f;
        if (this.S != null) {
            if (getParent() != null) {
                View view = (View) getParent();
                ul4 ul4Var = this.S;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                float f2 = -getX();
                ul4Var.P = measuredWidth;
                ul4Var.Q = measuredHeight;
                ul4Var.R = f2;
            }
            paint = this.S.c;
        } else {
            paint = this.c;
        }
        Paint paint3 = paint;
        if (getViewType() == 34 || getViewType() == 35 || getViewType() == 36) {
            this.R = -getX();
        }
        updateColors();
        f();
        int i = this.G;
        if (this.y) {
            int M = hl.M(32.0f) + i;
            int i2 = this.K;
            Paint paint4 = this.d;
            if (i2 >= 0) {
                paint4.setColor(d(i2));
            }
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), hl.M(32.0f), this.K >= 0 ? paint4 : paint3);
            canvas2 = canvas;
            i = M;
        } else {
            canvas2 = canvas;
        }
        int viewType = getViewType();
        float f3 = 8.0f;
        float f4 = 2.0f;
        int i3 = 0;
        RectF rectF = this.n;
        if (viewType == 39) {
            canvas2.save();
            if (xd6.a0) {
                canvas2.scale(-1.0f, 1.0f, getMeasuredWidth() / 2.0f, 0.0f);
            }
            int i4 = 0;
            while (i < getMeasuredHeight()) {
                canvas2.drawCircle(hl.M(22.0f), hl.M(18.0f) + i, hl.M(f3), paint3);
                rectF.set(hl.M(36.0f), hl.M(12.0f) + i, hl.M(128.0f), hl.M(24.0f) + i);
                canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint3);
                rectF.set(getMeasuredWidth() - hl.M(83.0f), hl.M(10.0f) + i, getMeasuredWidth() - hl.M(11.0f), hl.M(82.0f) + i);
                canvas2.drawRoundRect(rectF, hl.M(f3), hl.M(f3), paint3);
                int i5 = 0;
                while (i5 < 3) {
                    int i6 = i5 * 18;
                    rectF.set(hl.M(14.0f), hl.M(i6 + 33) + i, getMeasuredWidth() - hl.M(i5 == 2 ? 136.0f : 100.0f), hl.M(i6 + 45) + i);
                    canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint3);
                    i5++;
                    f3 = f3;
                }
                float f5 = f3;
                i = se4.h(this, i);
                if (this.E && (i4 = i4 + 1) >= this.L) {
                    break;
                } else {
                    f3 = f5;
                }
            }
            canvas2.restore();
        } else {
            float f6 = 8.0f;
            int i7 = 1;
            if (getViewType() == 7) {
                while (i <= getMeasuredHeight()) {
                    int c = c(getMeasuredWidth());
                    canvas2.drawCircle(a(hl.M(10.0f) + r4), (c >> 1) + i, hl.M(28.0f), paint3);
                    rectF.set(hl.M(76.0f), hl.M(16.0f) + i, hl.M(148.0f), hl.M(24.0f) + i);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint3);
                    rectF.set(hl.M(76.0f), hl.M(38.0f) + i, hl.M(268.0f), hl.M(46.0f) + i);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint3);
                    if (qia.l1) {
                        rectF.set(hl.M(76.0f), hl.M(54.0f) + i, hl.M(220.0f), hl.M(62.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint3);
                    }
                    if (this.x) {
                        rectF.set(getMeasuredWidth() - hl.M(50.0f), hl.M(16.0f) + i, getMeasuredWidth() - hl.M(12.0f), hl.M(24.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint3);
                    }
                    i = se4.h(this, i);
                    int i8 = i3 + 1;
                    if (this.E && i8 >= this.L) {
                        break;
                    } else {
                        i3 = i8;
                    }
                }
            } else if (getViewType() == 24) {
                while (i <= getMeasuredHeight()) {
                    canvas2.drawCircle(a(hl.M(10.0f) + r3), jl9.v(10.0f, i, r3), hl.M(14.0f), paint3);
                    canvas2.save();
                    canvas2.translate(0.0f, -hl.M(4.0f));
                    rectF.set(hl.M(50.0f), hl.M(16.0f) + i, hl.M(148.0f), hl.M(24.0f) + i);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint3);
                    rectF.set(hl.M(50.0f), hl.M(38.0f) + i, hl.M(268.0f), hl.M(46.0f) + i);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint3);
                    if (qia.l1) {
                        rectF.set(hl.M(50.0f), hl.M(54.0f) + i, hl.M(220.0f), hl.M(62.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint3);
                    }
                    if (this.x) {
                        rectF.set(getMeasuredWidth() - hl.M(50.0f), hl.M(16.0f) + i, getMeasuredWidth() - hl.M(12.0f), hl.M(24.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint3);
                    }
                    canvas2.restore();
                    i += c(getMeasuredWidth());
                    int i9 = i3 + 1;
                    if (this.E && i9 >= this.L) {
                        break;
                    } else {
                        i3 = i9;
                    }
                }
            } else if (getViewType() == 18) {
                int i10 = i;
                while (i10 <= getMeasuredHeight()) {
                    canvas2.drawCircle(a(jl9.v(9.0f, this.H, r1)), hl.M(32.0f) + i10, hl.M(25.0f), paint3);
                    int i11 = i3 % 2 == 0 ? 52 : 72;
                    rectF.set(hl.M(76.0f), hl.M(20.0f) + i10, hl.M(i11 + 76), hl.M(28.0f) + i10);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint3);
                    rectF.set(hl.M(i11 + 84), hl.M(20.0f) + i10, hl.M(i11 + lq7.x2), hl.M(28.0f) + i10);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint3);
                    rectF.set(hl.M(76.0f), hl.M(42.0f) + i10, hl.M(140.0f), hl.M(50.0f) + i10);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint3);
                    Canvas canvas3 = canvas2;
                    Paint paint5 = paint3;
                    canvas3.drawLine(hl.M(76.0f), se4.h(this, i10), getMeasuredWidth(), se4.h(this, i10), paint5);
                    canvas2 = canvas3;
                    i10 = se4.h(this, i10);
                    int i12 = i3 + 1;
                    if (this.E && i12 >= this.L) {
                        break;
                    }
                    i3 = i12;
                    paint3 = paint5;
                }
            } else {
                Paint paint6 = paint3;
                float f7 = 10.0f;
                float f8 = 6.0f;
                if (getViewType() == 37 || getViewType() == 38) {
                    boolean z = getViewType() == 37;
                    int c2 = c(getMeasuredWidth());
                    while (i <= getMeasuredHeight()) {
                        int i13 = this.H;
                        if (z) {
                            canvas2.drawCircle(hl.M(36.0f) + i13, hl.M(35.0f) + i, hl.M(23.0f), paint6);
                        } else {
                            rectF.set(hl.M(15.0f) + i13, hl.M(6.0f) + i, hl.M(61.0f) + this.H, hl.M(52.0f) + i);
                            canvas2.drawRoundRect(rectF, hl.M(8.0f), hl.M(8.0f), paint6);
                        }
                        float M2 = hl.M(71.0f) + this.H;
                        float max = Math.max(M2, getMeasuredWidth() - hl.M(z ? 76.0f : 20.0f));
                        rectF.set(M2, hl.M(14.0f) + i, Math.min(hl.M(100.0f) + M2, max), hl.M(22.0f) + i);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        rectF.set(M2, hl.M(z ? 33.0f : 36.0f) + i, Math.min(hl.M(140.0f) + M2, max), hl.M(z ? 41.0f : 44.0f) + i);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        if (z) {
                            rectF.set(M2, hl.M(51.0f) + i, Math.min(hl.M(80.0f) + M2, max), hl.M(59.0f) + i);
                            canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                            if (getMeasuredWidth() - hl.M(68.0f) >= M2) {
                                rectF.set(getMeasuredWidth() - hl.M(68.0f), hl.M(15.0f) + i, getMeasuredWidth() - hl.M(20.0f), hl.M(23.0f) + i);
                                canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                            }
                        }
                        i += c2;
                        int i14 = i3 + 1;
                        if (this.E && i14 >= this.L) {
                            break;
                        } else {
                            i3 = i14;
                        }
                    }
                } else if (getViewType() == 19) {
                    int i15 = i;
                    while (i15 <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(jl9.v(9.0f, this.H, r1)), hl.M(29.0f) + i15, hl.M(20.0f), paint6);
                        rectF.set(hl.M(76.0f), hl.M(16.0f) + i15, hl.M((i3 % 2 == 0 ? 92 : 128) + 76), hl.M(24.0f) + i15);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        rectF.set(hl.M(76.0f), hl.M(38.0f) + i15, hl.M(240.0f), hl.M(46.0f) + i15);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        Canvas canvas4 = canvas2;
                        Paint paint7 = paint6;
                        canvas4.drawLine(hl.M(76.0f), se4.h(this, i15), getMeasuredWidth(), se4.h(this, i15), paint7);
                        canvas2 = canvas4;
                        paint6 = paint7;
                        i15 = se4.h(this, i15);
                        int i16 = i3 + 1;
                        if (this.E && i16 >= this.L) {
                            break;
                        } else {
                            i3 = i16;
                        }
                    }
                } else if (getViewType() == 1) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(hl.M(9.0f) + r4), (hl.M(78.0f) >> 1) + i, hl.M(25.0f), paint6);
                        rectF.set(hl.M(68.0f), hl.M(20.0f) + i, hl.M(140.0f), hl.M(28.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        rectF.set(hl.M(68.0f), hl.M(42.0f) + i, hl.M(260.0f), hl.M(50.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - hl.M(50.0f), hl.M(20.0f) + i, getMeasuredWidth() - hl.M(12.0f), hl.M(28.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        }
                        i = se4.h(this, i);
                        int i17 = i3 + 1;
                        if (this.E && i17 >= this.L) {
                            break;
                        } else {
                            i3 = i17;
                        }
                    }
                } else if (getViewType() == 2 || getViewType() == 27) {
                    int i18 = 2;
                    int measuredWidth2 = (getMeasuredWidth() - ((getColumnsCount() - 1) * hl.M(2.0f))) / getColumnsCount();
                    int i19 = getViewType() == 27 ? (int) (measuredWidth2 * 1.25f) : measuredWidth2;
                    int i20 = i;
                    int i21 = 0;
                    while (true) {
                        if (i20 >= getMeasuredHeight() && !this.E) {
                            break;
                        }
                        int i22 = 0;
                        while (i22 < getColumnsCount()) {
                            if (i21 != 0 || i22 >= this.w) {
                                paint2 = paint6;
                                canvas.drawRect((hl.M(2.0f) + measuredWidth2) * i22, i20, r1 + measuredWidth2, i20 + i19, paint2);
                            } else {
                                paint2 = paint6;
                            }
                            i22++;
                            paint6 = paint2;
                        }
                        Paint paint8 = paint6;
                        i20 = jl9.v(2.0f, i19, i20);
                        i21++;
                        int i23 = i18;
                        if (this.E && i21 >= i23) {
                            break;
                        }
                        i18 = i23;
                        paint6 = paint8;
                    }
                } else if (getViewType() == 3) {
                    while (i <= getMeasuredHeight()) {
                        rectF.set(hl.M(12.0f), hl.M(8.0f) + i, hl.M(52.0f), hl.M(48.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        rectF.set(hl.M(68.0f), hl.M(12.0f) + i, hl.M(140.0f), hl.M(20.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        rectF.set(hl.M(68.0f), hl.M(34.0f) + i, hl.M(260.0f), hl.M(42.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - hl.M(50.0f), hl.M(12.0f) + i, getMeasuredWidth() - hl.M(12.0f), hl.M(20.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        }
                        i = se4.h(this, i);
                        int i24 = i3 + 1;
                        if (this.E && i24 >= this.L) {
                            break;
                        } else {
                            i3 = i24;
                        }
                    }
                } else if (getViewType() == 4) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(hl.M(12.0f) + r4), jl9.v(6.0f, i, r4), hl.M(44.0f) >> 1, paint6);
                        rectF.set(hl.M(68.0f), hl.M(12.0f) + i, hl.M(140.0f), hl.M(20.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        rectF.set(hl.M(68.0f), hl.M(34.0f) + i, hl.M(260.0f), hl.M(42.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - hl.M(50.0f), hl.M(12.0f) + i, getMeasuredWidth() - hl.M(12.0f), hl.M(20.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        }
                        i = se4.h(this, i);
                        int i25 = i3 + 1;
                        if (this.E && i25 >= this.L) {
                            break;
                        } else {
                            i3 = i25;
                        }
                    }
                } else if (getViewType() == 5) {
                    while (i <= getMeasuredHeight()) {
                        rectF.set(hl.M(10.0f), hl.M(11.0f) + i, hl.M(62.0f), hl.M(63.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        rectF.set(hl.M(68.0f), hl.M(12.0f) + i, hl.M(140.0f), hl.M(20.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        rectF.set(hl.M(68.0f), hl.M(34.0f) + i, hl.M(268.0f), hl.M(42.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        rectF.set(hl.M(68.0f), hl.M(54.0f) + i, hl.M(188.0f), hl.M(62.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - hl.M(50.0f), hl.M(12.0f) + i, getMeasuredWidth() - hl.M(12.0f), hl.M(20.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        }
                        i = se4.h(this, i);
                        int i26 = i3 + 1;
                        if (this.E && i26 >= this.L) {
                            break;
                        } else {
                            i3 = i26;
                        }
                    }
                } else if (getViewType() == 6 || getViewType() == 10) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(jl9.v(9.0f, this.H, r4)), (hl.M(64.0f) >> 1) + i, hl.M(23.0f), paint6);
                        rectF.set(hl.M(68.0f) + this.H, hl.M(17.0f) + i, hl.M(260.0f) + this.H, hl.M(25.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        rectF.set(hl.M(68.0f) + this.H, hl.M(39.0f) + i, hl.M(140.0f) + this.H, hl.M(47.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - hl.M(50.0f), hl.M(20.0f) + i, getMeasuredWidth() - hl.M(12.0f), hl.M(28.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        }
                        i = se4.h(this, i);
                        int i27 = i3 + 1;
                        if (this.E && i27 >= this.L) {
                            break;
                        } else {
                            i3 = i27;
                        }
                    }
                } else if (getViewType() == 29) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(jl9.v(9.0f, this.H, r4)), (hl.M(64.0f) >> 1) + i, hl.M(23.0f), paint6);
                        rectF.set(hl.M(68.0f) + this.H, hl.M(17.0f) + i, hl.M(260.0f) + this.H, hl.M(25.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        rectF.set(hl.M(68.0f) + this.H, hl.M(39.0f) + i, hl.M(140.0f) + this.H, hl.M(47.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        i = se4.h(this, i);
                        int i28 = i3 + 1;
                        if (this.E && i28 >= this.L) {
                            break;
                        } else {
                            i3 = i28;
                        }
                    }
                } else if (getViewType() == 33) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(jl9.v(13.0f, this.H, r4)), (hl.M(58.0f) >> 1) + i, hl.M(23.0f), paint6);
                        rectF.set(hl.M(72.0f) + this.H, hl.M(17.0f) + i, hl.M(260.0f) + this.H, hl.M(25.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        rectF.set(hl.M(72.0f) + this.H, hl.M(39.0f) + i, hl.M(140.0f) + this.H, hl.M(47.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        i = se4.h(this, i);
                        int i29 = i3 + 1;
                        if (this.E && i29 >= this.L) {
                            break;
                        } else {
                            i3 = i29;
                        }
                    }
                } else if (getViewType() == 30) {
                    while (i <= getMeasuredHeight()) {
                        i += c(getMeasuredWidth());
                        rectF.set(0.0f, i, getMeasuredWidth(), i);
                        b(rectF);
                        canvas2.drawRect(rectF, paint6);
                        int i30 = i3 + 1;
                        if (this.E && i30 >= this.L) {
                            break;
                        } else {
                            i3 = i30;
                        }
                    }
                } else if (getViewType() == 8) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(jl9.v(11.0f, this.H, r4)), (hl.M(64.0f) >> 1) + i, hl.M(23.0f), paint6);
                        rectF.set(hl.M(68.0f) + this.H, hl.M(17.0f) + i, hl.M(140.0f) + this.H, hl.M(25.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        rectF.set(hl.M(68.0f) + this.H, hl.M(39.0f) + i, hl.M(260.0f) + this.H, hl.M(47.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - hl.M(50.0f), hl.M(20.0f) + i, getMeasuredWidth() - hl.M(12.0f), hl.M(28.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        }
                        i = se4.h(this, i);
                        int i31 = i3 + 1;
                        if (this.E && i31 >= this.L) {
                            break;
                        } else {
                            i3 = i31;
                        }
                    }
                } else if (getViewType() == 9) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(hl.M(35.0f)), (c(getMeasuredWidth()) >> 1) + i, hl.M(32.0f) / 2, paint6);
                        rectF.set(hl.M(72.0f), hl.M(16.0f) + i, hl.M(268.0f), hl.M(24.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        rectF.set(hl.M(72.0f), hl.M(38.0f) + i, hl.M(140.0f), hl.M(46.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - hl.M(50.0f), hl.M(16.0f) + i, getMeasuredWidth() - hl.M(12.0f), hl.M(24.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        }
                        i = se4.h(this, i);
                        int i32 = i3 + 1;
                        if (this.E && i32 >= this.L) {
                            break;
                        } else {
                            i3 = i32;
                        }
                    }
                } else if (getViewType() == 11) {
                    int i33 = 0;
                    while (i <= getMeasuredHeight()) {
                        rectF.set(hl.M(18.0f), hl.M(14.0f), (getMeasuredWidth() * 0.5f) + hl.M(this.N[0] * 40.0f), hl.M(8.0f) + hl.M(14.0f));
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        rectF.set(getMeasuredWidth() - hl.M(18.0f), hl.M(14.0f), (getMeasuredWidth() - (getMeasuredWidth() * 0.2f)) - hl.M(this.N[0] * 20.0f), hl.M(8.0f) + hl.M(14.0f));
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                        i = se4.h(this, i);
                        i33++;
                        if (this.E && i33 >= this.L) {
                            break;
                        }
                    }
                } else if (getViewType() == 12) {
                    int M3 = hl.M(14.0f) + i;
                    while (M3 <= getMeasuredHeight()) {
                        int measuredWidth3 = getMeasuredWidth() / 4;
                        for (int i34 = 0; i34 < 4; i34++) {
                            float f9 = (measuredWidth3 / 2.0f) + (measuredWidth3 * i34);
                            canvas2.drawCircle(f9, (hl.M(56.0f) / 2.0f) + hl.M(7.0f) + M3, hl.M(28.0f), paint6);
                            float M4 = hl.M(16.0f) + hl.M(56.0f) + hl.M(7.0f) + M3;
                            RectF rectF2 = hl.P;
                            rectF2.set(f9 - hl.M(24.0f), M4 - hl.M(4.0f), f9 + hl.M(24.0f), M4 + hl.M(4.0f));
                            canvas2.drawRoundRect(rectF2, hl.M(4.0f), hl.M(4.0f), paint6);
                        }
                        M3 = se4.h(this, M3);
                        if (this.E) {
                            break;
                        }
                    }
                } else if (getViewType() == 13) {
                    float measuredHeight2 = getMeasuredHeight() / 2.0f;
                    RectF rectF3 = hl.P;
                    rectF3.set(hl.M(40.0f), measuredHeight2 - hl.M(4.0f), getMeasuredWidth() - hl.M(120.0f), hl.M(4.0f) + measuredHeight2);
                    canvas2.drawRoundRect(rectF3, hl.M(4.0f), hl.M(4.0f), paint6);
                    if (this.O == null) {
                        Paint paint9 = new Paint(1);
                        this.O = paint9;
                        paint9.setColor(xrb.u0(xrb.G8));
                    }
                    for (int i35 = 0; i35 < 3; i35++) {
                        canvas2.drawCircle(jl9.y(12.0f, i35, hl.M(13.0f) + (getMeasuredWidth() - hl.M(56.0f))), measuredHeight2, hl.M(13.0f), this.O);
                        canvas2.drawCircle(jl9.y(12.0f, i35, hl.M(13.0f) + (getMeasuredWidth() - hl.M(56.0f))), measuredHeight2, hl.M(12.0f), paint6);
                    }
                } else {
                    float f10 = 21.0f;
                    if (getViewType() == 14 || getViewType() == 17) {
                        int M5 = hl.M(12.0f);
                        int M6 = hl.M(77.0f);
                        int M7 = hl.M(4.0f);
                        float M8 = hl.M(21.0f);
                        float M9 = hl.M(41.0f);
                        while (M5 < getMeasuredWidth()) {
                            Paint paint10 = this.O;
                            if (paint10 == null) {
                                paint10 = new Paint(i7);
                                this.O = paint10;
                            }
                            paint10.setColor(xrb.v0(xrb.h5, this.M));
                            RectF rectF4 = hl.P;
                            int i36 = M5 + M6;
                            int i37 = i7;
                            float f11 = f10;
                            rectF4.set(hl.M(4.0f) + M5, hl.M(4.0f), i36 - hl.M(4.0f), getMeasuredHeight() - hl.M(4.0f));
                            canvas2.drawRoundRect(rectF4, hl.M(f8), hl.M(f8), paint6);
                            if (getViewType() == 14) {
                                float M10 = hl.M(8.0f) + M7;
                                float f12 = M5;
                                float M11 = hl.M(22.0f) + M7 + f12;
                                rectF.set(M11, M10, M11 + M9, M10 + M8);
                                canvas2.drawRoundRect(rectF, rectF.height() * 0.5f, rectF.height() * 0.5f, this.O);
                                float M12 = hl.M(4.0f) + M8 + M10;
                                float M13 = f12 + hl.M(5.0f) + M7;
                                rectF.set(M13, M12, M13 + M9, M12 + M8);
                                canvas2.drawRoundRect(rectF, rectF.height() * 0.5f, rectF.height() * 0.5f, this.O);
                            } else if (getViewType() == 17) {
                                float M14 = hl.M(5.0f);
                                float M15 = hl.M(32.0f);
                                f = f8;
                                float z2 = dp1.z(M6, M15, f4, M5);
                                rectF4.set(z2, hl.M(f11), M15 + z2, hl.M(32.0f) + r13);
                                canvas2.drawRoundRect(rectF4, M14, M14, this.O);
                                canvas2.drawCircle((M6 / 2) + M5, getMeasuredHeight() - hl.M(20.0f), hl.M(8.0f), this.O);
                                M5 = i36;
                                i7 = i37;
                                f10 = f11;
                                f8 = f;
                                f4 = 2.0f;
                            }
                            f = f8;
                            canvas2.drawCircle((M6 / 2) + M5, getMeasuredHeight() - hl.M(20.0f), hl.M(8.0f), this.O);
                            M5 = i36;
                            i7 = i37;
                            f10 = f11;
                            f8 = f;
                            f4 = 2.0f;
                        }
                    } else if (getViewType() == 15) {
                        int M16 = hl.M(23.0f);
                        int M17 = hl.M(4.0f);
                        while (i <= getMeasuredHeight()) {
                            canvas2.drawCircle(a(jl9.v(12.0f, this.H, M16)), jl9.v(f6, i, M16), M16, paint6);
                            rectF.set(hl.M(74.0f) + this.H, hl.M(12.0f) + i, hl.M(260.0f) + this.H, hl.M(20.0f) + i);
                            b(rectF);
                            float f13 = M17;
                            canvas2.drawRoundRect(rectF, f13, f13, paint6);
                            rectF.set(hl.M(74.0f) + this.H, hl.M(36.0f) + i, hl.M(140.0f) + this.H, hl.M(42.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, f13, f13, paint6);
                            if (this.U > 0.0f) {
                                rectF.set(hl.M(73.0f) + this.H, hl.M(62.0f) + i, hl.M(73.0f) + this.H + this.U, hl.M(94.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, f13, f13, paint6);
                            }
                            i = se4.h(this, i);
                            int i38 = i3 + 1;
                            if (this.E && i38 >= this.L) {
                                break;
                            }
                            i3 = i38;
                            f6 = 8.0f;
                        }
                    } else if (getViewType() == 16 || getViewType() == 23) {
                        int i39 = 0;
                        while (i <= getMeasuredHeight()) {
                            canvas2.drawCircle(a(jl9.v(8.0f, this.H, r5)), hl.M(24.0f) + i, hl.M(18.0f), paint6);
                            rectF.set(hl.M(58.0f) + this.H, hl.M(20.0f) + i, getWidth() - hl.M(53.0f), hl.M(28.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, hl.M(8.0f), hl.M(8.0f), paint6);
                            if (i39 < 4) {
                                canvas2.drawCircle(a(uv6.y(12.0f, getWidth(), r5)), hl.M(24.0f) + i, hl.M(12.0f), paint6);
                            }
                            i = se4.h(this, i);
                            i39++;
                            if (this.E && i39 >= this.L) {
                                break;
                            }
                        }
                        rectF.set(hl.M(8.0f) + this.H, hl.M(20.0f) + i, getWidth() - hl.M(8.0f), hl.M(28.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(8.0f), hl.M(8.0f), paint6);
                        rectF.set(hl.M(8.0f) + this.H, hl.M(36.0f) + i, getWidth() - hl.M(53.0f), hl.M(44.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, hl.M(8.0f), hl.M(8.0f), paint6);
                    } else {
                        int i40 = this.F;
                        if (i40 == 21) {
                            while (i <= getMeasuredHeight()) {
                                canvas2.drawCircle(a(hl.M(20.0f) + r4), (hl.M(58.0f) >> 1) + i, hl.M(46.0f) >> 1, paint6);
                                rectF.set(hl.M(74.0f), hl.M(16.0f) + i, hl.M(140.0f), hl.M(24.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                                rectF.set(hl.M(74.0f), hl.M(38.0f) + i, hl.M(260.0f), hl.M(46.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                                i = se4.h(this, i);
                                int i41 = i3 + 1;
                                if (this.E && i41 >= this.L) {
                                    break;
                                } else {
                                    i3 = i41;
                                }
                            }
                        } else if (i40 == 22) {
                            while (i <= getMeasuredHeight()) {
                                canvas2.drawCircle(a(hl.M(20.0f) + r4), jl9.v(6.0f, i, r4), hl.M(48.0f) >> 1, paint6);
                                rectF.set(hl.M(76.0f), hl.M(16.0f) + i, hl.M(140.0f), hl.M(24.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                                rectF.set(hl.M(76.0f), hl.M(38.0f) + i, hl.M(260.0f), hl.M(46.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                                i = se4.h(this, i);
                                int i42 = i3 + 1;
                                if (this.E && i42 >= this.L) {
                                    break;
                                } else {
                                    i3 = i42;
                                }
                            }
                        } else if (i40 == 25) {
                            while (i <= getMeasuredHeight()) {
                                canvas2.drawCircle(hl.M(17.0f) + r4, jl9.v(6.0f, i, r4), hl.M(38.0f) >> 1, paint6);
                                rectF.set(hl.M(76.0f), hl.M(21.0f) + i, hl.M(220.0f), hl.M(29.0f) + i);
                                canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                                i = se4.h(this, i);
                                int i43 = i3 + 1;
                                if (this.E && i43 >= this.L) {
                                    break;
                                } else {
                                    i3 = i43;
                                }
                            }
                        } else if (i40 == 26) {
                            while (i <= getMeasuredHeight()) {
                                canvas2.drawCircle(xd6.a0 ? uv6.y(21.0f, getMeasuredWidth(), r4) : hl.M(21.0f) + r4, jl9.v(16.0f, i, r4), hl.M(21.0f) >> 1, paint6);
                                rectF.set(hl.M(60.0f), hl.M(21.0f) + i, hl.M(190.0f), hl.M(29.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                                rectF.set(getMeasuredWidth() - hl.M(16.0f), hl.M(21.0f) + i, getMeasuredWidth() - hl.M(62.0f), hl.M(29.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                                i = se4.h(this, i);
                                int i44 = i3 + 1;
                                if (this.E && i44 >= this.L) {
                                    break;
                                } else {
                                    i3 = i44;
                                }
                            }
                        } else if (getViewType() == 28) {
                            while (i <= getMeasuredHeight()) {
                                canvas2.drawCircle(a(jl9.v(f7, this.H, r4)), (hl.M(58.0f) >> 1) + i, hl.M(24.0f), paint6);
                                rectF.set(hl.M(68.0f) + this.H, hl.M(17.0f) + i, hl.M(260.0f) + this.H, hl.M(25.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                                rectF.set(hl.M(68.0f) + this.H, hl.M(39.0f) + i, hl.M(140.0f) + this.H, hl.M(47.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                                if (this.x) {
                                    rectF.set(getMeasuredWidth() - hl.M(50.0f), hl.M(20.0f) + i, getMeasuredWidth() - hl.M(12.0f), hl.M(28.0f) + i);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                                }
                                i = se4.h(this, i);
                                int i45 = i3 + 1;
                                if (this.E && i45 >= this.L) {
                                    break;
                                }
                                i3 = i45;
                                f7 = 10.0f;
                            }
                        } else if (getViewType() == 31) {
                            while (i <= getMeasuredHeight()) {
                                int c3 = c(getMeasuredWidth());
                                float f14 = i;
                                rectF.set(hl.M(18.0f) + this.H, ((c3 - hl.M(22.0f)) / 2.0f) + f14, hl.M(40.0f) + this.H, ((hl.M(22.0f) + c3) / 2.0f) + f14);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, hl.M(11.0f), hl.M(11.0f), paint6);
                                rectF.set(hl.M(58.0f) + this.H, ((c3 - hl.M(8.0f)) / 2.0f) + f14, b00.y(19.0f, getMeasuredWidth(), hl.M(132.0f) + this.H), ((hl.M(8.0f) + c3) / 2.0f) + f14);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                                i += c3;
                                int i46 = i3 + 1;
                                if (this.E && i46 >= this.L) {
                                    break;
                                } else {
                                    i3 = i46;
                                }
                            }
                        } else if (getViewType() == 32) {
                            while (i <= getMeasuredHeight()) {
                                int c4 = c(getMeasuredWidth());
                                float f15 = i;
                                rectF.set(hl.M(10.0f) + this.H, ((c4 - hl.M(32.0f)) / 2.0f) + f15, hl.M(42.0f) + this.H, ((hl.M(32.0f) + c4) / 2.0f) + f15);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, hl.M(6.0f), hl.M(6.0f), paint6);
                                rectF.set(hl.M(64.0f) + this.H, (((c4 - hl.M(14.0f)) - hl.M(10.0f)) / 2.0f) + f15, b00.y(19.0f, getMeasuredWidth(), hl.M(118.0f) + this.H), ((hl.M(10.0f) + (c4 - hl.M(14.0f))) / 2.0f) + f15);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                                rectF.set(hl.M(64.0f) + this.H, (((hl.M(14.0f) + c4) - hl.M(8.0f)) / 2.0f) + f15, b00.y(19.0f, getMeasuredWidth(), hl.M(144.0f) + this.H), ((hl.M(8.0f) + (hl.M(14.0f) + c4)) / 2.0f) + f15);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint6);
                                i += c4;
                                int i47 = i3 + 1;
                                if (this.E && i47 >= this.L) {
                                    break;
                                } else {
                                    i3 = i47;
                                }
                            }
                        } else if (getViewType() == 34 || getViewType() == 35 || getViewType() == 36) {
                            rectF.set(this.H, this.G, getMeasuredWidth() - this.H, getMeasuredHeight() - this.G);
                            rectF.inset(hl.M(3.33f), hl.M(4.0f));
                            canvas2.drawRoundRect(rectF, hl.M(11.0f), hl.M(11.0f), paint6);
                        }
                    }
                }
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.E) {
            super.onMeasure(i, i2);
            return;
        }
        int i3 = this.L;
        if (i3 > 1 && this.T) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getAdditionalHeight() + (c(View.MeasureSpec.getSize(i)) * this.L), TLObject.FLAG_30));
        } else if (i3 <= 1 || View.MeasureSpec.getSize(i2) <= 0) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getAdditionalHeight() + c(View.MeasureSpec.getSize(i)), TLObject.FLAG_30));
        } else {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getAdditionalHeight() + Math.min(View.MeasureSpec.getSize(i2), c(View.MeasureSpec.getSize(i)) * this.L), TLObject.FLAG_30));
        }
    }

    public void setGlobalGradientView(ul4 ul4Var) {
        this.S = ul4Var;
    }

    public void setIgnoreHeightCheck(boolean z) {
        this.T = z;
    }

    public void setIsSingleCell(boolean z) {
        this.E = z;
    }

    public void setItemsCount(int i) {
        this.L = i;
    }

    public void setMemberRequestButton(boolean z) {
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(hl.o());
        textPaint.setTextSize(hl.M(14.0f));
        this.U = textPaint.measureText(xd6.M0(z ? 2131754371 : 2131754366, null)) + hl.M(34.0f);
    }

    public void setPaddingLeft(int i) {
        this.H = i;
        invalidate();
    }

    public void setPaddingTop(int i) {
        this.G = i;
        invalidate();
    }

    public void setUseHeaderOffset(boolean z) {
        this.y = z;
    }

    public void setViewType(int i) {
        this.F = i;
        if (i == 11) {
            Random random = new Random();
            this.N = new float[2];
            for (int i2 = 0; i2 < 2; i2++) {
                this.N[i2] = Math.abs(random.nextInt() % 1000) / 1000.0f;
            }
        }
        invalidate();
    }

    @Override // qrb
    public final void updateColors() {
        LinearGradient linearGradient;
        int i;
        ul4 ul4Var = this.S;
        if (ul4Var != null) {
            ul4Var.updateColors();
            return;
        }
        int i2 = this.I;
        trb trbVar = this.M;
        int v0 = xrb.v0(i2, trbVar);
        int v02 = xrb.v0(this.J, trbVar);
        if (this.s == v02 && this.r == v0) {
            return;
        }
        this.r = v0;
        this.s = v02;
        int i3 = this.F;
        if (i3 == 34 || i3 == 35 || i3 == 36) {
            this.a = hl.q.x;
        } else if (this.E || i3 == 13 || i3 == 14 || i3 == 17) {
            this.a = hl.M(200.0f);
        } else {
            this.a = hl.M(600.0f);
        }
        if (this.E || (i = this.F) == 13 || i == 14 || i == 17) {
            LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, this.a, 0.0f, new int[]{v02, v0, v0, v02}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
            this.b = linearGradient2;
            linearGradient = linearGradient2;
        } else {
            linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.a, new int[]{v02, v0, v0, v02}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
            this.b = linearGradient;
        }
        this.c.setShader(linearGradient);
    }

    public ul4(Context context) {
        this(context, null);
    }
}
