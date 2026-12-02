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
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class d05 extends Drawable {
    public static k05 F = new k05();
    public Integer A;
    public long B;
    public Bitmap C;
    public Paint D;
    public int E;
    public final ViewGroup a;
    public final atb b;
    public final Paint c;
    public final Paint d;
    public final RectF e;
    private final Path f;
    public final boolean g;
    public TL_stars.starGiftAttributeBackdrop h;
    public int i;
    public RadialGradient j;
    public final Matrix k;
    public final c05 l;
    public int[] m;
    public LinearGradient n;
    private final Path o;
    public final Matrix p;
    public boolean q;
    public final Paint r;
    public final lm s;
    public float t;
    public boolean u;
    public int v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    public d05(ViewGroup viewGroup, atb atbVar, boolean z) {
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
        this.s = new lm(new lj4(this, (byte) 20), 320L, q53.h);
        this.t = gl.M(11.0f);
        this.w = true;
        this.x = false;
        int i = etb.d6;
        this.z = i;
        this.a = viewGroup;
        this.b = atbVar;
        c05 c05Var = new c05(this, viewGroup, gl.M(28.0f));
        this.l = c05Var;
        viewGroup.addOnAttachStateChangeListener(new wc(this, (byte) 10));
        if (viewGroup.isAttachedToWindow()) {
            c05Var.a();
        }
        this.g = z;
        int v0 = etb.v0(i, atbVar);
        this.y = v0;
        paint.setColor(v0);
        a(z);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint2.setStyle(style);
    }

    public final void a(boolean z) {
        int v0 = z ? etb.v0(etb.a6, this.b) : 0;
        if (this.u != z || (z && this.v != v0)) {
            this.u = z;
            Paint paint = this.c;
            if (!z) {
                paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                return;
            }
            float M = gl.M(1.66f);
            float M2 = gl.M(0.33f);
            this.v = v0;
            paint.setShadowLayer(M, 0.0f, M2, v0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x02d4, code lost:
    
        if (r6 != null) goto L103;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02de  */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, float f) {
        ?? r23;
        boolean z;
        boolean z2;
        float f2;
        float f3;
        Bitmap bitmap;
        Paint a;
        boolean z3;
        BlendMode blendMode;
        Bitmap bitmap2;
        NinePatchDrawable ninePatchDrawable;
        boolean z4;
        boolean z5;
        int v0;
        Canvas canvas2 = canvas;
        Paint paint = this.c;
        int color = paint.getColor();
        int i = this.y;
        atb atbVar = this.b;
        if (color == i && (v0 = etb.v0(etb.d6, atbVar)) != this.y) {
            this.y = v0;
            paint.setColor(v0);
        }
        Rect bounds = getBounds();
        float d = this.s.d(this.q);
        RectF rectF = this.e;
        rectF.set(bounds);
        if (this.w) {
            rectF.inset(gl.M(3.33f), gl.M(4.0f));
        }
        if (this.h != null) {
            int V1 = gl.V1(0.35f, Math.min(bounds.width(), bounds.height()), Math.max(bounds.width(), bounds.height())) / 2;
            if (this.j == null || this.i != V1) {
                this.i = V1;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.h;
                int i2 = stargiftattributebackdrop.center_color | (-16777216);
                this.j = new RadialGradient(0.0f, 0.0f, V1, new int[]{i2, i2, stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 0.0f, 1.0f}, Shader.TileMode.CLAMP);
            }
            Matrix matrix = this.k;
            matrix.reset();
            matrix.postTranslate(bounds.centerX(), Math.min(gl.M(50.0f), bounds.centerY()));
            this.j.setLocalMatrix(matrix);
            paint.setShader(this.j);
        } else {
            paint.setShader(null);
        }
        int i3 = etb.a6;
        int v02 = etb.v0(i3, atbVar);
        int i4 = etb.d6;
        int v03 = etb.v0(i4, atbVar);
        boolean z6 = this.t == ((float) gl.M(11.0f)) && v02 == etb.w0(null, i3, false) && v03 == etb.w0(null, i4, false);
        boolean z7 = this.g;
        a(z7 && !z6);
        if (z6) {
            if (F == null) {
                F = new k05();
            }
            Rect rect = gl.Q;
            rectF.round(rect);
            if (this.h != null) {
                if (z7) {
                    k05 k05Var = F;
                    NinePatchDrawable ninePatchDrawable2 = k05Var.b;
                    if (ninePatchDrawable2 == null || k05Var.h != v02) {
                        k05Var.h = v02;
                        z5 = false;
                        z = true;
                        ninePatchDrawable2 = k0f.b(k05Var.a, 0, k05Var.g, gl.M(1.66f), v02, gl.M(0.33f), 0);
                        k05Var.b = ninePatchDrawable2;
                    } else {
                        z5 = false;
                        z = true;
                    }
                    is3.h(ninePatchDrawable2, rect);
                    ninePatchDrawable2.draw(canvas2);
                    z4 = z5;
                } else {
                    z4 = false;
                    z = true;
                }
                float f4 = this.t;
                canvas2.drawRoundRect(rectF, f4, f4, paint);
                r23 = z4;
            } else {
                r23 = 0;
                z = true;
                k05 k05Var2 = F;
                if (z7) {
                    ninePatchDrawable = k05Var2.f;
                    if (ninePatchDrawable == null || (k05Var2.j != v03 && k05Var2.k != v02)) {
                        k05Var2.j = v03;
                        k05Var2.k = v02;
                        ninePatchDrawable = k0f.b(k05Var2.e, v03, k05Var2.g, gl.M(1.66f), v02, gl.M(0.33f), v03);
                        k05Var2.f = ninePatchDrawable;
                    }
                } else {
                    NinePatchDrawable ninePatchDrawable3 = k05Var2.d;
                    if (ninePatchDrawable3 == null || k05Var2.i != v03) {
                        k05Var2.i = v03;
                        ninePatchDrawable3 = k0f.b(k05Var2.c, v03, k05Var2.g, 0.0f, 0, 0.0f, v03);
                        k05Var2.d = ninePatchDrawable3;
                    }
                    ninePatchDrawable = ninePatchDrawable3;
                }
                is3.h(ninePatchDrawable, rect);
                ninePatchDrawable.draw(canvas2);
            }
        } else {
            r23 = 0;
            z = true;
            float f5 = this.t;
            canvas2.drawRoundRect(rectF, f5, f5, paint);
        }
        int[] iArr = this.m;
        c05 c05Var = this.l;
        boolean z8 = (iArr == null && (this.h == null || c05Var.d())) ? r23 : z;
        if (z8) {
            canvas2.save();
            this.f.rewind();
            Path path = this.f;
            float f6 = this.t;
            path.addRoundRect(rectF, f6, f6, Path.Direction.CW);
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
            paint2.setStrokeWidth(gl.M(4.66f));
            float f7 = this.t;
            canvas2.drawRoundRect(rectF, f7, f7, paint2);
        }
        if (this.h == null || c05Var.d()) {
            z2 = z8;
        } else {
            int i5 = this.h.pattern_color | (-16777216);
            canvas2.save();
            canvas2.translate(bounds.centerX(), bounds.centerY());
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 29) {
                Drawable drawable = c05Var.f[r23];
                f2 = 1.0f;
                if (drawable != null && c05Var.d.c == 1.0f && (drawable instanceof vl)) {
                    vl vlVar = (vl) drawable;
                    ml mlVar = vlVar.k;
                    long h = vlVar.h();
                    if (mlVar != null) {
                        z2 = z8;
                        f3 = -31.0f;
                        if (h == this.B) {
                            bitmap = mlVar.n();
                        }
                        bitmap = null;
                        if (bitmap != null) {
                            if (this.C != bitmap || (a = this.D) == null) {
                                this.C = bitmap;
                                a = t4.a(bitmap);
                                this.D = a;
                                z3 = z;
                            } else {
                                z3 = r23;
                            }
                            if (this.E != i5 || z3) {
                                this.E = i5;
                                if (i6 >= 29) {
                                    jl1.l();
                                    blendMode = BlendMode.SRC_IN;
                                    a.setColorFilter(new BlendModeColorFilter(i5, blendMode));
                                } else {
                                    a.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
                                }
                            }
                            if (f < 1.0f) {
                                bitmap2 = bitmap;
                                wva.b(canvas2, 2, this.D, bitmap2, bounds.width(), bounds.height(), 1.0f - f);
                            } else {
                                bitmap2 = bitmap;
                            }
                            if (f > 0.0f) {
                                canvas2.translate(0.0f, gl.M(f3));
                                wva.b(canvas2, 0, this.D, bitmap2, bounds.width(), bounds.height(), f);
                            }
                            canvas2 = canvas;
                            canvas2.restore();
                        }
                    }
                }
                z2 = z8;
                f3 = -31.0f;
                bitmap = null;
                if (bitmap != null) {
                }
            } else {
                z2 = z8;
                f2 = 1.0f;
                f3 = -31.0f;
            }
            c05Var.k(Integer.valueOf(i5));
            if (f < f2) {
                canvas2 = canvas;
                wva.a(canvas2, 2, c05Var, bounds.width(), bounds.height(), f2 - f, 1.0f);
            } else {
                canvas2 = canvas;
            }
            if (f > 0.0f) {
                canvas2.translate(0.0f, gl.M(f3));
                wva.a(canvas2, 0, c05Var, bounds.width(), bounds.height(), f, 1.0f);
            }
            canvas2.restore();
        }
        if (z2) {
            canvas2.restore();
        }
        if (d > 0.0f) {
            boolean z9 = this.x;
            Paint paint3 = this.r;
            if (!z9) {
                Integer num = this.A;
                paint3.setColor(num != null ? num.intValue() : etb.v0(this.z, atbVar));
                paint3.setStrokeWidth(gl.S1(0.0f, gl.O(1.667f), d));
                RectF rectF2 = gl.P;
                rectF2.set(rectF);
                float S1 = gl.S1(-gl.O(2.33f), gl.O(3.33f), d);
                rectF2.inset(S1, S1);
                float S12 = gl.S1(this.t, gl.O(7.33f), d);
                canvas2.drawRoundRect(rectF2, S12, S12, paint3);
                return;
            }
            if (z9 == z) {
                Integer num2 = this.A;
                paint3.setColor(num2 != null ? num2.intValue() : etb.v0(this.z, atbVar));
                paint3.setStrokeWidth(gl.S1(0.0f, gl.O(3.0f), d));
                RectF rectF3 = gl.P;
                rectF3.set(rectF);
                float S13 = gl.S1(0.0f, gl.O(3.0f) / 2.0f, d);
                rectF3.inset(S13, S13);
                float S14 = gl.S1(this.t, gl.O(10.0f), d);
                canvas2.drawRoundRect(rectF3, S14, S14, paint3);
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
        this.B = 0L;
        c05 c05Var = this.l;
        if (stargiftattributepattern == null) {
            c05Var.g(null, false);
            return;
        }
        c05Var.i(stargiftattributepattern.document, false);
        TLRPC.Document document = stargiftattributepattern.document;
        if (document != null) {
            this.B = document.id;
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
        rect.set(gl.M(3.33f), gl.M(4.0f), gl.M(3.33f), gl.M(4.0f));
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
