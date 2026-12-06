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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class r72 {
    public TextPaint B;
    public TextPaint C;
    public final /* synthetic */ s72 O;
    public s72 a;
    public ct6 b;
    public ImageReceiver c;
    public ImageReceiver d;
    public boolean e;
    public float l;
    public float m;
    public float n;
    public float o;
    public zwa s;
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

    public r72(s72 s72Var) {
        this.O = s72Var;
        this.a = s72Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x050c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x050e A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x03f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Canvas canvas, boolean z) {
        float f;
        t72 t72Var;
        char c;
        char c2;
        float f2;
        float f3;
        String str;
        int indexOf;
        String str2;
        boolean z2;
        float M;
        float M2;
        float f4;
        float f5;
        boolean z3;
        float f6;
        float f7;
        Bitmap bitmap;
        String str3;
        float f8;
        String str4;
        String str5;
        char c3;
        char c4;
        zwa zwaVar;
        RectF rectF;
        float c5 = c();
        if (this.g == null || this.c == null) {
            return false;
        }
        s72 s72Var = this.O;
        t72 t72Var2 = s72Var.z;
        u72 u72Var = t72Var2.Q;
        float f9 = t72Var2.Q.V == this ? t72Var2.H : 0.0f;
        float T1 = ul.T1(this.j, this.k, c5);
        if (T1 <= 0.0f) {
            return false;
        }
        RectF b = b();
        float M3 = ul.M(fma.T0 - 1);
        RectF rectF2 = this.q;
        float f10 = rectF2.left;
        float f11 = rectF2.top;
        float f12 = rectF2.right;
        float f13 = rectF2.bottom;
        if (c5 < 1.0f && (rectF = this.p) != null) {
            f10 = ul.T1(rectF.left, f10, c5);
            f11 = ul.T1(this.p.top, f11, c5);
            f12 = ul.T1(this.p.right, f12, c5);
            f13 = ul.T1(this.p.bottom, f13, c5);
        }
        float T12 = ul.T1(f10, M3, f9);
        float T13 = ul.T1(f11, M3, f9);
        float T14 = ul.T1(f12, M3, f9);
        float T15 = ul.T1(f13, M3, f9);
        if (z) {
            canvas.save();
            canvas.translate(-b.centerX(), -b.centerY());
        }
        int i = (int) T12;
        int i2 = (int) T13;
        int i3 = (int) T14;
        int i4 = (int) T15;
        this.c.r0(i, i2, i3, i4);
        this.c.i0(b.left, b.top, b.width(), b.height());
        this.c.setAlpha(T1);
        this.c.h(canvas, null);
        ct6 ct6Var = this.b;
        float[] fArr = this.u;
        if (ct6Var == null) {
            f = T13;
            t72Var = t72Var2;
            c = 3;
        } else if (!ct6Var.M || ct6Var.R) {
            f = T13;
            t72Var = t72Var2;
            c = 3;
        } else {
            if (this.e || this.d.n() != null || this.c.n() == null) {
                c3 = 2;
                if (!this.e && this.d.n() != null) {
                    c4 = 1;
                    this.e = true;
                    fArr[c4] = T12;
                    fArr[0] = T12;
                    fArr[3] = T13;
                    fArr[c3] = T13;
                    fArr[5] = T14;
                    fArr[4] = T14;
                    fArr[7] = T15;
                    fArr[6] = T15;
                    canvas.save();
                    this.t.rewind();
                    Path path = this.t;
                    Path.Direction direction = Path.Direction.CW;
                    path.addRoundRect(b, fArr, direction);
                    canvas.clipPath(this.t);
                    if (this.l == 0.0f) {
                        this.t.rewind();
                        f = T13;
                        this.t.addCircle(this.m, this.n, this.l * this.o, direction);
                        canvas.clipPath(this.t, Region.Op.DIFFERENCE);
                    } else {
                        f = T13;
                    }
                    this.d.r0(i, i2, i3, i4);
                    this.d.i0(b.left, b.top, b.width(), b.height());
                    this.d.setAlpha(T1);
                    this.d.h(canvas, null);
                    zwaVar = this.s;
                    if (zwaVar == null) {
                        zwaVar = zwa.e(t72Var2);
                        this.s = zwaVar;
                    }
                    int width = t72Var2.getWidth();
                    int height = t72Var2.getHeight();
                    t72Var = t72Var2;
                    c = 3;
                    c2 = c3;
                    zwaVar.c(canvas, t72Var, width, height, 1.0f, false);
                    canvas.restore();
                    t72Var.invalidate();
                    t72Var.invalidate();
                    f2 = this.w;
                    Bitmap bitmap2 = this.v;
                    if (f2 == 1.0f) {
                        f3 = 255.0f;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            str = null;
                            this.v = null;
                            t72Var.invalidate();
                            indexOf = ((ArrayList) s72Var.k.f).indexOf(this.b) + s72Var.b;
                            if (indexOf < 0) {
                                str2 = (indexOf + 1) + "";
                            } else {
                                str2 = str;
                            }
                            float f14 = !this.c.R0 ? 1.0f : 0.0f;
                            z2 = Math.abs(this.M - f14) <= 0.01f;
                            if (z2) {
                                long min = Math.min(17L, SystemClock.elapsedRealtime() - this.N);
                                this.N = SystemClock.elapsedRealtime();
                                float f15 = min / 100.0f;
                                float f16 = this.M;
                                if (f14 < f16) {
                                    this.M = Math.max(0.0f, f16 - f15);
                                } else {
                                    this.M = Math.min(1.0f, f16 + f15);
                                }
                            }
                            M = b.top + ul.M(10.0f);
                            M2 = b.right - ul.M(10.0f);
                            f4 = this.M * T1;
                            int M4 = ul.M(12.0f);
                            int M5 = ul.M(1.2f);
                            float f17 = f3;
                            int i5 = (M4 + M5) << 1;
                            int i6 = M5 << 2;
                            Rect rect = this.I;
                            if (str2 == null && (this.E == null || (str5 = this.F) == null || !str5.equals(str2))) {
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
                                    textPaint.setTypeface(ul.o());
                                } else {
                                    z3 = z2;
                                }
                                TextPaint textPaint2 = this.B;
                                int i7 = svb.V9;
                                f6 = M2;
                                textPaint2.setColor(svb.w0(i7, u72Var.c));
                                int length = str2.length();
                                float f18 = (length == 0 || length == 1 || length == 2) ? 14.0f : length != 3 ? 8.0f : 10.0f;
                                this.B.setTextSize(ul.M(f18));
                                float f19 = i5 / 2.0f;
                                f7 = f4;
                                int w0 = svb.w0(svb.W9, u72Var.c);
                                Paint paint = this.z;
                                paint.setColor(w0);
                                float f20 = (int) f19;
                                float f21 = M4;
                                canvas2.drawCircle(f20, f20, f21, paint);
                                int S0 = ul.S0(1.0f, 1.0f, -1, svb.w0(i7, u72Var.c));
                                Paint paint2 = this.A;
                                paint2.setColor(S0);
                                paint2.setStyle(Paint.Style.STROKE);
                                paint2.setStrokeWidth(M5);
                                canvas2.drawCircle(f20, f20, f21, paint2);
                                canvas2.drawText(str2, f19 - (this.B.measureText(str2) / 2.0f), f19 + ul.M(1.0f) + ul.M(f18 / 4.0f), this.B);
                                rect.set(0, 0, i5, i5);
                                this.F = str2;
                            } else {
                                f5 = M;
                                z3 = z2;
                                f6 = M2;
                                f7 = f4;
                            }
                            bitmap = this.E;
                            Paint paint3 = this.D;
                            if (bitmap != null) {
                                float f22 = i5 * T1;
                                float f23 = i6;
                                float f24 = f5 - f23;
                                int i8 = (int) (f24 + f22);
                                Rect rect2 = this.J;
                                rect2.set((int) ((f6 - f22) + f23), (int) f24, (int) (f6 + f23), i8);
                                paint3.setAlpha((int) (f7 * f17));
                                canvas.drawBitmap(this.E, rect, rect2, paint3);
                            }
                            float M6 = b.left + ul.M(4.0f);
                            float M7 = b.bottom - ul.M(4.0f);
                            str3 = this.r;
                            float f25 = this.M * T1;
                            if (str3 != null) {
                                Bitmap bitmap3 = this.G;
                                Rect rect3 = this.K;
                                if (bitmap3 == null || (str4 = this.H) == null || !str4.equals(str3)) {
                                    if (this.C == null) {
                                        TextPaint textPaint3 = new TextPaint(1);
                                        this.C = textPaint3;
                                        textPaint3.setTypeface(ul.o());
                                        this.C.setColor(-1);
                                    }
                                    float M8 = ul.M(12.0f);
                                    this.C.setTextSize(M8);
                                    float intrinsicWidth = u72Var.c0.getIntrinsicWidth() + this.C.measureText(str3) + ul.M(15.0f);
                                    Drawable drawable = u72Var.c0;
                                    float max = Math.max(M8, ul.M(4.0f) + u72Var.c0.getIntrinsicHeight());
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
                                    f8 = f25;
                                    Canvas canvas3 = new Canvas(this.G);
                                    RectF rectF3 = ul.P;
                                    rectF3.set(0.0f, 0.0f, intrinsicWidth, max);
                                    canvas3.drawRoundRect(rectF3, ul.M(4.0f), ul.M(4.0f), svb.i2);
                                    int M9 = ul.M(5.0f);
                                    int intrinsicHeight = (int) ((max - drawable.getIntrinsicHeight()) / 2.0f);
                                    drawable.setBounds(M9, intrinsicHeight, drawable.getIntrinsicWidth() + M9, drawable.getIntrinsicHeight() + intrinsicHeight);
                                    drawable.draw(canvas3);
                                    canvas3.drawText(str3, ul.M(18.0f), M8 + ul.M(-0.7f), this.C);
                                    rect3.set(0, 0, ceil, ceil2);
                                    this.H = str3;
                                } else {
                                    f8 = f25;
                                }
                                int width2 = this.G.getWidth();
                                Rect rect4 = this.L;
                                rect4.set((int) M6, (int) (M7 - (this.G.getHeight() * T1)), (int) ((width2 * T1) + M6), (int) M7);
                                paint3.setAlpha((int) (f8 * f17));
                                canvas.drawBitmap(this.G, rect3, rect4, paint3);
                            }
                            if (z) {
                                canvas.restore();
                            }
                            return c5 < 1.0f || z3;
                        }
                    } else if (bitmap2 != null) {
                        fArr[1] = T12;
                        fArr[0] = T12;
                        fArr[c] = f;
                        fArr[c2] = f;
                        fArr[5] = T14;
                        fArr[4] = T14;
                        fArr[7] = T15;
                        fArr[6] = T15;
                        canvas.save();
                        this.t.rewind();
                        this.t.addRoundRect(b, fArr, Path.Direction.CW);
                        canvas.clipPath(this.t);
                        f3 = 255.0f;
                        float z4 = ez6.z(Math.min(16L, SystemClock.elapsedRealtime() - this.h), 250.0f, this.w, 1.0f);
                        this.w = z4;
                        Paint paint4 = this.x;
                        paint4.setAlpha((int) ((1.0f - z4) * 255.0f));
                        canvas.drawBitmap(this.v, b.left, b.top, paint4);
                        canvas.restore();
                        t72Var.invalidate();
                    } else {
                        f3 = 255.0f;
                    }
                    str = null;
                    indexOf = ((ArrayList) s72Var.k.f).indexOf(this.b) + s72Var.b;
                    if (indexOf < 0) {
                    }
                    if (!this.c.R0) {
                    }
                    if (Math.abs(this.M - f14) <= 0.01f) {
                    }
                    if (z2) {
                    }
                    M = b.top + ul.M(10.0f);
                    M2 = b.right - ul.M(10.0f);
                    f4 = this.M * T1;
                    int M42 = ul.M(12.0f);
                    int M52 = ul.M(1.2f);
                    float f172 = f3;
                    int i52 = (M42 + M52) << 1;
                    int i62 = M52 << 2;
                    Rect rect5 = this.I;
                    if (str2 == null) {
                    }
                    f5 = M;
                    z3 = z2;
                    f6 = M2;
                    f7 = f4;
                    bitmap = this.E;
                    Paint paint32 = this.D;
                    if (bitmap != null) {
                    }
                    float M62 = b.left + ul.M(4.0f);
                    float M72 = b.bottom - ul.M(4.0f);
                    str3 = this.r;
                    float f252 = this.M * T1;
                    if (str3 != null) {
                    }
                    if (z) {
                    }
                    if (c5 < 1.0f) {
                        return true;
                    }
                }
            } else {
                this.e = true;
                c3 = 2;
                this.d.f0(Utilities.D(this.c.n(), false));
            }
            c4 = 1;
            fArr[c4] = T12;
            fArr[0] = T12;
            fArr[3] = T13;
            fArr[c3] = T13;
            fArr[5] = T14;
            fArr[4] = T14;
            fArr[7] = T15;
            fArr[6] = T15;
            canvas.save();
            this.t.rewind();
            Path path2 = this.t;
            Path.Direction direction2 = Path.Direction.CW;
            path2.addRoundRect(b, fArr, direction2);
            canvas.clipPath(this.t);
            if (this.l == 0.0f) {
            }
            this.d.r0(i, i2, i3, i4);
            this.d.i0(b.left, b.top, b.width(), b.height());
            this.d.setAlpha(T1);
            this.d.h(canvas, null);
            zwaVar = this.s;
            if (zwaVar == null) {
            }
            int width3 = t72Var2.getWidth();
            int height2 = t72Var2.getHeight();
            t72Var = t72Var2;
            c = 3;
            c2 = c3;
            zwaVar.c(canvas, t72Var, width3, height2, 1.0f, false);
            canvas.restore();
            t72Var.invalidate();
            t72Var.invalidate();
            f2 = this.w;
            Bitmap bitmap22 = this.v;
            if (f2 == 1.0f) {
            }
            str = null;
            indexOf = ((ArrayList) s72Var.k.f).indexOf(this.b) + s72Var.b;
            if (indexOf < 0) {
            }
            if (!this.c.R0) {
            }
            if (Math.abs(this.M - f14) <= 0.01f) {
            }
            if (z2) {
            }
            M = b.top + ul.M(10.0f);
            M2 = b.right - ul.M(10.0f);
            f4 = this.M * T1;
            int M422 = ul.M(12.0f);
            int M522 = ul.M(1.2f);
            float f1722 = f3;
            int i522 = (M422 + M522) << 1;
            int i622 = M522 << 2;
            Rect rect52 = this.I;
            if (str2 == null) {
            }
            f5 = M;
            z3 = z2;
            f6 = M2;
            f7 = f4;
            bitmap = this.E;
            Paint paint322 = this.D;
            if (bitmap != null) {
            }
            float M622 = b.left + ul.M(4.0f);
            float M722 = b.bottom - ul.M(4.0f);
            str3 = this.r;
            float f2522 = this.M * T1;
            if (str3 != null) {
            }
            if (z) {
            }
            if (c5 < 1.0f) {
            }
        }
        c2 = 2;
        f2 = this.w;
        Bitmap bitmap222 = this.v;
        if (f2 == 1.0f) {
        }
        str = null;
        indexOf = ((ArrayList) s72Var.k.f).indexOf(this.b) + s72Var.b;
        if (indexOf < 0) {
        }
        if (!this.c.R0) {
        }
        if (Math.abs(this.M - f14) <= 0.01f) {
        }
        if (z2) {
        }
        M = b.top + ul.M(10.0f);
        M2 = b.right - ul.M(10.0f);
        f4 = this.M * T1;
        int M4222 = ul.M(12.0f);
        int M5222 = ul.M(1.2f);
        float f17222 = f3;
        int i5222 = (M4222 + M5222) << 1;
        int i6222 = M5222 << 2;
        Rect rect522 = this.I;
        if (str2 == null) {
        }
        f5 = M;
        z3 = z2;
        f6 = M2;
        f7 = f4;
        bitmap = this.E;
        Paint paint3222 = this.D;
        if (bitmap != null) {
        }
        float M6222 = b.left + ul.M(4.0f);
        float M7222 = b.bottom - ul.M(4.0f);
        str3 = this.r;
        float f25222 = this.M * T1;
        if (str3 != null) {
        }
        if (z) {
        }
        if (c5 < 1.0f) {
        }
    }

    public final RectF b() {
        float f = 0.0f;
        if (this.g == null || this.c == null) {
            RectF rectF = this.y;
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            return rectF;
        }
        t72 t72Var = this.O.z;
        r72 r72Var = t72Var.Q.V;
        if (r72Var != null && r72Var.b == this.b) {
            f = t72Var.H;
        }
        float T1 = (((1.0f - f) * 0.2f) + 0.8f) * ul.T1(this.j, this.k, c());
        RectF e = e(c());
        float f2 = 1.0f - T1;
        float f3 = T1 + 1.0f;
        e.set(ez6.d(e.width(), f2, 2.0f, e.left), ((e.height() * f2) / 2.0f) + e.top, ez6.d(e.width(), f3, 2.0f, e.left), ((e.height() * f3) / 2.0f) + e.top);
        return e;
    }

    public final float c() {
        return this.O.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - this.h) / 200.0f));
    }

    public final Object clone() {
        r72 r72Var = new r72(this.O);
        r72Var.g.set(this.g);
        r72Var.c = this.c;
        r72Var.b = this.b;
        return r72Var;
    }

    public final void d(o72 o72Var, c97 c97Var, boolean z) {
        RectF rectF = this.g;
        if (o72Var == null || c97Var == null) {
            if (!z) {
                this.j = 0.0f;
                this.k = 0.0f;
                return;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.j = ul.T1(this.j, this.k, c());
            RectF rectF2 = this.f;
            if (rectF2 != null) {
                ul.X1(c(), rectF2, rectF, this.f);
            }
            this.k = 0.0f;
            this.h = elapsedRealtime;
            return;
        }
        this.i = c97Var.l;
        RectF rectF3 = this.q;
        if (z) {
            float c = c();
            RectF rectF4 = this.f;
            if (rectF4 != null) {
                ul.X1(c, rectF4, rectF, rectF4);
            }
            RectF rectF5 = this.p;
            if (rectF5 != null) {
                ul.X1(c, rectF5, rectF3, rectF5);
            }
            this.j = ul.T1(this.j, this.k, c);
            this.h = SystemClock.elapsedRealtime();
        }
        float f = c97Var.o;
        float f2 = o72Var.b;
        float f3 = f / f2;
        float f4 = c97Var.n;
        float f5 = o72Var.a;
        float f6 = f4 / f5;
        float f7 = c97Var.e / f2;
        float f8 = c97Var.f / f5;
        this.k = 1.0f;
        rectF.set(f3, f6, f7 + f3, f8 + f6);
        float M = ul.M(2.0f);
        float M2 = ul.M(fma.T0 - 1);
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
        s72 s72Var = this.O;
        int i = s72Var.m;
        RectF rectF2 = this.y;
        RectF rectF3 = this.g;
        if (rectF3 == null || this.c == null) {
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            return rectF2;
        }
        float f2 = (rectF3.left * s72Var.r) + s72Var.n;
        float f3 = (rectF3.top * s72Var.s) + s72Var.p;
        float width = rectF3.width() * s72Var.r;
        float height = rectF3.height() * s72Var.s;
        if (f < 1.0f && (rectF = this.f) != null) {
            f2 = ul.T1((rectF.left * s72Var.r) + s72Var.n, f2, f);
            f3 = ul.T1((this.f.top * s72Var.s) + s72Var.p, f3, f);
            width = ul.T1(this.f.width() * s72Var.r, width, f);
            height = ul.T1(this.f.height() * s72Var.s, height, f);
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

    public final void f(ct6 ct6Var) {
        t72 t72Var = this.O.z;
        this.b = ct6Var;
        if (ct6Var.b) {
            this.r = ul.h0(ct6Var.E, false, false);
        } else {
            this.r = null;
        }
        ImageReceiver imageReceiver = this.c;
        if (imageReceiver == null) {
            this.c = new ImageReceiver(t72Var);
            this.d = new ImageReceiver(t72Var);
            imageReceiver = this.c;
            imageReceiver.h1 = new l11((Object) this, (Object) ct6Var, (byte) 27);
        }
        ImageReceiver imageReceiver2 = imageReceiver;
        int i = ct6Var.C;
        String str = ct6Var.c;
        if (str != null) {
            imageReceiver2.Z(sr5.g(str), null, null, null, svb.R4, 0L, null, null, 0);
            return;
        }
        if (ct6Var.I == null) {
            imageReceiver2.g0(svb.R4);
            return;
        }
        if (ct6Var.b) {
            StringBuilder m = to9.m(i, "vthumb://", ":");
            m.append(ct6Var.I);
            imageReceiver2.Z(sr5.g(m.toString()), null, null, null, svb.R4, 0L, null, null, 0);
            this.c.u0 = true;
            return;
        }
        imageReceiver2.o0(ct6Var.J, 0, true);
        ImageReceiver imageReceiver3 = this.c;
        StringBuilder m2 = to9.m(i, "thumb://", ":");
        m2.append(ct6Var.I);
        imageReceiver3.Z(sr5.g(m2.toString()), null, null, null, svb.R4, 0L, null, null, 0);
    }
}
