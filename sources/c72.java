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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class c72 {
    public TextPaint B;
    public TextPaint C;
    public final /* synthetic */ d72 O;
    public d72 a;
    public lq6 b;
    public ImageReceiver c;
    public ImageReceiver d;
    public boolean e;
    public float l;
    public float m;
    public float n;
    public float o;
    public hsa s;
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

    public c72(d72 d72Var) {
        this.O = d72Var;
        this.a = d72Var;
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
        e72 e72Var;
        char c;
        char c2;
        float f2;
        float f3;
        String str;
        int indexOf;
        String str2;
        boolean z2;
        float L;
        float L2;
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
        hsa hsaVar;
        RectF rectF;
        float c5 = c();
        if (this.g == null || this.c == null) {
            return false;
        }
        d72 d72Var = this.O;
        e72 e72Var2 = d72Var.z;
        f72 f72Var = e72Var2.Q;
        float f9 = e72Var2.Q.K == this ? e72Var2.H : 0.0f;
        float R1 = hm.R1(this.j, this.k, c5);
        if (R1 <= 0.0f) {
            return false;
        }
        RectF b = b();
        float L3 = hm.L(rha.U0 - 1);
        RectF rectF2 = this.q;
        float f10 = rectF2.left;
        float f11 = rectF2.top;
        float f12 = rectF2.right;
        float f13 = rectF2.bottom;
        if (c5 < 1.0f && (rectF = this.p) != null) {
            f10 = hm.R1(rectF.left, f10, c5);
            f11 = hm.R1(this.p.top, f11, c5);
            f12 = hm.R1(this.p.right, f12, c5);
            f13 = hm.R1(this.p.bottom, f13, c5);
        }
        float R12 = hm.R1(f10, L3, f9);
        float R13 = hm.R1(f11, L3, f9);
        float R14 = hm.R1(f12, L3, f9);
        float R15 = hm.R1(f13, L3, f9);
        if (z) {
            canvas.save();
            canvas.translate(-b.centerX(), -b.centerY());
        }
        int i = (int) R12;
        int i2 = (int) R13;
        int i3 = (int) R14;
        int i4 = (int) R15;
        this.c.r0(i, i2, i3, i4);
        this.c.i0(b.left, b.top, b.width(), b.height());
        this.c.setAlpha(R1);
        this.c.h(canvas, null);
        lq6 lq6Var = this.b;
        float[] fArr = this.u;
        if (lq6Var == null) {
            f = R13;
            e72Var = e72Var2;
            c = 3;
        } else if (!lq6Var.M || lq6Var.R) {
            f = R13;
            e72Var = e72Var2;
            c = 3;
        } else {
            if (this.e || this.d.n() != null || this.c.n() == null) {
                c3 = 2;
                if (!this.e && this.d.n() != null) {
                    c4 = 1;
                    this.e = true;
                    fArr[c4] = R12;
                    fArr[0] = R12;
                    fArr[3] = R13;
                    fArr[c3] = R13;
                    fArr[5] = R14;
                    fArr[4] = R14;
                    fArr[7] = R15;
                    fArr[6] = R15;
                    canvas.save();
                    this.t.rewind();
                    Path path = this.t;
                    Path.Direction direction = Path.Direction.CW;
                    path.addRoundRect(b, fArr, direction);
                    canvas.clipPath(this.t);
                    if (this.l == 0.0f) {
                        this.t.rewind();
                        f = R13;
                        this.t.addCircle(this.m, this.n, this.l * this.o, direction);
                        canvas.clipPath(this.t, Region.Op.DIFFERENCE);
                    } else {
                        f = R13;
                    }
                    this.d.r0(i, i2, i3, i4);
                    this.d.i0(b.left, b.top, b.width(), b.height());
                    this.d.setAlpha(R1);
                    this.d.h(canvas, null);
                    hsaVar = this.s;
                    if (hsaVar == null) {
                        hsaVar = hsa.e(e72Var2);
                        this.s = hsaVar;
                    }
                    int width = e72Var2.getWidth();
                    int height = e72Var2.getHeight();
                    e72Var = e72Var2;
                    c = 3;
                    c2 = c3;
                    hsaVar.c(canvas, e72Var, width, height, 1.0f, false);
                    canvas.restore();
                    e72Var.invalidate();
                    e72Var.invalidate();
                    f2 = this.w;
                    Bitmap bitmap2 = this.v;
                    if (f2 == 1.0f) {
                        f3 = 255.0f;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                            str = null;
                            this.v = null;
                            e72Var.invalidate();
                            indexOf = ((ArrayList) d72Var.k.f).indexOf(this.b) + d72Var.b;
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
                            L = b.top + hm.L(10.0f);
                            L2 = b.right - hm.L(10.0f);
                            f4 = this.M * R1;
                            int L4 = hm.L(12.0f);
                            int L5 = hm.L(1.2f);
                            float f17 = f3;
                            int i5 = (L4 + L5) << 1;
                            int i6 = L5 << 2;
                            Rect rect = this.I;
                            if (str2 == null && (this.E == null || (str5 = this.F) == null || !str5.equals(str2))) {
                                if (this.E == null) {
                                    this.E = Bitmap.createBitmap(i5, i5, Bitmap.Config.ARGB_8888);
                                }
                                f5 = L;
                                Canvas canvas2 = new Canvas(this.E);
                                canvas2.drawColor(0);
                                if (this.B == null) {
                                    z3 = z2;
                                    TextPaint textPaint = new TextPaint(1);
                                    this.B = textPaint;
                                    textPaint.setTypeface(hm.o());
                                } else {
                                    z3 = z2;
                                }
                                TextPaint textPaint2 = this.B;
                                int i7 = brb.V9;
                                f6 = L2;
                                textPaint2.setColor(brb.v0(i7, f72Var.a));
                                int length = str2.length();
                                float f18 = (length == 0 || length == 1 || length == 2) ? 14.0f : length != 3 ? 8.0f : 10.0f;
                                this.B.setTextSize(hm.L(f18));
                                float f19 = i5 / 2.0f;
                                f7 = f4;
                                int v0 = brb.v0(brb.W9, f72Var.a);
                                Paint paint = this.z;
                                paint.setColor(v0);
                                float f20 = (int) f19;
                                float f21 = L4;
                                canvas2.drawCircle(f20, f20, f21, paint);
                                int R0 = hm.R0(1.0f, 1.0f, -1, brb.v0(i7, f72Var.a));
                                Paint paint2 = this.A;
                                paint2.setColor(R0);
                                paint2.setStyle(Paint.Style.STROKE);
                                paint2.setStrokeWidth(L5);
                                canvas2.drawCircle(f20, f20, f21, paint2);
                                canvas2.drawText(str2, f19 - (this.B.measureText(str2) / 2.0f), f19 + hm.L(1.0f) + hm.L(f18 / 4.0f), this.B);
                                rect.set(0, 0, i5, i5);
                                this.F = str2;
                            } else {
                                f5 = L;
                                z3 = z2;
                                f6 = L2;
                                f7 = f4;
                            }
                            bitmap = this.E;
                            Paint paint3 = this.D;
                            if (bitmap != null) {
                                float f22 = i5 * R1;
                                float f23 = i6;
                                float f24 = f5 - f23;
                                int i8 = (int) (f24 + f22);
                                Rect rect2 = this.J;
                                rect2.set((int) ((f6 - f22) + f23), (int) f24, (int) (f6 + f23), i8);
                                paint3.setAlpha((int) (f7 * f17));
                                canvas.drawBitmap(this.E, rect, rect2, paint3);
                            }
                            float L6 = b.left + hm.L(4.0f);
                            float L7 = b.bottom - hm.L(4.0f);
                            str3 = this.r;
                            float f25 = this.M * R1;
                            if (str3 != null) {
                                Bitmap bitmap3 = this.G;
                                Rect rect3 = this.K;
                                if (bitmap3 == null || (str4 = this.H) == null || !str4.equals(str3)) {
                                    if (this.C == null) {
                                        TextPaint textPaint3 = new TextPaint(1);
                                        this.C = textPaint3;
                                        textPaint3.setTypeface(hm.o());
                                        this.C.setColor(-1);
                                    }
                                    float L8 = hm.L(12.0f);
                                    this.C.setTextSize(L8);
                                    float intrinsicWidth = f72Var.O.getIntrinsicWidth() + this.C.measureText(str3) + hm.L(15.0f);
                                    Drawable drawable = f72Var.O;
                                    float max = Math.max(L8, hm.L(4.0f) + f72Var.O.getIntrinsicHeight());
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
                                    RectF rectF3 = hm.P;
                                    rectF3.set(0.0f, 0.0f, intrinsicWidth, max);
                                    canvas3.drawRoundRect(rectF3, hm.L(4.0f), hm.L(4.0f), brb.i2);
                                    int L9 = hm.L(5.0f);
                                    int intrinsicHeight = (int) ((max - drawable.getIntrinsicHeight()) / 2.0f);
                                    drawable.setBounds(L9, intrinsicHeight, drawable.getIntrinsicWidth() + L9, drawable.getIntrinsicHeight() + intrinsicHeight);
                                    drawable.draw(canvas3);
                                    canvas3.drawText(str3, hm.L(18.0f), L8 + hm.L(-0.7f), this.C);
                                    rect3.set(0, 0, ceil, ceil2);
                                    this.H = str3;
                                } else {
                                    f8 = f25;
                                }
                                int width2 = this.G.getWidth();
                                Rect rect4 = this.L;
                                rect4.set((int) L6, (int) (L7 - (this.G.getHeight() * R1)), (int) ((width2 * R1) + L6), (int) L7);
                                paint3.setAlpha((int) (f8 * f17));
                                canvas.drawBitmap(this.G, rect3, rect4, paint3);
                            }
                            if (z) {
                                canvas.restore();
                            }
                            return c5 < 1.0f || z3;
                        }
                    } else if (bitmap2 != null) {
                        fArr[1] = R12;
                        fArr[0] = R12;
                        fArr[c] = f;
                        fArr[c2] = f;
                        fArr[5] = R14;
                        fArr[4] = R14;
                        fArr[7] = R15;
                        fArr[6] = R15;
                        canvas.save();
                        this.t.rewind();
                        this.t.addRoundRect(b, fArr, Path.Direction.CW);
                        canvas.clipPath(this.t);
                        f3 = 255.0f;
                        float z4 = ow6.z(Math.min(16L, SystemClock.elapsedRealtime() - this.h), 250.0f, this.w, 1.0f);
                        this.w = z4;
                        Paint paint4 = this.x;
                        paint4.setAlpha((int) ((1.0f - z4) * 255.0f));
                        canvas.drawBitmap(this.v, b.left, b.top, paint4);
                        canvas.restore();
                        e72Var.invalidate();
                    } else {
                        f3 = 255.0f;
                    }
                    str = null;
                    indexOf = ((ArrayList) d72Var.k.f).indexOf(this.b) + d72Var.b;
                    if (indexOf < 0) {
                    }
                    if (!this.c.R0) {
                    }
                    if (Math.abs(this.M - f14) <= 0.01f) {
                    }
                    if (z2) {
                    }
                    L = b.top + hm.L(10.0f);
                    L2 = b.right - hm.L(10.0f);
                    f4 = this.M * R1;
                    int L42 = hm.L(12.0f);
                    int L52 = hm.L(1.2f);
                    float f172 = f3;
                    int i52 = (L42 + L52) << 1;
                    int i62 = L52 << 2;
                    Rect rect5 = this.I;
                    if (str2 == null) {
                    }
                    f5 = L;
                    z3 = z2;
                    f6 = L2;
                    f7 = f4;
                    bitmap = this.E;
                    Paint paint32 = this.D;
                    if (bitmap != null) {
                    }
                    float L62 = b.left + hm.L(4.0f);
                    float L72 = b.bottom - hm.L(4.0f);
                    str3 = this.r;
                    float f252 = this.M * R1;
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
            fArr[c4] = R12;
            fArr[0] = R12;
            fArr[3] = R13;
            fArr[c3] = R13;
            fArr[5] = R14;
            fArr[4] = R14;
            fArr[7] = R15;
            fArr[6] = R15;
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
            this.d.setAlpha(R1);
            this.d.h(canvas, null);
            hsaVar = this.s;
            if (hsaVar == null) {
            }
            int width3 = e72Var2.getWidth();
            int height2 = e72Var2.getHeight();
            e72Var = e72Var2;
            c = 3;
            c2 = c3;
            hsaVar.c(canvas, e72Var, width3, height2, 1.0f, false);
            canvas.restore();
            e72Var.invalidate();
            e72Var.invalidate();
            f2 = this.w;
            Bitmap bitmap22 = this.v;
            if (f2 == 1.0f) {
            }
            str = null;
            indexOf = ((ArrayList) d72Var.k.f).indexOf(this.b) + d72Var.b;
            if (indexOf < 0) {
            }
            if (!this.c.R0) {
            }
            if (Math.abs(this.M - f14) <= 0.01f) {
            }
            if (z2) {
            }
            L = b.top + hm.L(10.0f);
            L2 = b.right - hm.L(10.0f);
            f4 = this.M * R1;
            int L422 = hm.L(12.0f);
            int L522 = hm.L(1.2f);
            float f1722 = f3;
            int i522 = (L422 + L522) << 1;
            int i622 = L522 << 2;
            Rect rect52 = this.I;
            if (str2 == null) {
            }
            f5 = L;
            z3 = z2;
            f6 = L2;
            f7 = f4;
            bitmap = this.E;
            Paint paint322 = this.D;
            if (bitmap != null) {
            }
            float L622 = b.left + hm.L(4.0f);
            float L722 = b.bottom - hm.L(4.0f);
            str3 = this.r;
            float f2522 = this.M * R1;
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
        indexOf = ((ArrayList) d72Var.k.f).indexOf(this.b) + d72Var.b;
        if (indexOf < 0) {
        }
        if (!this.c.R0) {
        }
        if (Math.abs(this.M - f14) <= 0.01f) {
        }
        if (z2) {
        }
        L = b.top + hm.L(10.0f);
        L2 = b.right - hm.L(10.0f);
        f4 = this.M * R1;
        int L4222 = hm.L(12.0f);
        int L5222 = hm.L(1.2f);
        float f17222 = f3;
        int i5222 = (L4222 + L5222) << 1;
        int i6222 = L5222 << 2;
        Rect rect522 = this.I;
        if (str2 == null) {
        }
        f5 = L;
        z3 = z2;
        f6 = L2;
        f7 = f4;
        bitmap = this.E;
        Paint paint3222 = this.D;
        if (bitmap != null) {
        }
        float L6222 = b.left + hm.L(4.0f);
        float L7222 = b.bottom - hm.L(4.0f);
        str3 = this.r;
        float f25222 = this.M * R1;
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
        e72 e72Var = this.O.z;
        c72 c72Var = e72Var.Q.K;
        if (c72Var != null && c72Var.b == this.b) {
            f = e72Var.H;
        }
        float R1 = (((1.0f - f) * 0.2f) + 0.8f) * hm.R1(this.j, this.k, c());
        RectF e = e(c());
        float f2 = 1.0f - R1;
        float f3 = R1 + 1.0f;
        e.set(ow6.d(e.width(), f2, 2.0f, e.left), ((e.height() * f2) / 2.0f) + e.top, ow6.d(e.width(), f3, 2.0f, e.left), ((e.height() * f3) / 2.0f) + e.top);
        return e;
    }

    public final float c() {
        return this.O.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - this.h) / 200.0f));
    }

    public final Object clone() {
        c72 c72Var = new c72(this.O);
        c72Var.g.set(this.g);
        c72Var.c = this.c;
        c72Var.b = this.b;
        return c72Var;
    }

    public final void d(z62 z62Var, k67 k67Var, boolean z) {
        RectF rectF = this.g;
        if (z62Var == null || k67Var == null) {
            if (!z) {
                this.j = 0.0f;
                this.k = 0.0f;
                return;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.j = hm.R1(this.j, this.k, c());
            RectF rectF2 = this.f;
            if (rectF2 != null) {
                hm.X1(rectF2, rectF, c(), this.f);
            }
            this.k = 0.0f;
            this.h = elapsedRealtime;
            return;
        }
        this.i = k67Var.l;
        RectF rectF3 = this.q;
        if (z) {
            float c = c();
            RectF rectF4 = this.f;
            if (rectF4 != null) {
                hm.X1(rectF4, rectF, c, rectF4);
            }
            RectF rectF5 = this.p;
            if (rectF5 != null) {
                hm.X1(rectF5, rectF3, c, rectF5);
            }
            this.j = hm.R1(this.j, this.k, c);
            this.h = SystemClock.elapsedRealtime();
        }
        float f = k67Var.o;
        float f2 = z62Var.b;
        float f3 = f / f2;
        float f4 = k67Var.n;
        float f5 = z62Var.a;
        float f6 = f4 / f5;
        float f7 = k67Var.e / f2;
        float f8 = k67Var.f / f5;
        this.k = 1.0f;
        rectF.set(f3, f6, f7 + f3, f8 + f6);
        float L = hm.L(2.0f);
        float L2 = hm.L(rha.U0 - 1);
        int i = this.i;
        float f9 = (i & 5) == 5 ? L2 : L;
        float f10 = (i & 6) == 6 ? L2 : L;
        float f11 = (i & 10) == 10 ? L2 : L;
        if ((i & 9) == 9) {
            L = L2;
        }
        rectF3.set(f9, f10, f11, L);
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
        d72 d72Var = this.O;
        int i = d72Var.m;
        RectF rectF2 = this.y;
        RectF rectF3 = this.g;
        if (rectF3 == null || this.c == null) {
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            return rectF2;
        }
        float f2 = (rectF3.left * d72Var.r) + d72Var.n;
        float f3 = (rectF3.top * d72Var.s) + d72Var.p;
        float width = rectF3.width() * d72Var.r;
        float height = rectF3.height() * d72Var.s;
        if (f < 1.0f && (rectF = this.f) != null) {
            f2 = hm.R1((rectF.left * d72Var.r) + d72Var.n, f2, f);
            f3 = hm.R1((this.f.top * d72Var.s) + d72Var.p, f3, f);
            width = hm.R1(this.f.width() * d72Var.r, width, f);
            height = hm.R1(this.f.height() * d72Var.s, height, f);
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

    public final void f(lq6 lq6Var) {
        e72 e72Var = this.O.z;
        this.b = lq6Var;
        if (lq6Var.b) {
            this.r = hm.g0(lq6Var.E, false, false);
        } else {
            this.r = null;
        }
        ImageReceiver imageReceiver = this.c;
        if (imageReceiver == null) {
            this.c = new ImageReceiver(e72Var);
            this.d = new ImageReceiver(e72Var);
            imageReceiver = this.c;
            imageReceiver.h1 = new h11((Object) this, (Object) lq6Var, (byte) 27);
        }
        ImageReceiver imageReceiver2 = imageReceiver;
        int i = lq6Var.C;
        String str = lq6Var.c;
        if (str != null) {
            imageReceiver2.Z(ep5.g(str), null, null, null, brb.R4, 0L, null, null, 0);
            return;
        }
        if (lq6Var.I == null) {
            imageReceiver2.g0(brb.R4);
            return;
        }
        if (lq6Var.b) {
            StringBuilder m = mk9.m(i, "vthumb://", ":");
            m.append(lq6Var.I);
            imageReceiver2.Z(ep5.g(m.toString()), null, null, null, brb.R4, 0L, null, null, 0);
            this.c.u0 = true;
            return;
        }
        imageReceiver2.o0(lq6Var.J, 0, true);
        ImageReceiver imageReceiver3 = this.c;
        StringBuilder m2 = mk9.m(i, "thumb://", ":");
        m2.append(lq6Var.I);
        imageReceiver3.Z(ep5.g(m2.toString()), null, null, null, brb.R4, 0L, null, null, 0);
    }
}
