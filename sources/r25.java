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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class r25 extends Drawable {
    public static y25 H = new y25();
    public float A;
    public int B;
    public Integer C;
    public long D;
    public Bitmap E;
    public Paint F;
    public int G;
    public final ViewGroup a;
    public final iwb b;
    public final Paint c;
    public final Paint d;
    public final RectF e;
    private final Path f;
    public final boolean g;
    public TL_stars.starGiftAttributeBackdrop h;
    public int i;
    public RadialGradient j;
    public final Matrix k;
    public final q25 l;
    public int[] m;
    public LinearGradient n;
    private final Path o;
    public final Matrix p;
    public boolean q;
    public final Paint r;
    public final gn s;
    public float t;
    public boolean u;
    public int v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    public r25(ViewGroup viewGroup, iwb iwbVar, boolean z) {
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
        this.s = new gn(new ok4(this, (byte) 24), 320L, t63.h);
        this.t = bm.M(11.0f);
        this.w = true;
        this.x = false;
        this.B = nwb.d6;
        this.a = viewGroup;
        this.b = iwbVar;
        q25 q25Var = new q25(this, viewGroup, bm.M(28.0f));
        this.l = q25Var;
        viewGroup.addOnAttachStateChangeListener(new id(this, (byte) 10));
        if (viewGroup.isAttachedToWindow()) {
            q25Var.a();
        }
        this.g = z;
        int t0 = nwb.t0(iwbVar);
        this.y = t0;
        paint.setColor(t0);
        a(z);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint2.setStyle(style);
    }

    public final void a(boolean z) {
        int w0 = z ? nwb.w0(nwb.a6, this.b) : 0;
        if (this.u != z || (z && this.v != w0)) {
            this.u = z;
            Paint paint = this.c;
            if (!z) {
                paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                return;
            }
            float M = bm.M(1.66f);
            float M2 = bm.M(0.33f);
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
            rectF.inset(bm.M(3.33f), bm.M(4.0f));
        }
        if (this.h != null) {
            int X1 = bm.X1(0.35f, Math.min(bounds.width(), bounds.height()), Math.max(bounds.width(), bounds.height())) / 2;
            if (this.j == null || this.i != X1) {
                this.i = X1;
                float f4 = X1;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.h;
                int i = stargiftattributebackdrop.center_color | (-16777216);
                this.j = new RadialGradient(0.0f, 0.0f, f4, new int[]{i, i, stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 0.0f, 1.0f}, Shader.TileMode.CLAMP);
            }
            Matrix matrix = this.k;
            matrix.reset();
            matrix.postTranslate(bounds.centerX(), Math.min(bm.M(50.0f), bounds.centerY()));
            this.j.setLocalMatrix(matrix);
            paint.setShader(this.j);
        } else {
            paint.setShader(null);
        }
        int i2 = nwb.a6;
        iwb iwbVar = this.b;
        int w0 = nwb.w0(i2, iwbVar);
        int c2 = c();
        boolean z = this.t == ((float) bm.M(11.0f)) && w0 == nwb.x0(null, i2, false) && c2 == nwb.x0(null, nwb.d6, false);
        boolean z2 = this.g;
        a(z2 && !z);
        int color = paint.getColor();
        boolean z3 = false;
        if (this.h != null) {
            paint.setAlpha(dv7.d4);
        }
        if (z) {
            if (H == null) {
                H = new y25();
            }
            Rect rect = bm.Q;
            rectF.round(rect);
            if (this.h != null) {
                if (z2) {
                    y25 y25Var = H;
                    NinePatchDrawable ninePatchDrawable2 = y25Var.b;
                    if (ninePatchDrawable2 == null || y25Var.h != w0) {
                        y25Var.h = w0;
                        f2 = 3.33f;
                        ninePatchDrawable2 = a4f.b(y25Var.a, 0, y25Var.g, bm.M(1.66f), w0, 0.0f, bm.M(0.33f), 0);
                        y25Var.b = ninePatchDrawable2;
                    } else {
                        f2 = 3.33f;
                    }
                    mt3.h(ninePatchDrawable2, rect);
                    ninePatchDrawable2.draw(canvas2);
                } else {
                    f2 = 3.33f;
                }
                float f5 = this.t;
                canvas2.drawRoundRect(rectF, f5, f5, paint);
            } else {
                f2 = 3.33f;
                y25 y25Var2 = H;
                if (z2) {
                    ninePatchDrawable = y25Var2.f;
                    if (ninePatchDrawable == null || (y25Var2.j != c2 && y25Var2.k != w0)) {
                        y25Var2.j = c2;
                        y25Var2.k = w0;
                        ninePatchDrawable = a4f.b(y25Var2.e, c2, y25Var2.g, bm.M(1.66f), w0, 0.0f, bm.M(0.33f), c2);
                        y25Var2.f = ninePatchDrawable;
                    }
                } else {
                    NinePatchDrawable ninePatchDrawable3 = y25Var2.d;
                    if (ninePatchDrawable3 == null || y25Var2.i != c2) {
                        y25Var2.i = c2;
                        ninePatchDrawable3 = a4f.b(y25Var2.c, c2, y25Var2.g, 0.0f, 0, 0.0f, 0.0f, c2);
                        y25Var2.d = ninePatchDrawable3;
                    }
                    ninePatchDrawable = ninePatchDrawable3;
                }
                mt3.h(ninePatchDrawable, rect);
                ninePatchDrawable.draw(canvas2);
            }
        } else {
            f2 = 3.33f;
            float f6 = this.t;
            canvas2.drawRoundRect(rectF, f6, f6, paint);
        }
        paint.setColor(color);
        int[] iArr = this.m;
        q25 q25Var = this.l;
        boolean z4 = (iArr == null && (this.h == null || q25Var.d())) ? false : true;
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
            paint2.setStrokeWidth(bm.M(4.66f));
            float f8 = this.t;
            canvas2.drawRoundRect(rectF, f8, f8, paint2);
        }
        if (this.h != null && !q25Var.d()) {
            int i3 = this.h.pattern_color | (-16777216);
            canvas2.save();
            canvas2.translate(bounds.centerX(), bounds.centerY());
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 29) {
                Drawable drawable = q25Var.f[0];
                if (drawable != null && q25Var.d.c == 1.0f && (drawable instanceof qm)) {
                    qm qmVar = (qm) drawable;
                    hm hmVar = qmVar.k;
                    long h = qmVar.h();
                    if (hmVar != null) {
                        f3 = 1.0f;
                        if (h == this.D) {
                            bitmap = hmVar.n();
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
                                    hm1.l();
                                    blendMode = BlendMode.SRC_IN;
                                    a.setColorFilter(new BlendModeColorFilter(i3, blendMode));
                                } else {
                                    a.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
                                }
                            }
                            if (f < f3) {
                                bitmap2 = bitmap;
                                hza.b(canvas2, 2, this.F, bitmap2, bounds.width(), bounds.height(), f3 - f);
                            } else {
                                bitmap2 = bitmap;
                            }
                            if (f > 0.0f) {
                                canvas2.translate(0.0f, bm.M(-31.0f));
                                hza.b(canvas2, 0, this.F, bitmap2, bounds.width(), bounds.height(), f);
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
            q25Var.k(Integer.valueOf(i3));
            if (f < f3) {
                canvas2 = canvas;
                hza.a(canvas2, 2, q25Var, bounds.width(), bounds.height(), f3 - f, 1.0f);
            } else {
                canvas2 = canvas;
            }
            if (f > 0.0f) {
                canvas2.translate(0.0f, bm.M(-31.0f));
                hza.a(canvas2, 0, q25Var, bounds.width(), bounds.height(), f, 1.0f);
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
                paint3.setColor(num != null ? num.intValue() : nwb.w0(this.B, iwbVar));
                paint3.setStrokeWidth(bm.U1(0.0f, bm.O(1.667f), d));
                RectF rectF2 = bm.P;
                rectF2.set(rectF);
                float U1 = bm.U1(-bm.O(2.33f), bm.O(f2), d);
                rectF2.inset(U1, U1);
                float U12 = bm.U1(this.t, bm.O(7.33f), d);
                canvas2.drawRoundRect(rectF2, U12, U12, paint3);
                return;
            }
            if (z5) {
                Integer num2 = this.C;
                paint3.setColor(num2 != null ? num2.intValue() : nwb.w0(this.B, iwbVar));
                paint3.setStrokeWidth(bm.U1(0.0f, bm.O(3.0f), d));
                RectF rectF3 = bm.P;
                rectF3.set(rectF);
                float U13 = bm.U1(0.0f, bm.O(3.0f) / 2.0f, d);
                rectF3.inset(U13, U13);
                float U14 = bm.U1(this.t, bm.O(10.0f), d);
                canvas2.drawRoundRect(rectF3, U14, U14, paint3);
            }
        }
    }

    public final int c() {
        int t0 = nwb.t0(this.b);
        float f = this.A;
        if (f > 0.0f) {
            if (this.z == 0) {
                return nwb.r1(1.0f - f, t0);
            }
            if (Color.alpha(t0) != 255) {
                return vo2.f(this.A, t0, this.z);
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
        q25 q25Var = this.l;
        if (stargiftattributepattern == null) {
            q25Var.g(null, false);
            return;
        }
        q25Var.i(stargiftattributepattern.document, false);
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
        rect.set(bm.M(3.33f), bm.M(4.0f), bm.M(3.33f), bm.M(4.0f));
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
