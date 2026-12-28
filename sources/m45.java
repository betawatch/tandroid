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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class m45 extends Drawable {
    public static u45 G = new u45();
    public int A;
    public Integer B;
    public long C;
    public Bitmap D;
    public Paint E;
    public int F;
    public final View a;
    public final wie b;
    public final Paint c;
    public final Paint d;
    public final RectF e;
    private final Path f;
    public final boolean g;
    public rpc h;
    public int i;
    public RadialGradient j;
    public final Matrix k;
    public final l45 l;
    public int[] m;
    public LinearGradient n;
    private final Path o;
    public final Matrix p;
    public boolean q;
    public final Paint r;
    public final sn s;
    public float t;
    public boolean u;
    public int v;
    public boolean w;
    public boolean x;
    public int y;
    public float z;

    public m45(wie wieVar, View view, boolean z) {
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
        this.s = new sn(new zk4(this, (byte) 29), 320L, h63.h);
        this.t = nm.M(11.0f);
        this.w = true;
        this.x = false;
        int i = aje.X5;
        this.A = i;
        this.a = view;
        this.b = wieVar;
        l45 l45Var = new l45(this, view, nm.M(28.0f));
        this.l = l45Var;
        view.addOnAttachStateChangeListener(new ge(this, (byte) 10));
        if (view.isAttachedToWindow()) {
            l45Var.a();
        }
        this.g = z;
        int u0 = aje.u0(i, wieVar);
        this.y = u0;
        paint.setColor(u0);
        a(z);
        Paint.Style style = Paint.Style.STROKE;
        paint3.setStyle(style);
        paint2.setStyle(style);
    }

    public final void a(boolean z) {
        int u0 = z ? aje.u0(aje.U5, this.b) : 0;
        if (this.u != z || (z && this.v != u0)) {
            this.u = z;
            Paint paint = this.c;
            if (!z) {
                paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                return;
            }
            float M = nm.M(1.66f);
            float M2 = nm.M(0.33f);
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
        Paint b;
        char c2;
        BlendMode blendMode;
        Bitmap bitmap2;
        NinePatchDrawable ninePatchDrawable;
        Canvas canvas2 = canvas;
        Paint paint = this.c;
        int color = paint.getColor();
        int i2 = this.y;
        wie wieVar = this.b;
        if (color == i2) {
            int u0 = aje.u0(aje.X5, wieVar);
            float f5 = this.z;
            if (f5 > 0.0f) {
                u0 = aje.q1(1.0f - f5, u0);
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
            rectF.inset(nm.M(3.33f), nm.M(4.0f));
        }
        if (this.h != null) {
            int Y1 = nm.Y1(0.35f, Math.min(bounds.width(), bounds.height()), Math.max(bounds.width(), bounds.height())) / 2;
            if (this.j == null || this.i != Y1) {
                this.i = Y1;
                rpc rpcVar = this.h;
                f2 = 1.0f;
                int i3 = rpcVar.center_color | (-16777216);
                this.j = new RadialGradient(0.0f, 0.0f, Y1, new int[]{i3, i3, rpcVar.edge_color | (-16777216)}, new float[]{0.0f, 0.0f, 1.0f}, Shader.TileMode.CLAMP);
            } else {
                f2 = 1.0f;
            }
            Matrix matrix = this.k;
            matrix.reset();
            matrix.postTranslate(bounds.centerX(), Math.min(nm.M(50.0f), bounds.centerY()));
            this.j.setLocalMatrix(matrix);
            paint.setShader(this.j);
        } else {
            f2 = 1.0f;
            paint.setShader(null);
        }
        int i4 = aje.U5;
        int u02 = aje.u0(i4, wieVar);
        int i5 = aje.X5;
        int u03 = aje.u0(i5, wieVar);
        float f6 = this.z;
        if (f6 > 0.0f) {
            u03 = aje.q1(f2 - f6, u03);
        }
        boolean z = this.t == ((float) nm.M(11.0f)) && u02 == aje.v0(null, i4, false) && u03 == aje.v0(null, i5, false);
        boolean z2 = this.g;
        a(z2 && !z);
        int color2 = paint.getColor();
        if (this.h != null) {
            paint.setAlpha(yv7.d4);
        }
        if (z) {
            if (G == null) {
                G = new u45();
            }
            Rect rect = nm.Q;
            rectF.round(rect);
            if (this.h != null) {
                if (z2) {
                    u45 u45Var = G;
                    NinePatchDrawable ninePatchDrawable2 = u45Var.b;
                    if (ninePatchDrawable2 == null || u45Var.h != u02) {
                        u45Var.h = u02;
                        c = 0;
                        f3 = 0.0f;
                        i = color2;
                        ninePatchDrawable2 = hth.b(u45Var.a, 0, u45Var.g, nm.M(1.66f), u02, nm.M(0.33f), 0);
                        u45Var.b = ninePatchDrawable2;
                    } else {
                        f3 = 0.0f;
                        c = 0;
                        i = color2;
                    }
                    ru3.h(ninePatchDrawable2, rect);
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
                u45 u45Var2 = G;
                if (z2) {
                    ninePatchDrawable = u45Var2.f;
                    if (ninePatchDrawable == null || (u45Var2.j != u03 && u45Var2.k != u02)) {
                        u45Var2.j = u03;
                        u45Var2.k = u02;
                        ninePatchDrawable = hth.b(u45Var2.e, u03, u45Var2.g, nm.M(1.66f), u02, nm.M(0.33f), u03);
                        u45Var2.f = ninePatchDrawable;
                    }
                } else {
                    NinePatchDrawable ninePatchDrawable3 = u45Var2.d;
                    if (ninePatchDrawable3 == null || u45Var2.i != u03) {
                        u45Var2.i = u03;
                        ninePatchDrawable3 = hth.b(u45Var2.c, u03, u45Var2.g, 0.0f, 0, 0.0f, u03);
                        u45Var2.d = ninePatchDrawable3;
                    }
                    ninePatchDrawable = ninePatchDrawable3;
                }
                ru3.h(ninePatchDrawable, rect);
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
        l45 l45Var = this.l;
        char c3 = (iArr == null && (this.h == null || l45Var.d())) ? c : (char) 1;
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
            paint2.setStrokeWidth(nm.M(4.66f));
            float f10 = this.t;
            canvas2.drawRoundRect(rectF, f10, f10, paint2);
        }
        if (this.h != null && !l45Var.d()) {
            int i6 = this.h.pattern_color | (-16777216);
            canvas2.save();
            canvas2.translate(bounds.centerX(), bounds.centerY());
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 29) {
                Drawable drawable = l45Var.f[c];
                if (drawable != null && l45Var.d.c == f2 && (drawable instanceof cn)) {
                    cn cnVar = (cn) drawable;
                    tm tmVar = cnVar.k;
                    long h = cnVar.h();
                    if (tmVar != null) {
                        f4 = -31.0f;
                        if (h == this.C) {
                            bitmap = tmVar.m();
                        }
                        bitmap = null;
                        if (bitmap != null) {
                            if (this.D != bitmap || (b = this.E) == null) {
                                this.D = bitmap;
                                b = t4.b(bitmap);
                                this.E = b;
                                c2 = 1;
                            } else {
                                c2 = c;
                            }
                            if (this.F != i6 || c2 != 0) {
                                this.F = i6;
                                if (i7 >= 29) {
                                    aw1.j();
                                    blendMode = BlendMode.SRC_IN;
                                    b.setColorFilter(new BlendModeColorFilter(i6, blendMode));
                                } else {
                                    b.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
                                }
                            }
                            if (f < f2) {
                                bitmap2 = bitmap;
                                xya.b(canvas2, 2, this.E, bitmap2, bounds.width(), bounds.height(), f2 - f);
                            } else {
                                bitmap2 = bitmap;
                            }
                            if (f > f3) {
                                canvas2.translate(f3, nm.M(f4));
                                xya.b(canvas2, 0, this.E, bitmap2, bounds.width(), bounds.height(), f);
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
            l45Var.k(Integer.valueOf(i6));
            if (f < f2) {
                canvas2 = canvas;
                xya.a(canvas2, 2, l45Var, bounds.width(), bounds.height(), f2 - f, 1.0f);
            } else {
                canvas2 = canvas;
            }
            if (f > 0.0f) {
                canvas2.translate(0.0f, nm.M(f4));
                xya.a(canvas2, 0, l45Var, bounds.width(), bounds.height(), f, 1.0f);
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
                paint3.setColor(num != null ? num.intValue() : aje.u0(this.A, wieVar));
                paint3.setStrokeWidth(nm.V1(0.0f, nm.O(1.667f), e));
                RectF rectF2 = nm.P;
                rectF2.set(rectF);
                float V1 = nm.V1(-nm.O(2.33f), nm.O(3.33f), e);
                rectF2.inset(V1, V1);
                float V12 = nm.V1(this.t, nm.O(7.33f), e);
                canvas2.drawRoundRect(rectF2, V12, V12, paint3);
                return;
            }
            if (z3) {
                Integer num2 = this.B;
                paint3.setColor(num2 != null ? num2.intValue() : aje.u0(this.A, wieVar));
                paint3.setStrokeWidth(nm.V1(0.0f, nm.O(3.0f), e));
                RectF rectF3 = nm.P;
                rectF3.set(rectF);
                float V13 = nm.V1(0.0f, nm.O(3.0f) / 2.0f, e);
                rectF3.inset(V13, V13);
                float V14 = nm.V1(this.t, nm.O(10.0f), e);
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

    public final void d(rpc rpcVar) {
        if (this.h != rpcVar) {
            this.j = null;
        }
        this.h = rpcVar;
        c();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        b(canvas, 0.0f);
    }

    public final void e(xpc xpcVar) {
        this.C = 0L;
        l45 l45Var = this.l;
        if (xpcVar == null) {
            l45Var.g(null, false);
            return;
        }
        l45Var.i(xpcVar.document, false);
        TLRPC.Document document = xpcVar.document;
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
        rect.set(nm.M(3.33f), nm.M(4.0f), nm.M(3.33f), nm.M(4.0f));
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
