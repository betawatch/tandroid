// default package

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Build;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class n15 extends Drawable {
    public static u15 H = new u15();
    public float A;
    public int B;
    public Integer C;
    public long D;
    public Bitmap E;
    public Paint F;
    public int G;
    public final ViewGroup a;
    public final nvb b;
    public final Paint c;
    public final Paint d;
    public final RectF e;
    private final Path f;
    public final boolean g;
    public TL_stars.starGiftAttributeBackdrop h;
    public int i;
    public RadialGradient j;
    public final Matrix k;
    public final m15 l;
    public int[] m;
    public LinearGradient n;
    private final Path o;
    public final Matrix p;
    public boolean q;
    public final Paint r;
    public final zm s;
    public float t;
    public boolean u;
    public int v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    public n15(ViewGroup viewGroup, nvb nvbVar, boolean z) {
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.e = new RectF();
        this.f = new Path();
        this.k = new Matrix();
        this.o = new Path();
        this.p = new Matrix();
        Paint paint3 = new Paint(1);
        this.r = paint3;
        this.s = new zm(new sk4(this, (byte) 20), 320L, n63.h);
        this.t = ul.M(11.0f);
        this.w = true;
        this.x = false;
        this.B = svb.d6;
        this.a = viewGroup;
        this.b = nvbVar;
        m15 m15Var = new m15(this, viewGroup, ul.M(28.0f));
        this.l = m15Var;
        viewGroup.addOnAttachStateChangeListener(new jd(this, (byte) 10));
        if (viewGroup.isAttachedToWindow()) {
            m15Var.a();
        }
        this.g = z;
        int t0 = svb.t0(nvbVar);
        this.y = t0;
        paint.setColor(t0);
        a(z);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint2.setStyle(style);
    }

    public final void a(boolean z) {
        int w0 = z ? svb.w0(svb.a6, this.b) : 0;
        if (this.u != z || (z && this.v != w0)) {
            this.u = z;
            Paint paint = this.c;
            if (!z) {
                paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                return;
            }
            float M = ul.M(1.66f);
            float M2 = ul.M(0.33f);
            this.v = w0;
            paint.setShadowLayer(M, 0.0f, M2, w0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x02db, code lost:
    
        if (r6 != null) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, float f) {
        float f2;
        float f3;
        Bitmap bitmap;
        Paint a;
        BlendMode blendMode;
        Bitmap bitmap2;
        NinePatchDrawable ninePatchDrawable;
        int c;
        Canvas canvas2 = canvas;
        Paint paint = this.c;
        if (paint.getColor() == this.y && (c = c()) != this.y) {
            this.y = c;
            paint.setColor(c);
        }
        Rect bounds = getBounds();
        float d = this.s.d(this.q);
        RectF rectF = this.e;
        rectF.set(bounds);
        if (this.w) {
            rectF.inset(ul.M(3.33f), ul.M(4.0f));
        }
        if (this.h != null) {
            int W1 = ul.W1(0.35f, Math.min(bounds.width(), bounds.height()), Math.max(bounds.width(), bounds.height())) / 2;
            if (this.j == null || this.i != W1) {
                this.i = W1;
                float f4 = W1;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.h;
                int i = stargiftattributebackdrop.center_color | (-16777216);
                this.j = new RadialGradient(0.0f, 0.0f, f4, new int[]{i, i, stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 0.0f, 1.0f}, Shader.TileMode.CLAMP);
            }
            Matrix matrix = this.k;
            matrix.reset();
            matrix.postTranslate(bounds.centerX(), Math.min(ul.M(50.0f), bounds.centerY()));
            this.j.setLocalMatrix(matrix);
            paint.setShader(this.j);
        } else {
            paint.setShader(null);
        }
        int i2 = svb.a6;
        nvb nvbVar = this.b;
        int w0 = svb.w0(i2, nvbVar);
        int c2 = c();
        boolean z = this.t == ((float) ul.M(11.0f)) && w0 == svb.x0(null, i2, false) && c2 == svb.x0(null, svb.d6, false);
        boolean z2 = this.g;
        a(z2 && !z);
        int color = paint.getColor();
        boolean z3 = false;
        if (this.h != null) {
            paint.setAlpha(yt7.d4);
        }
        if (z) {
            if (H == null) {
                H = new u15();
            }
            Rect rect = ul.Q;
            rectF.round(rect);
            if (this.h != null) {
                if (z2) {
                    u15 u15Var = H;
                    NinePatchDrawable ninePatchDrawable2 = u15Var.b;
                    if (ninePatchDrawable2 == null || u15Var.h != w0) {
                        u15Var.h = w0;
                        f2 = 3.33f;
                        ninePatchDrawable2 = e3f.b(u15Var.a, 0, u15Var.g, ul.M(1.66f), w0, 0.0f, ul.M(0.33f), 0);
                        u15Var.b = ninePatchDrawable2;
                    } else {
                        f2 = 3.33f;
                    }
                    it3.h(ninePatchDrawable2, rect);
                    ninePatchDrawable2.draw(canvas2);
                } else {
                    f2 = 3.33f;
                }
                float f5 = this.t;
                canvas2.drawRoundRect(rectF, f5, f5, paint);
            } else {
                f2 = 3.33f;
                u15 u15Var2 = H;
                if (z2) {
                    ninePatchDrawable = u15Var2.f;
                    if (ninePatchDrawable == null || (u15Var2.j != c2 && u15Var2.k != w0)) {
                        u15Var2.j = c2;
                        u15Var2.k = w0;
                        ninePatchDrawable = e3f.b(u15Var2.e, c2, u15Var2.g, ul.M(1.66f), w0, 0.0f, ul.M(0.33f), c2);
                        u15Var2.f = ninePatchDrawable;
                    }
                } else {
                    NinePatchDrawable ninePatchDrawable3 = u15Var2.d;
                    if (ninePatchDrawable3 == null || u15Var2.i != c2) {
                        u15Var2.i = c2;
                        ninePatchDrawable3 = e3f.b(u15Var2.c, c2, u15Var2.g, 0.0f, 0, 0.0f, 0.0f, c2);
                        u15Var2.d = ninePatchDrawable3;
                    }
                    ninePatchDrawable = ninePatchDrawable3;
                }
                it3.h(ninePatchDrawable, rect);
                ninePatchDrawable.draw(canvas2);
            }
        } else {
            f2 = 3.33f;
            float f6 = this.t;
            canvas2.drawRoundRect(rectF, f6, f6, paint);
        }
        paint.setColor(color);
        int[] iArr = this.m;
        m15 m15Var = this.l;
        boolean z4 = (iArr == null && (this.h == null || m15Var.d())) ? false : true;
        if (z4) {
            canvas2.save();
            this.f.rewind();
            Path path = this.f;
            float f7 = this.t;
            path.addRoundRect(rectF, f7, f7, Path.Direction.CW);
            canvas2.clipPath(this.f);
        }
        if (this.m != null) {
            if (this.n == null) {
                this.n = new LinearGradient(0.0f, 0.0f, 100.0f, 0.0f, this.m, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
            }
            Matrix matrix2 = this.p;
            matrix2.reset();
            matrix2.postTranslate(bounds.left, bounds.top);
            matrix2.postRotate((float) ((Math.atan2(bounds.height(), bounds.width()) / 3.141592653589793d) * 180.0d));
            float sqrt = ((float) Math.sqrt(Math.pow(bounds.height(), 2.0d) + Math.pow(bounds.width(), 2.0d))) / 100.0f;
            matrix2.postScale(sqrt, sqrt);
            this.n.setLocalMatrix(matrix2);
            LinearGradient linearGradient = this.n;
            Paint paint2 = this.d;
            paint2.setShader(linearGradient);
            paint2.setStrokeWidth(ul.M(4.66f));
            float f8 = this.t;
            canvas2.drawRoundRect(rectF, f8, f8, paint2);
        }
        if (this.h != null && !m15Var.d()) {
            int i3 = this.h.pattern_color | (-16777216);
            canvas2.save();
            canvas2.translate(bounds.centerX(), bounds.centerY());
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 29) {
                Drawable drawable = m15Var.f[0];
                if (drawable != null && m15Var.d.c == 1.0f && (drawable instanceof jm)) {
                    jm jmVar = (jm) drawable;
                    am amVar = jmVar.k;
                    long h = jmVar.h();
                    if (amVar != null) {
                        f3 = 1.0f;
                        if (h == this.D) {
                            bitmap = amVar.n();
                        }
                        bitmap = null;
                        if (bitmap != null) {
                            if (this.E != bitmap || (a = this.F) == null) {
                                this.E = bitmap;
                                a = t4.a(bitmap);
                                this.F = a;
                                z3 = true;
                            }
                            if (this.G != i3 || z3) {
                                this.G = i3;
                                if (i4 >= 29) {
                                    cm1.l();
                                    blendMode = BlendMode.SRC_IN;
                                    a.setColorFilter(new BlendModeColorFilter(i3, blendMode));
                                } else {
                                    a.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
                                }
                            }
                            if (f < f3) {
                                bitmap2 = bitmap;
                                lya.b(canvas2, 2, this.F, bitmap2, bounds.width(), bounds.height(), f3 - f);
                            } else {
                                bitmap2 = bitmap;
                            }
                            if (f > 0.0f) {
                                canvas2.translate(0.0f, ul.M(-31.0f));
                                lya.b(canvas2, 0, this.F, bitmap2, bounds.width(), bounds.height(), f);
                            }
                            canvas2 = canvas;
                            canvas2.restore();
                        }
                    }
                }
                f3 = 1.0f;
                bitmap = null;
                if (bitmap != null) {
                }
            } else {
                f3 = 1.0f;
            }
            m15Var.k(Integer.valueOf(i3));
            if (f < f3) {
                canvas2 = canvas;
                lya.a(canvas2, 2, m15Var, bounds.width(), bounds.height(), f3 - f, 1.0f);
            } else {
                canvas2 = canvas;
            }
            if (f > 0.0f) {
                canvas2.translate(0.0f, ul.M(-31.0f));
                lya.a(canvas2, 0, m15Var, bounds.width(), bounds.height(), f, 1.0f);
            }
            canvas2.restore();
        }
        if (z4) {
            canvas2.restore();
        }
        if (d > 0.0f) {
            boolean z5 = this.x;
            Paint paint3 = this.r;
            if (!z5) {
                Integer num = this.C;
                paint3.setColor(num != null ? num.intValue() : svb.w0(this.B, nvbVar));
                paint3.setStrokeWidth(ul.T1(0.0f, ul.O(1.667f), d));
                RectF rectF2 = ul.P;
                rectF2.set(rectF);
                float T1 = ul.T1(-ul.O(2.33f), ul.O(f2), d);
                rectF2.inset(T1, T1);
                float T12 = ul.T1(this.t, ul.O(7.33f), d);
                canvas2.drawRoundRect(rectF2, T12, T12, paint3);
                return;
            }
            if (z5) {
                Integer num2 = this.C;
                paint3.setColor(num2 != null ? num2.intValue() : svb.w0(this.B, nvbVar));
                paint3.setStrokeWidth(ul.T1(0.0f, ul.O(3.0f), d));
                RectF rectF3 = ul.P;
                rectF3.set(rectF);
                float T13 = ul.T1(0.0f, ul.O(3.0f) / 2.0f, d);
                rectF3.inset(T13, T13);
                float T14 = ul.T1(this.t, ul.O(10.0f), d);
                canvas2.drawRoundRect(rectF3, T14, T14, paint3);
            }
        }
    }

    public final int c() {
        int t0 = svb.t0(this.b);
        float f = this.A;
        if (f > 0.0f) {
            if (this.z == 0) {
                return svb.r1(1.0f - f, t0);
            }
            if (Color.alpha(t0) != 255) {
                return qo2.f(this.A, t0, this.z);
            }
        }
        return t0;
    }

    public final void d() {
        this.a.invalidate();
        if (getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        b(canvas, 0.0f);
    }

    public final void e(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        if (this.h != stargiftattributebackdrop) {
            this.j = null;
        }
        this.h = stargiftattributebackdrop;
        d();
    }

    public final void f(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.D = 0L;
        m15 m15Var = this.l;
        if (stargiftattributepattern == null) {
            m15Var.g(null, false);
            return;
        }
        m15Var.i(stargiftattributepattern.document, false);
        TLRPC.Document document = stargiftattributepattern.document;
        if (document != null) {
            this.D = document.id;
        }
    }

    public final void g(boolean z, boolean z2) {
        if (this.q == z) {
            return;
        }
        this.q = z;
        if (!z2) {
            this.s.a(z);
        }
        d();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        rect.set(ul.M(3.33f), ul.M(4.0f), ul.M(3.33f), ul.M(4.0f));
        return true;
    }

    public final void h(int[] iArr) {
        if (this.m == iArr) {
            return;
        }
        this.m = iArr;
        this.n = null;
        d();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
