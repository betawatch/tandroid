// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k92 {
    public TextPaint B;
    public TextPaint C;
    public final /* synthetic */ l92 O;
    public l92 a;
    public f17 b;
    public ImageReceiver c;
    public ImageReceiver d;
    public boolean e;
    public float l;
    public float m;
    public float n;
    public float o;
    public r7b s;
    public Bitmap v;
    public RectF f = null;
    public final RectF g = new RectF();
    public long h = 0;
    public int i = 0;
    public float j = 1.0f;
    public float k = 0.0f;
    public RectF p = null;
    public final RectF q = new RectF();
    public String r = null;
    private Path t = new Path();
    public final float[] u = new float[8];
    public float w = 1.0f;
    public final Paint x = new Paint(1);
    public final RectF y = new RectF();
    public final Paint z = new Paint(1);
    public final Paint A = new Paint(1);
    public final Paint D = new Paint(1);
    public Bitmap E = null;
    public String F = null;
    public Bitmap G = null;
    public String H = null;
    public final Rect I = new Rect();
    public final Rect J = new Rect();
    public final Rect K = new Rect();
    public final Rect L = new Rect();
    public float M = 1.0f;
    public long N = 0;

    public k92(l92 l92Var) {
        this.O = l92Var;
        this.a = l92Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0510 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0512 A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x03fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Canvas canvas, boolean z) {
        char c;
        float f;
        m92 m92Var;
        char c2;
        char c3;
        float f2;
        String str;
        float f3;
        float f4;
        int indexOf;
        boolean z2;
        float M;
        float M2;
        float f5;
        boolean z3;
        float f6;
        float f7;
        Bitmap bitmap;
        String str2;
        String str3;
        String str4;
        char c4;
        char c5;
        r7b r7bVar;
        RectF rectF;
        float c6 = c();
        if (this.g == null || this.c == null) {
            return false;
        }
        l92 l92Var = this.O;
        m92 m92Var2 = l92Var.z;
        n92 n92Var = m92Var2.T;
        float f8 = m92Var2.T.b0 == this ? m92Var2.K : 0.0f;
        float V1 = an.V1(this.j, this.k, c6);
        if (V1 <= 0.0f) {
            return false;
        }
        RectF b = b();
        float M3 = an.M(pwa.U0 - 1);
        RectF rectF2 = this.q;
        float f9 = rectF2.left;
        float f10 = rectF2.top;
        float f11 = rectF2.right;
        float f12 = rectF2.bottom;
        if (c6 < 1.0f && (rectF = this.p) != null) {
            f9 = an.V1(rectF.left, f9, c6);
            f10 = an.V1(this.p.top, f10, c6);
            f11 = an.V1(this.p.right, f11, c6);
            f12 = an.V1(this.p.bottom, f12, c6);
        }
        float V12 = an.V1(f9, M3, f8);
        float V13 = an.V1(f10, M3, f8);
        float V14 = an.V1(f11, M3, f8);
        float V15 = an.V1(f12, M3, f8);
        if (z) {
            canvas.save();
            canvas.translate(-b.centerX(), -b.centerY());
        }
        int i = (int) V12;
        int i2 = (int) V13;
        int i3 = (int) V14;
        int i4 = (int) V15;
        this.c.q0(i, i2, i3, i4);
        this.c.h0(b.left, b.top, b.width(), b.height());
        this.c.setAlpha(V1);
        this.c.g(canvas);
        f17 f17Var = this.b;
        float[] fArr = this.u;
        if (f17Var == null) {
            c = 6;
            f = V13;
            m92Var = m92Var2;
            c2 = 3;
        } else {
            if (f17Var.M && !f17Var.R) {
                if (this.e || this.d.m() != null || this.c.m() == null) {
                    c4 = 2;
                    if (!this.e && this.d.m() != null) {
                        c5 = 1;
                        this.e = true;
                        fArr[c5] = V12;
                        fArr[0] = V12;
                        fArr[3] = V13;
                        fArr[c4] = V13;
                        fArr[5] = V14;
                        fArr[4] = V14;
                        fArr[7] = V15;
                        fArr[6] = V15;
                        canvas.save();
                        this.t.rewind();
                        Path path = this.t;
                        Path.Direction direction = Path.Direction.CW;
                        path.addRoundRect(b, fArr, direction);
                        canvas.clipPath(this.t);
                        if (this.l == 0.0f) {
                            this.t.rewind();
                            c = 6;
                            f = V13;
                            this.t.addCircle(this.m, this.n, this.l * this.o, direction);
                            canvas.clipPath(this.t, Region.Op.DIFFERENCE);
                        } else {
                            c = 6;
                            f = V13;
                        }
                        this.d.q0(i, i2, i3, i4);
                        this.d.h0(b.left, b.top, b.width(), b.height());
                        this.d.setAlpha(V1);
                        this.d.g(canvas);
                        r7bVar = this.s;
                        if (r7bVar == null) {
                            r7bVar = r7b.e(m92Var2);
                            this.s = r7bVar;
                        }
                        int width = m92Var2.getWidth();
                        int height = m92Var2.getHeight();
                        m92Var = m92Var2;
                        c2 = 3;
                        c3 = c4;
                        r7bVar.c(canvas, m92Var, width, height, 1.0f, false);
                        canvas.restore();
                        m92Var.invalidate();
                        m92Var.invalidate();
                        f2 = this.w;
                        Bitmap bitmap2 = this.v;
                        str = null;
                        if (f2 == 1.0f) {
                            f3 = V1;
                            f4 = 255.0f;
                            if (bitmap2 != null) {
                                bitmap2.recycle();
                                this.v = null;
                                m92Var.invalidate();
                            }
                        } else if (bitmap2 != null) {
                            fArr[1] = V12;
                            fArr[0] = V12;
                            fArr[c2] = f;
                            fArr[c3] = f;
                            fArr[5] = V14;
                            fArr[4] = V14;
                            fArr[7] = V15;
                            fArr[c] = V15;
                            canvas.save();
                            this.t.rewind();
                            this.t.addRoundRect(b, fArr, Path.Direction.CW);
                            canvas.clipPath(this.t);
                            f4 = 255.0f;
                            f3 = V1;
                            float A = cz6.A(Math.min(16L, SystemClock.elapsedRealtime() - this.h), 250.0f, this.w, 1.0f);
                            this.w = A;
                            Paint paint = this.x;
                            paint.setAlpha((int) ((1.0f - A) * 255.0f));
                            canvas.drawBitmap(this.v, b.left, b.top, paint);
                            canvas.restore();
                            m92Var.invalidate();
                        } else {
                            f3 = V1;
                            f4 = 255.0f;
                        }
                        indexOf = ((ArrayList) l92Var.k.f).indexOf(this.b) + l92Var.b;
                        if (indexOf >= 0) {
                            str = (indexOf + 1) + "";
                        }
                        float f13 = this.c.U0 ? 1.0f : 0.0f;
                        z2 = Math.abs(this.M - f13) > 0.01f;
                        if (z2) {
                            long min = Math.min(17L, SystemClock.elapsedRealtime() - this.N);
                            this.N = SystemClock.elapsedRealtime();
                            float f14 = min / 100.0f;
                            float f15 = this.M;
                            if (f13 < f15) {
                                this.M = Math.max(0.0f, f15 - f14);
                            } else {
                                this.M = Math.min(1.0f, f15 + f14);
                            }
                        }
                        M = b.top + an.M(10.0f);
                        M2 = b.right - an.M(10.0f);
                        float f16 = f3 * this.M;
                        int M4 = an.M(12.0f);
                        int M5 = an.M(1.2f);
                        float f17 = f4;
                        int i5 = (M4 + M5) << 1;
                        int i6 = M5 << 2;
                        Rect rect = this.I;
                        if (str == null && (this.E == null || (str4 = this.F) == null || !str4.equals(str))) {
                            if (this.E == null) {
                                this.E = Bitmap.createBitmap(i5, i5, Bitmap.Config.ARGB_8888);
                            }
                            f5 = M;
                            Canvas canvas2 = new Canvas(this.E);
                            canvas2.drawColor(0);
                            if (this.B == null) {
                                z3 = z2;
                                TextPaint textPaint = new TextPaint(1);
                                this.B = textPaint;
                                textPaint.setTypeface(an.o());
                            } else {
                                z3 = z2;
                            }
                            TextPaint textPaint2 = this.B;
                            int i7 = fqd.P9;
                            f6 = M2;
                            textPaint2.setColor(fqd.u0(i7, n92Var.c));
                            int length = str.length();
                            float f18 = (length == 0 || length == 1 || length == 2) ? 14.0f : length != 3 ? 8.0f : 10.0f;
                            this.B.setTextSize(an.M(f18));
                            float f19 = i5 / 2.0f;
                            f7 = f3;
                            int u0 = fqd.u0(fqd.Q9, n92Var.c);
                            Paint paint2 = this.z;
                            paint2.setColor(u0);
                            float f20 = (int) f19;
                            float f21 = M4;
                            canvas2.drawCircle(f20, f20, f21, paint2);
                            int U0 = an.U0(1.0f, 1.0f, -1, fqd.u0(i7, n92Var.c));
                            Paint paint3 = this.A;
                            paint3.setColor(U0);
                            paint3.setStyle(Paint.Style.STROKE);
                            paint3.setStrokeWidth(M5);
                            canvas2.drawCircle(f20, f20, f21, paint3);
                            canvas2.drawText(str, f19 - (this.B.measureText(str) / 2.0f), f19 + an.M(1.0f) + an.M(f18 / 4.0f), this.B);
                            rect.set(0, 0, i5, i5);
                            this.F = str;
                        } else {
                            f5 = M;
                            z3 = z2;
                            f6 = M2;
                            f7 = f3;
                        }
                        bitmap = this.E;
                        Paint paint4 = this.D;
                        if (bitmap != null) {
                            float f22 = i5 * f7;
                            float f23 = i6;
                            float f24 = f5 - f23;
                            int i8 = (int) (f24 + f22);
                            Rect rect2 = this.J;
                            rect2.set((int) ((f6 - f22) + f23), (int) f24, (int) (f6 + f23), i8);
                            paint4.setAlpha((int) (f16 * f17));
                            canvas.drawBitmap(this.E, rect, rect2, paint4);
                        }
                        float M6 = b.left + an.M(4.0f);
                        float M7 = b.bottom - an.M(4.0f);
                        str2 = this.r;
                        float f25 = f7 * this.M;
                        if (str2 != null) {
                            Bitmap bitmap3 = this.G;
                            Rect rect3 = this.K;
                            if (bitmap3 == null || (str3 = this.H) == null || !str3.equals(str2)) {
                                if (this.C == null) {
                                    TextPaint textPaint3 = new TextPaint(1);
                                    this.C = textPaint3;
                                    textPaint3.setTypeface(an.o());
                                    this.C.setColor(-1);
                                }
                                float M8 = an.M(12.0f);
                                this.C.setTextSize(M8);
                                float intrinsicWidth = n92Var.f0.getIntrinsicWidth() + this.C.measureText(str2) + an.M(15.0f);
                                Drawable drawable = n92Var.f0;
                                float max = Math.max(M8, an.M(4.0f) + n92Var.f0.getIntrinsicHeight());
                                int ceil = (int) Math.ceil(intrinsicWidth);
                                int ceil2 = (int) Math.ceil(max);
                                Bitmap bitmap4 = this.G;
                                if (bitmap4 == null || bitmap4.getWidth() != ceil || this.G.getHeight() != ceil2) {
                                    Bitmap bitmap5 = this.G;
                                    if (bitmap5 != null) {
                                        bitmap5.recycle();
                                    }
                                    this.G = Bitmap.createBitmap(ceil, ceil2, Bitmap.Config.ARGB_8888);
                                }
                                Canvas canvas3 = new Canvas(this.G);
                                RectF rectF3 = an.P;
                                rectF3.set(0.0f, 0.0f, intrinsicWidth, max);
                                canvas3.drawRoundRect(rectF3, an.M(4.0f), an.M(4.0f), fqd.c2);
                                int M9 = an.M(5.0f);
                                int intrinsicHeight = (int) ((max - drawable.getIntrinsicHeight()) / 2.0f);
                                drawable.setBounds(M9, intrinsicHeight, drawable.getIntrinsicWidth() + M9, drawable.getIntrinsicHeight() + intrinsicHeight);
                                drawable.draw(canvas3);
                                canvas3.drawText(str2, an.M(18.0f), M8 + an.M(-0.7f), this.C);
                                rect3.set(0, 0, ceil, ceil2);
                                this.H = str2;
                            }
                            int width2 = this.G.getWidth();
                            Rect rect4 = this.L;
                            rect4.set((int) M6, (int) (M7 - (this.G.getHeight() * f7)), (int) ((width2 * f7) + M6), (int) M7);
                            paint4.setAlpha((int) (f25 * f17));
                            canvas.drawBitmap(this.G, rect3, rect4, paint4);
                        }
                        if (z) {
                            canvas.restore();
                        }
                        return c6 >= 1.0f || z3;
                    }
                } else {
                    this.e = true;
                    c4 = 2;
                    this.d.e0(Utilities.D(this.c.m(), false));
                }
                c5 = 1;
                fArr[c5] = V12;
                fArr[0] = V12;
                fArr[3] = V13;
                fArr[c4] = V13;
                fArr[5] = V14;
                fArr[4] = V14;
                fArr[7] = V15;
                fArr[6] = V15;
                canvas.save();
                this.t.rewind();
                Path path2 = this.t;
                Path.Direction direction2 = Path.Direction.CW;
                path2.addRoundRect(b, fArr, direction2);
                canvas.clipPath(this.t);
                if (this.l == 0.0f) {
                }
                this.d.q0(i, i2, i3, i4);
                this.d.h0(b.left, b.top, b.width(), b.height());
                this.d.setAlpha(V1);
                this.d.g(canvas);
                r7bVar = this.s;
                if (r7bVar == null) {
                }
                int width3 = m92Var2.getWidth();
                int height2 = m92Var2.getHeight();
                m92Var = m92Var2;
                c2 = 3;
                c3 = c4;
                r7bVar.c(canvas, m92Var, width3, height2, 1.0f, false);
                canvas.restore();
                m92Var.invalidate();
                m92Var.invalidate();
                f2 = this.w;
                Bitmap bitmap22 = this.v;
                str = null;
                if (f2 == 1.0f) {
                }
                indexOf = ((ArrayList) l92Var.k.f).indexOf(this.b) + l92Var.b;
                if (indexOf >= 0) {
                }
                if (this.c.U0) {
                }
                if (Math.abs(this.M - f13) > 0.01f) {
                }
                if (z2) {
                }
                M = b.top + an.M(10.0f);
                M2 = b.right - an.M(10.0f);
                float f162 = f3 * this.M;
                int M42 = an.M(12.0f);
                int M52 = an.M(1.2f);
                float f172 = f4;
                int i52 = (M42 + M52) << 1;
                int i62 = M52 << 2;
                Rect rect5 = this.I;
                if (str == null) {
                }
                f5 = M;
                z3 = z2;
                f6 = M2;
                f7 = f3;
                bitmap = this.E;
                Paint paint42 = this.D;
                if (bitmap != null) {
                }
                float M62 = b.left + an.M(4.0f);
                float M72 = b.bottom - an.M(4.0f);
                str2 = this.r;
                float f252 = f7 * this.M;
                if (str2 != null) {
                }
                if (z) {
                }
                if (c6 >= 1.0f) {
                    return true;
                }
            }
            c = 6;
            f = V13;
            m92Var = m92Var2;
            c2 = 3;
        }
        c3 = 2;
        f2 = this.w;
        Bitmap bitmap222 = this.v;
        str = null;
        if (f2 == 1.0f) {
        }
        indexOf = ((ArrayList) l92Var.k.f).indexOf(this.b) + l92Var.b;
        if (indexOf >= 0) {
        }
        if (this.c.U0) {
        }
        if (Math.abs(this.M - f13) > 0.01f) {
        }
        if (z2) {
        }
        M = b.top + an.M(10.0f);
        M2 = b.right - an.M(10.0f);
        float f1622 = f3 * this.M;
        int M422 = an.M(12.0f);
        int M522 = an.M(1.2f);
        float f1722 = f4;
        int i522 = (M422 + M522) << 1;
        int i622 = M522 << 2;
        Rect rect52 = this.I;
        if (str == null) {
        }
        f5 = M;
        z3 = z2;
        f6 = M2;
        f7 = f3;
        bitmap = this.E;
        Paint paint422 = this.D;
        if (bitmap != null) {
        }
        float M622 = b.left + an.M(4.0f);
        float M722 = b.bottom - an.M(4.0f);
        str2 = this.r;
        float f2522 = f7 * this.M;
        if (str2 != null) {
        }
        if (z) {
        }
        if (c6 >= 1.0f) {
        }
    }

    public final RectF b() {
        float f = 0.0f;
        if (this.g == null || this.c == null) {
            RectF rectF = this.y;
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            return rectF;
        }
        m92 m92Var = this.O.z;
        k92 k92Var = m92Var.T.b0;
        if (k92Var != null && k92Var.b == this.b) {
            f = m92Var.K;
        }
        float V1 = (((1.0f - f) * 0.2f) + 0.8f) * an.V1(this.j, this.k, c());
        RectF e = e(c());
        float f2 = 1.0f - V1;
        float f3 = V1 + 1.0f;
        e.set(cz6.c(e.width(), f2, 2.0f, e.left), ((e.height() * f2) / 2.0f) + e.top, cz6.c(e.width(), f3, 2.0f, e.left), ((e.height() * f3) / 2.0f) + e.top);
        return e;
    }

    public final float c() {
        return this.O.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - this.h) / 200.0f));
    }

    public final Object clone() {
        k92 k92Var = new k92(this.O);
        k92Var.g.set(this.g);
        k92Var.c = this.c;
        k92Var.b = this.b;
        return k92Var;
    }

    public final void d(h92 h92Var, zg7 zg7Var, boolean z) {
        RectF rectF = this.g;
        if (h92Var == null || zg7Var == null) {
            if (!z) {
                this.j = 0.0f;
                this.k = 0.0f;
                return;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.j = an.V1(this.j, this.k, c());
            RectF rectF2 = this.f;
            if (rectF2 != null) {
                an.Z1(c(), rectF2, rectF, this.f);
            }
            this.k = 0.0f;
            this.h = elapsedRealtime;
            return;
        }
        this.i = zg7Var.l;
        RectF rectF3 = this.q;
        if (z) {
            float c = c();
            RectF rectF4 = this.f;
            if (rectF4 != null) {
                an.Z1(c, rectF4, rectF, rectF4);
            }
            RectF rectF5 = this.p;
            if (rectF5 != null) {
                an.Z1(c, rectF5, rectF3, rectF5);
            }
            this.j = an.V1(this.j, this.k, c);
            this.h = SystemClock.elapsedRealtime();
        }
        float f = zg7Var.o;
        float f2 = h92Var.b;
        float f3 = f / f2;
        float f4 = zg7Var.n;
        float f5 = h92Var.a;
        float f6 = f4 / f5;
        float f7 = zg7Var.e / f2;
        float f8 = zg7Var.f / f5;
        this.k = 1.0f;
        rectF.set(f3, f6, f7 + f3, f8 + f6);
        float M = an.M(2.0f);
        float M2 = an.M(pwa.U0 - 1);
        int i = this.i;
        float f9 = (i & 5) == 5 ? M2 : M;
        float f10 = (i & 6) == 6 ? M2 : M;
        float f11 = (i & 10) == 10 ? M2 : M;
        if ((i & 9) == 9) {
            M = M2;
        }
        rectF3.set(f9, f10, f11, M);
        if (this.f == null) {
            RectF rectF6 = new RectF();
            this.f = rectF6;
            rectF6.set(rectF);
        }
        if (this.p == null) {
            RectF rectF7 = new RectF();
            this.p = rectF7;
            rectF7.set(rectF3);
        }
    }

    public final RectF e(float f) {
        RectF rectF;
        l92 l92Var = this.O;
        int i = l92Var.m;
        RectF rectF2 = this.y;
        RectF rectF3 = this.g;
        if (rectF3 == null || this.c == null) {
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            return rectF2;
        }
        float f2 = (rectF3.left * l92Var.r) + l92Var.n;
        float f3 = (rectF3.top * l92Var.s) + l92Var.p;
        float width = rectF3.width() * l92Var.r;
        float height = rectF3.height() * l92Var.s;
        if (f < 1.0f && (rectF = this.f) != null) {
            f2 = an.V1((rectF.left * l92Var.r) + l92Var.n, f2, f);
            f3 = an.V1((this.f.top * l92Var.s) + l92Var.p, f3, f);
            width = an.V1(this.f.width() * l92Var.r, width, f);
            height = an.V1(this.f.height() * l92Var.s, height, f);
        }
        int i2 = this.i;
        if ((i2 & 4) == 0) {
            float f4 = i;
            f3 += f4;
            height -= f4;
        }
        if ((i2 & 8) == 0) {
            height -= i;
        }
        if ((i2 & 1) == 0) {
            float f5 = i;
            f2 += f5;
            width -= f5;
        }
        if ((i2 & 2) == 0) {
            width -= i;
        }
        rectF2.set(f2, f3, width + f2, height + f3);
        return rectF2;
    }

    public final void f(f17 f17Var) {
        m92 m92Var = this.O.z;
        this.b = f17Var;
        if (f17Var.b) {
            this.r = an.h0(f17Var.E, false, false);
        } else {
            this.r = null;
        }
        ImageReceiver imageReceiver = this.c;
        if (imageReceiver == null) {
            this.c = new ImageReceiver(m92Var);
            this.d = new ImageReceiver(m92Var);
            imageReceiver = this.c;
            imageReceiver.k1 = new z21((Object) this, (Object) f17Var, (byte) 27);
        }
        ImageReceiver imageReceiver2 = imageReceiver;
        int i = f17Var.C;
        String str = f17Var.c;
        if (str != null) {
            imageReceiver2.Y(mz5.g(str), null, null, null, fqd.L4, 0L, null, null, 0);
            return;
        }
        if (f17Var.I == null) {
            imageReceiver2.f0(fqd.L4);
            return;
        }
        if (f17Var.b) {
            StringBuilder l = uwb.l(i, "vthumb://", ":");
            l.append(f17Var.I);
            imageReceiver2.Y(mz5.g(l.toString()), null, null, null, fqd.L4, 0L, null, null, 0);
            this.c.x0 = true;
            return;
        }
        imageReceiver2.n0(f17Var.J, 0, true);
        ImageReceiver imageReceiver3 = this.c;
        StringBuilder l2 = uwb.l(i, "thumb://", ":");
        l2.append(f17Var.I);
        imageReceiver3.Y(mz5.g(l2.toString()), null, null, null, fqd.L4, 0L, null, null, 0);
    }
}
