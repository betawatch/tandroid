// default package

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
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
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n85 extends Drawable {
    public static u85 G = new u85();
    public int A;
    public Integer B;
    public long C;
    public Bitmap D;
    public Paint E;
    public int F;
    public final View a;
    public final bqd b;
    public final Paint c;
    public final Paint d;
    public final RectF e;
    private final Path f;
    public final boolean g;
    public TL_stars.starGiftAttributeBackdrop h;
    public int i;
    public RadialGradient j;
    public final Matrix k;
    public final m85 l;
    public int[] m;
    public LinearGradient n;
    private final Path o;
    public final Matrix p;
    public boolean q;
    public final Paint r;
    public final go s;
    public float t;
    public boolean u;
    public int v;
    public boolean w;
    public boolean x;
    public int y;
    public float z;

    public n85(bqd bqdVar, View view, boolean z) {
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
        this.s = new go(new ap4(this, (byte) 27), 320L, c93.h);
        this.t = an.M(11.0f);
        this.w = true;
        this.x = false;
        int i = fqd.X5;
        this.A = i;
        this.a = view;
        this.b = bqdVar;
        m85 m85Var = new m85(this, view, an.M(28.0f));
        this.l = m85Var;
        view.addOnAttachStateChangeListener(new ke(this, (byte) 10));
        if (view.isAttachedToWindow()) {
            m85Var.a();
        }
        this.g = z;
        int u0 = fqd.u0(i, bqdVar);
        this.y = u0;
        paint.setColor(u0);
        a(z);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint2.setStyle(style);
    }

    public final void a(boolean z) {
        int u0 = z ? fqd.u0(fqd.U5, this.b) : 0;
        if (this.u != z || (z && this.v != u0)) {
            this.u = z;
            Paint paint = this.c;
            if (!z) {
                paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                return;
            }
            float M = an.M(1.66f);
            float M2 = an.M(0.33f);
            this.v = u0;
            paint.setShadowLayer(M, 0.0f, M2, u0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x030f, code lost:
    
        if (r6 != null) goto L112;
     */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0317  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, float f) {
        float f2;
        float f3;
        char c;
        int i;
        float f4;
        Bitmap bitmap;
        Paint a;
        char c2;
        BlendMode blendMode;
        Bitmap bitmap2;
        NinePatchDrawable ninePatchDrawable;
        Canvas canvas2 = canvas;
        Paint paint = this.c;
        int color = paint.getColor();
        int i2 = this.y;
        bqd bqdVar = this.b;
        if (color == i2) {
            int u0 = fqd.u0(fqd.X5, bqdVar);
            float f5 = this.z;
            if (f5 > 0.0f) {
                u0 = fqd.q1(1.0f - f5, u0);
            }
            if (u0 != this.y) {
                this.y = u0;
                paint.setColor(u0);
            }
        }
        Rect bounds = getBounds();
        float e = this.s.e(this.q);
        RectF rectF = this.e;
        rectF.set(bounds);
        if (this.w) {
            rectF.inset(an.M(3.33f), an.M(4.0f));
        }
        if (this.h != null) {
            int Y1 = an.Y1(0.35f, Math.min(bounds.width(), bounds.height()), Math.max(bounds.width(), bounds.height())) / 2;
            if (this.j == null || this.i != Y1) {
                this.i = Y1;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.h;
                f2 = 1.0f;
                int i3 = stargiftattributebackdrop.center_color | (-16777216);
                this.j = new RadialGradient(0.0f, 0.0f, Y1, new int[]{i3, i3, stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 0.0f, 1.0f}, Shader.TileMode.CLAMP);
            } else {
                f2 = 1.0f;
            }
            Matrix matrix = this.k;
            matrix.reset();
            matrix.postTranslate(bounds.centerX(), Math.min(an.M(50.0f), bounds.centerY()));
            this.j.setLocalMatrix(matrix);
            paint.setShader(this.j);
        } else {
            f2 = 1.0f;
            paint.setShader(null);
        }
        int i4 = fqd.U5;
        int u02 = fqd.u0(i4, bqdVar);
        int i5 = fqd.X5;
        int u03 = fqd.u0(i5, bqdVar);
        float f6 = this.z;
        if (f6 > 0.0f) {
            u03 = fqd.q1(f2 - f6, u03);
        }
        boolean z = this.t == ((float) an.M(11.0f)) && u02 == fqd.v0(null, i4, false) && u03 == fqd.v0(null, i5, false);
        boolean z2 = this.g;
        a(z2 && !z);
        int color2 = paint.getColor();
        if (this.h != null) {
            paint.setAlpha(q28.d4);
        }
        if (z) {
            if (G == null) {
                G = new u85();
            }
            Rect rect = an.Q;
            rectF.round(rect);
            if (this.h != null) {
                if (z2) {
                    u85 u85Var = G;
                    NinePatchDrawable ninePatchDrawable2 = u85Var.b;
                    if (ninePatchDrawable2 == null || u85Var.h != u02) {
                        u85Var.h = u02;
                        c = 0;
                        f3 = 0.0f;
                        i = color2;
                        ninePatchDrawable2 = b1h.b(u85Var.a, 0, u85Var.g, an.M(1.66f), u02, an.M(0.33f), 0);
                        u85Var.b = ninePatchDrawable2;
                    } else {
                        f3 = 0.0f;
                        c = 0;
                        i = color2;
                    }
                    rx3.h(ninePatchDrawable2, rect);
                    ninePatchDrawable2.draw(canvas2);
                } else {
                    f3 = 0.0f;
                    c = 0;
                    i = color2;
                }
                float f7 = this.t;
                canvas2.drawRoundRect(rectF, f7, f7, paint);
            } else {
                f3 = 0.0f;
                c = 0;
                i = color2;
                u85 u85Var2 = G;
                if (z2) {
                    ninePatchDrawable = u85Var2.f;
                    if (ninePatchDrawable == null || (u85Var2.j != u03 && u85Var2.k != u02)) {
                        u85Var2.j = u03;
                        u85Var2.k = u02;
                        ninePatchDrawable = b1h.b(u85Var2.e, u03, u85Var2.g, an.M(1.66f), u02, an.M(0.33f), u03);
                        u85Var2.f = ninePatchDrawable;
                    }
                } else {
                    NinePatchDrawable ninePatchDrawable3 = u85Var2.d;
                    if (ninePatchDrawable3 == null || u85Var2.i != u03) {
                        u85Var2.i = u03;
                        ninePatchDrawable3 = b1h.b(u85Var2.c, u03, u85Var2.g, 0.0f, 0, 0.0f, u03);
                        u85Var2.d = ninePatchDrawable3;
                    }
                    ninePatchDrawable = ninePatchDrawable3;
                }
                rx3.h(ninePatchDrawable, rect);
                ninePatchDrawable.draw(canvas2);
            }
        } else {
            f3 = 0.0f;
            c = 0;
            i = color2;
            float f8 = this.t;
            canvas2.drawRoundRect(rectF, f8, f8, paint);
        }
        paint.setColor(i);
        int[] iArr = this.m;
        m85 m85Var = this.l;
        char c3 = (iArr == null && (this.h == null || m85Var.d())) ? c : (char) 1;
        if (c3 != 0) {
            canvas2.save();
            this.f.rewind();
            Path path = this.f;
            float f9 = this.t;
            path.addRoundRect(rectF, f9, f9, Path.Direction.CW);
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
            paint2.setStrokeWidth(an.M(4.66f));
            float f10 = this.t;
            canvas2.drawRoundRect(rectF, f10, f10, paint2);
        }
        if (this.h != null && !m85Var.d()) {
            int i6 = this.h.pattern_color | (-16777216);
            canvas2.save();
            canvas2.translate(bounds.centerX(), bounds.centerY());
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 29) {
                Drawable drawable = m85Var.f[c];
                if (drawable != null && m85Var.d.c == f2 && (drawable instanceof pn)) {
                    pn pnVar = (pn) drawable;
                    gn gnVar = pnVar.k;
                    long h = pnVar.h();
                    if (gnVar != null) {
                        f4 = -31.0f;
                        if (h == this.C) {
                            bitmap = gnVar.m();
                        }
                        bitmap = null;
                        if (bitmap != null) {
                            if (this.D != bitmap || (a = this.E) == null) {
                                this.D = bitmap;
                                a = t4.a(bitmap);
                                this.E = a;
                                c2 = 1;
                            } else {
                                c2 = c;
                            }
                            if (this.F != i6 || c2 != 0) {
                                this.F = i6;
                                if (i7 >= 29) {
                                    sx1.j();
                                    blendMode = BlendMode.SRC_IN;
                                    a.setColorFilter(new BlendModeColorFilter(i6, blendMode));
                                } else {
                                    a.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
                                }
                            }
                            if (f < f2) {
                                bitmap2 = bitmap;
                                a9b.b(canvas2, 2, this.E, bitmap2, bounds.width(), bounds.height(), f2 - f);
                            } else {
                                bitmap2 = bitmap;
                            }
                            if (f > f3) {
                                canvas2.translate(f3, an.M(f4));
                                a9b.b(canvas2, 0, this.E, bitmap2, bounds.width(), bounds.height(), f);
                            }
                            canvas2 = canvas;
                            canvas2.restore();
                        }
                    }
                }
                f4 = -31.0f;
                bitmap = null;
                if (bitmap != null) {
                }
            } else {
                f4 = -31.0f;
            }
            m85Var.k(Integer.valueOf(i6));
            if (f < f2) {
                canvas2 = canvas;
                a9b.a(canvas2, 2, m85Var, bounds.width(), bounds.height(), f2 - f, 1.0f);
            } else {
                canvas2 = canvas;
            }
            if (f > 0.0f) {
                canvas2.translate(0.0f, an.M(f4));
                a9b.a(canvas2, 0, m85Var, bounds.width(), bounds.height(), f, 1.0f);
            }
            canvas2.restore();
        }
        if (c3 != 0) {
            canvas2.restore();
        }
        if (e > 0.0f) {
            boolean z3 = this.x;
            Paint paint3 = this.r;
            if (!z3) {
                Integer num = this.B;
                paint3.setColor(num != null ? num.intValue() : fqd.u0(this.A, bqdVar));
                paint3.setStrokeWidth(an.V1(0.0f, an.O(1.667f), e));
                RectF rectF2 = an.P;
                rectF2.set(rectF);
                float V1 = an.V1(-an.O(2.33f), an.O(3.33f), e);
                rectF2.inset(V1, V1);
                float V12 = an.V1(this.t, an.O(7.33f), e);
                canvas2.drawRoundRect(rectF2, V12, V12, paint3);
                return;
            }
            if (z3) {
                Integer num2 = this.B;
                paint3.setColor(num2 != null ? num2.intValue() : fqd.u0(this.A, bqdVar));
                paint3.setStrokeWidth(an.V1(0.0f, an.O(3.0f), e));
                RectF rectF3 = an.P;
                rectF3.set(rectF);
                float V13 = an.V1(0.0f, an.O(3.0f) / 2.0f, e);
                rectF3.inset(V13, V13);
                float V14 = an.V1(this.t, an.O(10.0f), e);
                canvas2.drawRoundRect(rectF3, V14, V14, paint3);
            }
        }
    }

    public final void c() {
        this.a.invalidate();
        if (getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    public final void d(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop) {
        if (this.h != stargiftattributebackdrop) {
            this.j = null;
        }
        this.h = stargiftattributebackdrop;
        c();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        b(canvas, 0.0f);
    }

    public final void e(TL_stars.starGiftAttributePattern stargiftattributepattern) {
        this.C = 0L;
        m85 m85Var = this.l;
        if (stargiftattributepattern == null) {
            m85Var.g(null, false);
            return;
        }
        m85Var.i(stargiftattributepattern.document, false);
        TLRPC.Document document = stargiftattributepattern.document;
        if (document != null) {
            this.C = document.id;
        }
    }

    public final void f(boolean z, boolean z2) {
        if (this.q == z) {
            return;
        }
        this.q = z;
        if (!z2) {
            this.s.a(z);
        }
        c();
    }

    public final void g(int[] iArr) {
        if (this.m == iArr) {
            return;
        }
        this.m = iArr;
        this.n = null;
        c();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        rect.set(an.M(3.33f), an.M(4.0f), an.M(3.33f), an.M(4.0f));
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
