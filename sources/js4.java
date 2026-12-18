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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class js4 extends View implements c6c {
    public boolean H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public final f6c P;
    public float[] Q;
    public Paint R;
    public int S;
    public int T;
    public float U;
    public js4 V;
    public boolean W;
    public int a;
    public float a0;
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

    public js4(Context context, f6c f6cVar) {
        super(context);
        this.c = new Paint();
        this.d = new Paint();
        this.n = new RectF();
        this.x = true;
        this.L = j6c.A8;
        this.M = j6c.c6;
        this.N = -1;
        this.O = 1;
        this.P = f6cVar;
        this.h = new Matrix();
    }

    public final float a(float f) {
        return on6.a0 ? getMeasuredWidth() - f : f;
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.L));
        hashSet.add(Integer.valueOf(this.M));
    }

    public final void b(RectF rectF) {
        if (on6.a0) {
            rectF.left = getMeasuredWidth() - rectF.left;
            rectF.right = getMeasuredWidth() - rectF.right;
        }
    }

    public final int c(int i) {
        switch (getViewType()) {
            case 1:
                return cm.M(78.0f) + 1;
            case 2:
                return cm.M(2.0f) + ((i - ((getColumnsCount() - 1) * cm.M(2.0f))) / getColumnsCount());
            case 3:
            case 4:
                return cm.M(56.0f);
            case 5:
                return cm.M(80.0f);
            case 6:
            case 18:
                return cm.M(64.0f);
            case 7:
                return cm.M((hwa.l1 ? 78 : 72) + 1);
            case 8:
                return cm.M(61.0f);
            case 9:
                return cm.M(66.0f);
            case 10:
                return cm.M(58.0f);
            case 11:
                return cm.M(36.0f);
            case 12:
                return cm.M(103.0f);
            case 13:
            case 14:
            case 17:
            case 20:
            case 27:
            default:
                return 0;
            case 15:
                return cm.M(107.0f);
            case 16:
            case 23:
                return cm.M(50.0f);
            case 19:
                return cm.M(58.0f);
            case 21:
                return cm.M(58.0f);
            case 22:
                return cm.M(60.0f);
            case 24:
                return cm.M((hwa.l1 ? 76 : 64) + 1);
            case 25:
                return cm.M(51.0f);
            case 26:
                return cm.M(50.0f) + 1;
            case 28:
                return cm.M(58.0f);
            case 29:
                return cm.M(60.0f) + 1;
            case v18.S /* 30 */:
                return cm.M(32.0f);
            case 31:
                return cm.M(48.0f) + 1;
            case 32:
                return cm.M(56.0f) + 1;
            case 33:
                return cm.M(58.0f);
            case 34:
                return cm.M(140.0f);
            case 35:
                return cm.M(112.0f);
            case 36:
                return cm.M(108.0f);
            case 37:
                return cm.M(73.0f);
            case 38:
                return cm.M(58.0f);
            case 39:
                return cm.M(99.0f);
        }
    }

    public final int d(int i) {
        return j6c.u0(i, this.P);
    }

    public final void e(int i, int i2, int i3) {
        this.L = i;
        this.M = i2;
        this.N = i3;
        invalidate();
    }

    public final void f() {
        js4 js4Var = this.V;
        if (js4Var != null) {
            js4Var.f();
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
        int i = this.S;
        if (i == 0) {
            i = getMeasuredWidth();
        }
        int i2 = this.I;
        if (i2 == 34 || i2 == 35 || i2 == 36) {
            i = Math.max(i, cm.q.x);
        }
        int i3 = this.T;
        if (i3 == 0) {
            i3 = getMeasuredHeight();
        }
        this.e = elapsedRealtime;
        boolean z = this.H;
        Matrix matrix = this.h;
        if (z || this.I == 13 || getViewType() == 14 || getViewType() == 17) {
            int i4 = (int) (((abs * i) / 400.0f) + this.f);
            this.f = i4;
            if (i4 >= (i << 1)) {
                i4 = (-this.a) << 1;
                this.f = i4;
            }
            matrix.setTranslate(i4 + this.U, 0.0f);
        } else {
            int i5 = (int) (((abs * i3) / 400.0f) + this.f);
            this.f = i5;
            if (i5 >= (i3 << 1)) {
                i5 = (-this.a) << 1;
                this.f = i5;
            }
            matrix.setTranslate(this.U, i5);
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
        return this.I;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Paint paint;
        Canvas canvas2;
        Paint paint2;
        float f;
        if (this.V != null) {
            if (getParent() != null) {
                View view = (View) getParent();
                js4 js4Var = this.V;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                float f2 = -getX();
                js4Var.S = measuredWidth;
                js4Var.T = measuredHeight;
                js4Var.U = f2;
            }
            paint = this.V.c;
        } else {
            paint = this.c;
        }
        Paint paint3 = paint;
        if (getViewType() == 34 || getViewType() == 35 || getViewType() == 36) {
            this.U = -getX();
        }
        updateColors();
        f();
        int i = this.J;
        if (this.y) {
            int M = cm.M(32.0f) + i;
            int i2 = this.N;
            Paint paint4 = this.d;
            if (i2 >= 0) {
                paint4.setColor(d(i2));
            }
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), cm.M(32.0f), this.N >= 0 ? paint4 : paint3);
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
            if (on6.a0) {
                canvas2.scale(-1.0f, 1.0f, getMeasuredWidth() / 2.0f, 0.0f);
            }
            int i4 = 0;
            while (i < getMeasuredHeight()) {
                canvas2.drawCircle(cm.M(22.0f), cm.M(18.0f) + i, cm.M(f3), paint3);
                rectF.set(cm.M(36.0f), cm.M(12.0f) + i, cm.M(128.0f), cm.M(24.0f) + i);
                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint3);
                rectF.set(getMeasuredWidth() - cm.M(83.0f), cm.M(10.0f) + i, getMeasuredWidth() - cm.M(11.0f), cm.M(82.0f) + i);
                canvas2.drawRoundRect(rectF, cm.M(f3), cm.M(f3), paint3);
                int i5 = 0;
                while (i5 < 3) {
                    int i6 = i5 * 18;
                    rectF.set(cm.M(14.0f), cm.M(i6 + 33) + i, getMeasuredWidth() - cm.M(i5 == 2 ? 136.0f : 100.0f), cm.M(i6 + 45) + i);
                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint3);
                    i5++;
                    f3 = f3;
                }
                float f5 = f3;
                i = nk4.i(this, i);
                if (this.H && (i4 = i4 + 1) >= this.O) {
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
                    canvas2.drawCircle(a(cm.M(10.0f) + r4), (c >> 1) + i, cm.M(28.0f), paint3);
                    rectF.set(cm.M(76.0f), cm.M(16.0f) + i, cm.M(148.0f), cm.M(24.0f) + i);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint3);
                    rectF.set(cm.M(76.0f), cm.M(38.0f) + i, cm.M(268.0f), cm.M(46.0f) + i);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint3);
                    if (hwa.l1) {
                        rectF.set(cm.M(76.0f), cm.M(54.0f) + i, cm.M(220.0f), cm.M(62.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint3);
                    }
                    if (this.x) {
                        rectF.set(getMeasuredWidth() - cm.M(50.0f), cm.M(16.0f) + i, getMeasuredWidth() - cm.M(12.0f), cm.M(24.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint3);
                    }
                    i = nk4.i(this, i);
                    int i8 = i3 + 1;
                    if (this.H && i8 >= this.O) {
                        break;
                    } else {
                        i3 = i8;
                    }
                }
            } else if (getViewType() == 24) {
                while (i <= getMeasuredHeight()) {
                    canvas2.drawCircle(a(cm.M(10.0f) + r3), le9.w(10.0f, i, r3), cm.M(14.0f), paint3);
                    canvas2.save();
                    canvas2.translate(0.0f, -cm.M(4.0f));
                    rectF.set(cm.M(50.0f), cm.M(16.0f) + i, cm.M(148.0f), cm.M(24.0f) + i);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint3);
                    rectF.set(cm.M(50.0f), cm.M(38.0f) + i, cm.M(268.0f), cm.M(46.0f) + i);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint3);
                    if (hwa.l1) {
                        rectF.set(cm.M(50.0f), cm.M(54.0f) + i, cm.M(220.0f), cm.M(62.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint3);
                    }
                    if (this.x) {
                        rectF.set(getMeasuredWidth() - cm.M(50.0f), cm.M(16.0f) + i, getMeasuredWidth() - cm.M(12.0f), cm.M(24.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint3);
                    }
                    canvas2.restore();
                    i += c(getMeasuredWidth());
                    int i9 = i3 + 1;
                    if (this.H && i9 >= this.O) {
                        break;
                    } else {
                        i3 = i9;
                    }
                }
            } else if (getViewType() == 18) {
                int i10 = i;
                while (i10 <= getMeasuredHeight()) {
                    canvas2.drawCircle(a(le9.w(9.0f, this.K, r1)), cm.M(32.0f) + i10, cm.M(25.0f), paint3);
                    int i11 = i3 % 2 == 0 ? 52 : 72;
                    rectF.set(cm.M(76.0f), cm.M(20.0f) + i10, cm.M(i11 + 76), cm.M(28.0f) + i10);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint3);
                    rectF.set(cm.M(i11 + 84), cm.M(20.0f) + i10, cm.M(i11 + v18.x2), cm.M(28.0f) + i10);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint3);
                    rectF.set(cm.M(76.0f), cm.M(42.0f) + i10, cm.M(140.0f), cm.M(50.0f) + i10);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint3);
                    Canvas canvas3 = canvas2;
                    Paint paint5 = paint3;
                    canvas3.drawLine(cm.M(76.0f), nk4.i(this, i10), getMeasuredWidth(), nk4.i(this, i10), paint5);
                    canvas2 = canvas3;
                    i10 = nk4.i(this, i10);
                    int i12 = i3 + 1;
                    if (this.H && i12 >= this.O) {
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
                        int i13 = this.K;
                        if (z) {
                            canvas2.drawCircle(cm.M(36.0f) + i13, cm.M(35.0f) + i, cm.M(23.0f), paint6);
                        } else {
                            rectF.set(cm.M(15.0f) + i13, cm.M(6.0f) + i, cm.M(61.0f) + this.K, cm.M(52.0f) + i);
                            canvas2.drawRoundRect(rectF, cm.M(8.0f), cm.M(8.0f), paint6);
                        }
                        float M2 = cm.M(71.0f) + this.K;
                        float max = Math.max(M2, getMeasuredWidth() - cm.M(z ? 76.0f : 20.0f));
                        rectF.set(M2, cm.M(14.0f) + i, Math.min(cm.M(100.0f) + M2, max), cm.M(22.0f) + i);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        rectF.set(M2, cm.M(z ? 33.0f : 36.0f) + i, Math.min(cm.M(140.0f) + M2, max), cm.M(z ? 41.0f : 44.0f) + i);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        if (z) {
                            rectF.set(M2, cm.M(51.0f) + i, Math.min(cm.M(80.0f) + M2, max), cm.M(59.0f) + i);
                            canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                            if (getMeasuredWidth() - cm.M(68.0f) >= M2) {
                                rectF.set(getMeasuredWidth() - cm.M(68.0f), cm.M(15.0f) + i, getMeasuredWidth() - cm.M(20.0f), cm.M(23.0f) + i);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                            }
                        }
                        i += c2;
                        int i14 = i3 + 1;
                        if (this.H && i14 >= this.O) {
                            break;
                        } else {
                            i3 = i14;
                        }
                    }
                } else if (getViewType() == 19) {
                    int i15 = i;
                    while (i15 <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(le9.w(9.0f, this.K, r1)), cm.M(29.0f) + i15, cm.M(20.0f), paint6);
                        rectF.set(cm.M(76.0f), cm.M(16.0f) + i15, cm.M((i3 % 2 == 0 ? 92 : 128) + 76), cm.M(24.0f) + i15);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        rectF.set(cm.M(76.0f), cm.M(38.0f) + i15, cm.M(240.0f), cm.M(46.0f) + i15);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        Canvas canvas4 = canvas2;
                        Paint paint7 = paint6;
                        canvas4.drawLine(cm.M(76.0f), nk4.i(this, i15), getMeasuredWidth(), nk4.i(this, i15), paint7);
                        canvas2 = canvas4;
                        paint6 = paint7;
                        i15 = nk4.i(this, i15);
                        int i16 = i3 + 1;
                        if (this.H && i16 >= this.O) {
                            break;
                        } else {
                            i3 = i16;
                        }
                    }
                } else if (getViewType() == 1) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(cm.M(9.0f) + r4), (cm.M(78.0f) >> 1) + i, cm.M(25.0f), paint6);
                        rectF.set(cm.M(68.0f), cm.M(20.0f) + i, cm.M(140.0f), cm.M(28.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        rectF.set(cm.M(68.0f), cm.M(42.0f) + i, cm.M(260.0f), cm.M(50.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - cm.M(50.0f), cm.M(20.0f) + i, getMeasuredWidth() - cm.M(12.0f), cm.M(28.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        }
                        i = nk4.i(this, i);
                        int i17 = i3 + 1;
                        if (this.H && i17 >= this.O) {
                            break;
                        } else {
                            i3 = i17;
                        }
                    }
                } else if (getViewType() == 2 || getViewType() == 27) {
                    int i18 = 2;
                    int measuredWidth2 = (getMeasuredWidth() - ((getColumnsCount() - 1) * cm.M(2.0f))) / getColumnsCount();
                    int i19 = getViewType() == 27 ? (int) (measuredWidth2 * 1.25f) : measuredWidth2;
                    int i20 = i;
                    int i21 = 0;
                    while (true) {
                        if (i20 >= getMeasuredHeight() && !this.H) {
                            break;
                        }
                        int i22 = 0;
                        while (i22 < getColumnsCount()) {
                            if (i21 != 0 || i22 >= this.w) {
                                paint2 = paint6;
                                canvas.drawRect((cm.M(2.0f) + measuredWidth2) * i22, i20, r1 + measuredWidth2, i20 + i19, paint2);
                            } else {
                                paint2 = paint6;
                            }
                            i22++;
                            paint6 = paint2;
                        }
                        Paint paint8 = paint6;
                        i20 = le9.w(2.0f, i19, i20);
                        i21++;
                        int i23 = i18;
                        if (this.H && i21 >= i23) {
                            break;
                        }
                        i18 = i23;
                        paint6 = paint8;
                    }
                } else if (getViewType() == 3) {
                    while (i <= getMeasuredHeight()) {
                        rectF.set(cm.M(12.0f), cm.M(8.0f) + i, cm.M(52.0f), cm.M(48.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        rectF.set(cm.M(68.0f), cm.M(12.0f) + i, cm.M(140.0f), cm.M(20.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        rectF.set(cm.M(68.0f), cm.M(34.0f) + i, cm.M(260.0f), cm.M(42.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - cm.M(50.0f), cm.M(12.0f) + i, getMeasuredWidth() - cm.M(12.0f), cm.M(20.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        }
                        i = nk4.i(this, i);
                        int i24 = i3 + 1;
                        if (this.H && i24 >= this.O) {
                            break;
                        } else {
                            i3 = i24;
                        }
                    }
                } else if (getViewType() == 4) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(cm.M(12.0f) + r4), le9.w(6.0f, i, r4), cm.M(44.0f) >> 1, paint6);
                        rectF.set(cm.M(68.0f), cm.M(12.0f) + i, cm.M(140.0f), cm.M(20.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        rectF.set(cm.M(68.0f), cm.M(34.0f) + i, cm.M(260.0f), cm.M(42.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - cm.M(50.0f), cm.M(12.0f) + i, getMeasuredWidth() - cm.M(12.0f), cm.M(20.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        }
                        i = nk4.i(this, i);
                        int i25 = i3 + 1;
                        if (this.H && i25 >= this.O) {
                            break;
                        } else {
                            i3 = i25;
                        }
                    }
                } else if (getViewType() == 5) {
                    while (i <= getMeasuredHeight()) {
                        rectF.set(cm.M(10.0f), cm.M(11.0f) + i, cm.M(62.0f), cm.M(63.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        rectF.set(cm.M(68.0f), cm.M(12.0f) + i, cm.M(140.0f), cm.M(20.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        rectF.set(cm.M(68.0f), cm.M(34.0f) + i, cm.M(268.0f), cm.M(42.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        rectF.set(cm.M(68.0f), cm.M(54.0f) + i, cm.M(188.0f), cm.M(62.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - cm.M(50.0f), cm.M(12.0f) + i, getMeasuredWidth() - cm.M(12.0f), cm.M(20.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        }
                        i = nk4.i(this, i);
                        int i26 = i3 + 1;
                        if (this.H && i26 >= this.O) {
                            break;
                        } else {
                            i3 = i26;
                        }
                    }
                } else if (getViewType() == 6 || getViewType() == 10) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(le9.w(9.0f, this.K, r4)), (cm.M(64.0f) >> 1) + i, cm.M(23.0f), paint6);
                        rectF.set(cm.M(68.0f) + this.K, cm.M(17.0f) + i, cm.M(260.0f) + this.K, cm.M(25.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        rectF.set(cm.M(68.0f) + this.K, cm.M(39.0f) + i, cm.M(140.0f) + this.K, cm.M(47.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - cm.M(50.0f), cm.M(20.0f) + i, getMeasuredWidth() - cm.M(12.0f), cm.M(28.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        }
                        i = nk4.i(this, i);
                        int i27 = i3 + 1;
                        if (this.H && i27 >= this.O) {
                            break;
                        } else {
                            i3 = i27;
                        }
                    }
                } else if (getViewType() == 29) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(le9.w(9.0f, this.K, r4)), (cm.M(64.0f) >> 1) + i, cm.M(23.0f), paint6);
                        rectF.set(cm.M(68.0f) + this.K, cm.M(17.0f) + i, cm.M(260.0f) + this.K, cm.M(25.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        rectF.set(cm.M(68.0f) + this.K, cm.M(39.0f) + i, cm.M(140.0f) + this.K, cm.M(47.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        i = nk4.i(this, i);
                        int i28 = i3 + 1;
                        if (this.H && i28 >= this.O) {
                            break;
                        } else {
                            i3 = i28;
                        }
                    }
                } else if (getViewType() == 33) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(le9.w(13.0f, this.K, r4)), (cm.M(58.0f) >> 1) + i, cm.M(23.0f), paint6);
                        rectF.set(cm.M(72.0f) + this.K, cm.M(17.0f) + i, cm.M(260.0f) + this.K, cm.M(25.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        rectF.set(cm.M(72.0f) + this.K, cm.M(39.0f) + i, cm.M(140.0f) + this.K, cm.M(47.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        i = nk4.i(this, i);
                        int i29 = i3 + 1;
                        if (this.H && i29 >= this.O) {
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
                        if (this.H && i30 >= this.O) {
                            break;
                        } else {
                            i3 = i30;
                        }
                    }
                } else if (getViewType() == 8) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(le9.w(11.0f, this.K, r4)), (cm.M(64.0f) >> 1) + i, cm.M(23.0f), paint6);
                        rectF.set(cm.M(68.0f) + this.K, cm.M(17.0f) + i, cm.M(140.0f) + this.K, cm.M(25.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        rectF.set(cm.M(68.0f) + this.K, cm.M(39.0f) + i, cm.M(260.0f) + this.K, cm.M(47.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - cm.M(50.0f), cm.M(20.0f) + i, getMeasuredWidth() - cm.M(12.0f), cm.M(28.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        }
                        i = nk4.i(this, i);
                        int i31 = i3 + 1;
                        if (this.H && i31 >= this.O) {
                            break;
                        } else {
                            i3 = i31;
                        }
                    }
                } else if (getViewType() == 9) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(cm.M(35.0f)), (c(getMeasuredWidth()) >> 1) + i, cm.M(32.0f) / 2, paint6);
                        rectF.set(cm.M(72.0f), cm.M(16.0f) + i, cm.M(268.0f), cm.M(24.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        rectF.set(cm.M(72.0f), cm.M(38.0f) + i, cm.M(140.0f), cm.M(46.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - cm.M(50.0f), cm.M(16.0f) + i, getMeasuredWidth() - cm.M(12.0f), cm.M(24.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        }
                        i = nk4.i(this, i);
                        int i32 = i3 + 1;
                        if (this.H && i32 >= this.O) {
                            break;
                        } else {
                            i3 = i32;
                        }
                    }
                } else if (getViewType() == 11) {
                    int i33 = 0;
                    while (i <= getMeasuredHeight()) {
                        rectF.set(cm.M(18.0f), cm.M(14.0f), (getMeasuredWidth() * 0.5f) + cm.M(this.Q[0] * 40.0f), cm.M(8.0f) + cm.M(14.0f));
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        rectF.set(getMeasuredWidth() - cm.M(18.0f), cm.M(14.0f), (getMeasuredWidth() - (getMeasuredWidth() * 0.2f)) - cm.M(this.Q[0] * 20.0f), cm.M(8.0f) + cm.M(14.0f));
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                        i = nk4.i(this, i);
                        i33++;
                        if (this.H && i33 >= this.O) {
                            break;
                        }
                    }
                } else if (getViewType() == 12) {
                    int M3 = cm.M(14.0f) + i;
                    while (M3 <= getMeasuredHeight()) {
                        int measuredWidth3 = getMeasuredWidth() / 4;
                        for (int i34 = 0; i34 < 4; i34++) {
                            float f9 = (measuredWidth3 / 2.0f) + (measuredWidth3 * i34);
                            canvas2.drawCircle(f9, (cm.M(56.0f) / 2.0f) + cm.M(7.0f) + M3, cm.M(28.0f), paint6);
                            float M4 = cm.M(16.0f) + cm.M(56.0f) + cm.M(7.0f) + M3;
                            RectF rectF2 = cm.P;
                            rectF2.set(f9 - cm.M(24.0f), M4 - cm.M(4.0f), f9 + cm.M(24.0f), M4 + cm.M(4.0f));
                            canvas2.drawRoundRect(rectF2, cm.M(4.0f), cm.M(4.0f), paint6);
                        }
                        M3 = nk4.i(this, M3);
                        if (this.H) {
                            break;
                        }
                    }
                } else if (getViewType() == 13) {
                    float measuredHeight2 = getMeasuredHeight() / 2.0f;
                    RectF rectF3 = cm.P;
                    rectF3.set(cm.M(40.0f), measuredHeight2 - cm.M(4.0f), getMeasuredWidth() - cm.M(120.0f), cm.M(4.0f) + measuredHeight2);
                    canvas2.drawRoundRect(rectF3, cm.M(4.0f), cm.M(4.0f), paint6);
                    if (this.R == null) {
                        Paint paint9 = new Paint(1);
                        this.R = paint9;
                        paint9.setColor(j6c.t0(j6c.A8));
                    }
                    for (int i35 = 0; i35 < 3; i35++) {
                        canvas2.drawCircle(le9.y(12.0f, i35, cm.M(13.0f) + (getMeasuredWidth() - cm.M(56.0f))), measuredHeight2, cm.M(13.0f), this.R);
                        canvas2.drawCircle(le9.y(12.0f, i35, cm.M(13.0f) + (getMeasuredWidth() - cm.M(56.0f))), measuredHeight2, cm.M(12.0f), paint6);
                    }
                } else {
                    float f10 = 21.0f;
                    if (getViewType() == 14 || getViewType() == 17) {
                        int M5 = cm.M(12.0f);
                        int M6 = cm.M(77.0f);
                        int M7 = cm.M(4.0f);
                        float M8 = cm.M(21.0f);
                        float M9 = cm.M(41.0f);
                        while (M5 < getMeasuredWidth()) {
                            Paint paint10 = this.R;
                            if (paint10 == null) {
                                paint10 = new Paint(i7);
                                this.R = paint10;
                            }
                            paint10.setColor(j6c.u0(j6c.b5, this.P));
                            RectF rectF4 = cm.P;
                            int i36 = M5 + M6;
                            int i37 = i7;
                            float f11 = f10;
                            rectF4.set(cm.M(4.0f) + M5, cm.M(4.0f), i36 - cm.M(4.0f), getMeasuredHeight() - cm.M(4.0f));
                            canvas2.drawRoundRect(rectF4, cm.M(f8), cm.M(f8), paint6);
                            if (getViewType() == 14) {
                                float M10 = cm.M(8.0f) + M7;
                                float f12 = M5;
                                float M11 = cm.M(22.0f) + M7 + f12;
                                rectF.set(M11, M10, M11 + M9, M10 + M8);
                                canvas2.drawRoundRect(rectF, rectF.height() * 0.5f, rectF.height() * 0.5f, this.R);
                                float M12 = cm.M(4.0f) + M8 + M10;
                                float M13 = f12 + cm.M(5.0f) + M7;
                                rectF.set(M13, M12, M13 + M9, M12 + M8);
                                canvas2.drawRoundRect(rectF, rectF.height() * 0.5f, rectF.height() * 0.5f, this.R);
                            } else if (getViewType() == 17) {
                                float M14 = cm.M(5.0f);
                                float M15 = cm.M(32.0f);
                                f = f8;
                                float x = fr1.x(M6, M15, f4, M5);
                                rectF4.set(x, cm.M(f11), M15 + x, cm.M(32.0f) + r13);
                                canvas2.drawRoundRect(rectF4, M14, M14, this.R);
                                canvas2.drawCircle((M6 / 2) + M5, getMeasuredHeight() - cm.M(20.0f), cm.M(8.0f), this.R);
                                M5 = i36;
                                i7 = i37;
                                f10 = f11;
                                f8 = f;
                                f4 = 2.0f;
                            }
                            f = f8;
                            canvas2.drawCircle((M6 / 2) + M5, getMeasuredHeight() - cm.M(20.0f), cm.M(8.0f), this.R);
                            M5 = i36;
                            i7 = i37;
                            f10 = f11;
                            f8 = f;
                            f4 = 2.0f;
                        }
                    } else if (getViewType() == 15) {
                        int M16 = cm.M(23.0f);
                        int M17 = cm.M(4.0f);
                        while (i <= getMeasuredHeight()) {
                            canvas2.drawCircle(a(le9.w(12.0f, this.K, M16)), le9.w(f6, i, M16), M16, paint6);
                            rectF.set(cm.M(74.0f) + this.K, cm.M(12.0f) + i, cm.M(260.0f) + this.K, cm.M(20.0f) + i);
                            b(rectF);
                            float f13 = M17;
                            canvas2.drawRoundRect(rectF, f13, f13, paint6);
                            rectF.set(cm.M(74.0f) + this.K, cm.M(36.0f) + i, cm.M(140.0f) + this.K, cm.M(42.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, f13, f13, paint6);
                            if (this.a0 > 0.0f) {
                                rectF.set(cm.M(73.0f) + this.K, cm.M(62.0f) + i, cm.M(73.0f) + this.K + this.a0, cm.M(94.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, f13, f13, paint6);
                            }
                            i = nk4.i(this, i);
                            int i38 = i3 + 1;
                            if (this.H && i38 >= this.O) {
                                break;
                            }
                            i3 = i38;
                            f6 = 8.0f;
                        }
                    } else if (getViewType() == 16 || getViewType() == 23) {
                        int i39 = 0;
                        while (i <= getMeasuredHeight()) {
                            canvas2.drawCircle(a(le9.w(8.0f, this.K, r5)), cm.M(24.0f) + i, cm.M(18.0f), paint6);
                            rectF.set(cm.M(58.0f) + this.K, cm.M(20.0f) + i, getWidth() - cm.M(53.0f), cm.M(28.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, cm.M(8.0f), cm.M(8.0f), paint6);
                            if (i39 < 4) {
                                canvas2.drawCircle(a(ny6.y(12.0f, getWidth(), r5)), cm.M(24.0f) + i, cm.M(12.0f), paint6);
                            }
                            i = nk4.i(this, i);
                            i39++;
                            if (this.H && i39 >= this.O) {
                                break;
                            }
                        }
                        rectF.set(cm.M(8.0f) + this.K, cm.M(20.0f) + i, getWidth() - cm.M(8.0f), cm.M(28.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(8.0f), cm.M(8.0f), paint6);
                        rectF.set(cm.M(8.0f) + this.K, cm.M(36.0f) + i, getWidth() - cm.M(53.0f), cm.M(44.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, cm.M(8.0f), cm.M(8.0f), paint6);
                    } else {
                        int i40 = this.I;
                        if (i40 == 21) {
                            while (i <= getMeasuredHeight()) {
                                canvas2.drawCircle(a(cm.M(20.0f) + r4), (cm.M(58.0f) >> 1) + i, cm.M(46.0f) >> 1, paint6);
                                rectF.set(cm.M(74.0f), cm.M(16.0f) + i, cm.M(140.0f), cm.M(24.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                                rectF.set(cm.M(74.0f), cm.M(38.0f) + i, cm.M(260.0f), cm.M(46.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                                i = nk4.i(this, i);
                                int i41 = i3 + 1;
                                if (this.H && i41 >= this.O) {
                                    break;
                                } else {
                                    i3 = i41;
                                }
                            }
                        } else if (i40 == 22) {
                            while (i <= getMeasuredHeight()) {
                                canvas2.drawCircle(a(cm.M(20.0f) + r4), le9.w(6.0f, i, r4), cm.M(48.0f) >> 1, paint6);
                                rectF.set(cm.M(76.0f), cm.M(16.0f) + i, cm.M(140.0f), cm.M(24.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                                rectF.set(cm.M(76.0f), cm.M(38.0f) + i, cm.M(260.0f), cm.M(46.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                                i = nk4.i(this, i);
                                int i42 = i3 + 1;
                                if (this.H && i42 >= this.O) {
                                    break;
                                } else {
                                    i3 = i42;
                                }
                            }
                        } else if (i40 == 25) {
                            while (i <= getMeasuredHeight()) {
                                canvas2.drawCircle(cm.M(17.0f) + r4, le9.w(6.0f, i, r4), cm.M(38.0f) >> 1, paint6);
                                rectF.set(cm.M(76.0f), cm.M(21.0f) + i, cm.M(220.0f), cm.M(29.0f) + i);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                                i = nk4.i(this, i);
                                int i43 = i3 + 1;
                                if (this.H && i43 >= this.O) {
                                    break;
                                } else {
                                    i3 = i43;
                                }
                            }
                        } else if (i40 == 26) {
                            while (i <= getMeasuredHeight()) {
                                canvas2.drawCircle(on6.a0 ? ny6.y(21.0f, getMeasuredWidth(), r4) : cm.M(21.0f) + r4, le9.w(16.0f, i, r4), cm.M(21.0f) >> 1, paint6);
                                rectF.set(cm.M(60.0f), cm.M(21.0f) + i, cm.M(190.0f), cm.M(29.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                                rectF.set(getMeasuredWidth() - cm.M(16.0f), cm.M(21.0f) + i, getMeasuredWidth() - cm.M(62.0f), cm.M(29.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                                i = nk4.i(this, i);
                                int i44 = i3 + 1;
                                if (this.H && i44 >= this.O) {
                                    break;
                                } else {
                                    i3 = i44;
                                }
                            }
                        } else if (getViewType() == 28) {
                            while (i <= getMeasuredHeight()) {
                                canvas2.drawCircle(a(le9.w(f7, this.K, r4)), (cm.M(58.0f) >> 1) + i, cm.M(24.0f), paint6);
                                rectF.set(cm.M(68.0f) + this.K, cm.M(17.0f) + i, cm.M(260.0f) + this.K, cm.M(25.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                                rectF.set(cm.M(68.0f) + this.K, cm.M(39.0f) + i, cm.M(140.0f) + this.K, cm.M(47.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                                if (this.x) {
                                    rectF.set(getMeasuredWidth() - cm.M(50.0f), cm.M(20.0f) + i, getMeasuredWidth() - cm.M(12.0f), cm.M(28.0f) + i);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                                }
                                i = nk4.i(this, i);
                                int i45 = i3 + 1;
                                if (this.H && i45 >= this.O) {
                                    break;
                                }
                                i3 = i45;
                                f7 = 10.0f;
                            }
                        } else if (getViewType() == 31) {
                            while (i <= getMeasuredHeight()) {
                                int c3 = c(getMeasuredWidth());
                                float f14 = i;
                                rectF.set(cm.M(18.0f) + this.K, ((c3 - cm.M(22.0f)) / 2.0f) + f14, cm.M(40.0f) + this.K, ((cm.M(22.0f) + c3) / 2.0f) + f14);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(11.0f), cm.M(11.0f), paint6);
                                rectF.set(cm.M(58.0f) + this.K, ((c3 - cm.M(8.0f)) / 2.0f) + f14, y40.z(19.0f, getMeasuredWidth(), cm.M(132.0f) + this.K), ((cm.M(8.0f) + c3) / 2.0f) + f14);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                                i += c3;
                                int i46 = i3 + 1;
                                if (this.H && i46 >= this.O) {
                                    break;
                                } else {
                                    i3 = i46;
                                }
                            }
                        } else if (getViewType() == 32) {
                            while (i <= getMeasuredHeight()) {
                                int c4 = c(getMeasuredWidth());
                                float f15 = i;
                                rectF.set(cm.M(10.0f) + this.K, ((c4 - cm.M(32.0f)) / 2.0f) + f15, cm.M(42.0f) + this.K, ((cm.M(32.0f) + c4) / 2.0f) + f15);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), paint6);
                                rectF.set(cm.M(64.0f) + this.K, (((c4 - cm.M(14.0f)) - cm.M(10.0f)) / 2.0f) + f15, y40.z(19.0f, getMeasuredWidth(), cm.M(118.0f) + this.K), ((cm.M(10.0f) + (c4 - cm.M(14.0f))) / 2.0f) + f15);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                                rectF.set(cm.M(64.0f) + this.K, (((cm.M(14.0f) + c4) - cm.M(8.0f)) / 2.0f) + f15, y40.z(19.0f, getMeasuredWidth(), cm.M(144.0f) + this.K), ((cm.M(8.0f) + (cm.M(14.0f) + c4)) / 2.0f) + f15);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint6);
                                i += c4;
                                int i47 = i3 + 1;
                                if (this.H && i47 >= this.O) {
                                    break;
                                } else {
                                    i3 = i47;
                                }
                            }
                        } else if (getViewType() == 34 || getViewType() == 35 || getViewType() == 36) {
                            rectF.set(this.K, this.J, getMeasuredWidth() - this.K, getMeasuredHeight() - this.J);
                            rectF.inset(cm.M(3.33f), cm.M(4.0f));
                            canvas2.drawRoundRect(rectF, cm.M(11.0f), cm.M(11.0f), paint6);
                        }
                    }
                }
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.H) {
            super.onMeasure(i, i2);
            return;
        }
        int i3 = this.O;
        if (i3 > 1 && this.W) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getAdditionalHeight() + (c(View.MeasureSpec.getSize(i)) * this.O), TLObject.FLAG_30));
        } else if (i3 <= 1 || View.MeasureSpec.getSize(i2) <= 0) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getAdditionalHeight() + c(View.MeasureSpec.getSize(i)), TLObject.FLAG_30));
        } else {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getAdditionalHeight() + Math.min(View.MeasureSpec.getSize(i2), c(View.MeasureSpec.getSize(i)) * this.O), TLObject.FLAG_30));
        }
    }

    public void setGlobalGradientView(js4 js4Var) {
        this.V = js4Var;
    }

    public void setIgnoreHeightCheck(boolean z) {
        this.W = z;
    }

    public void setIsSingleCell(boolean z) {
        this.H = z;
    }

    public void setItemsCount(int i) {
        this.O = i;
    }

    public void setMemberRequestButton(boolean z) {
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(cm.o());
        textPaint.setTextSize(cm.M(14.0f));
        this.a0 = textPaint.measureText(on6.M0(z ? 2131754371 : 2131754366, null)) + cm.M(34.0f);
    }

    public void setPaddingLeft(int i) {
        this.K = i;
        invalidate();
    }

    public void setPaddingTop(int i) {
        this.J = i;
        invalidate();
    }

    public void setUseHeaderOffset(boolean z) {
        this.y = z;
    }

    public void setViewType(int i) {
        this.I = i;
        if (i == 11) {
            Random random = new Random();
            this.Q = new float[2];
            for (int i2 = 0; i2 < 2; i2++) {
                this.Q[i2] = Math.abs(random.nextInt() % 1000) / 1000.0f;
            }
        }
        invalidate();
    }

    @Override // c6c
    public final void updateColors() {
        LinearGradient linearGradient;
        int i;
        js4 js4Var = this.V;
        if (js4Var != null) {
            js4Var.updateColors();
            return;
        }
        int i2 = this.L;
        f6c f6cVar = this.P;
        int u0 = j6c.u0(i2, f6cVar);
        int u02 = j6c.u0(this.M, f6cVar);
        if (this.s == u02 && this.r == u0) {
            return;
        }
        this.r = u0;
        this.s = u02;
        int i3 = this.I;
        if (i3 == 34 || i3 == 35 || i3 == 36) {
            this.a = cm.q.x;
        } else if (this.H || i3 == 13 || i3 == 14 || i3 == 17) {
            this.a = cm.M(200.0f);
        } else {
            this.a = cm.M(600.0f);
        }
        if (this.H || (i = this.I) == 13 || i == 14 || i == 17) {
            LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, this.a, 0.0f, new int[]{u02, u0, u0, u02}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
            this.b = linearGradient2;
            linearGradient = linearGradient2;
        } else {
            linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.a, new int[]{u02, u0, u0, u02}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
            this.b = linearGradient;
        }
        this.c.setShader(linearGradient);
    }

    public js4(Context context) {
        this(context, null);
    }
}
