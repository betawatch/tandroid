// default package

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class s69 extends Drawable implements Animator.AnimatorListener {
    public static final RectF c0 = new RectF();
    public static final Rect d0 = new Rect();
    public static final int[] e0 = new int[2];
    public static final dn f0 = new dn("openFactor", (byte) 12);
    public static final dn g0 = new dn("openFactor", (byte) 13);
    public final md2 E;
    public final u87 F;
    public float G;
    public Bitmap J;
    public BitmapShader K;
    public Paint M;
    public yl0 Q;
    public boolean T;
    public boolean U;
    public int V;
    public int W;
    public b31 X;
    public float Y;
    public float Z;
    public final t69 a;
    public final s49 b;
    public final LinearGradient f;
    public final p69[] x;
    public final Drawable y;
    public final Paint c = new Paint(1);
    public final Matrix d = new Matrix();
    private final Path e = new Path();
    public final RectF h = new RectF();
    public final RectF n = new RectF();
    public final RectF r = new RectF();
    public final RectF s = new RectF();
    public final RectF w = new RectF();
    public float H = 0.0f;
    public float I = 0.0f;
    public final Matrix L = new Matrix();
    public boolean N = false;
    public boolean O = false;
    public boolean P = false;
    public boolean R = true;
    public int S = -1;
    public final ObjectAnimator a0 = ObjectAnimator.ofFloat(this, f0, 1.0f).setDuration(560L);
    public final ObjectAnimator b0 = ObjectAnimator.ofFloat(this, g0, 1.0f).setDuration(240L);

    public s69(t69 t69Var, md2 md2Var, ArrayList arrayList, s49 s49Var) {
        this.b = s49Var;
        this.a = t69Var;
        this.E = md2Var;
        this.F = md2Var.getMessageObject();
        this.x = new p69[Math.min(5, arrayList.size())];
        int i = 0;
        while (true) {
            p69[] p69VarArr = this.x;
            if (i >= p69VarArr.length) {
                this.c.setStyle(Paint.Style.FILL);
                Drawable mutate = t69Var.getContext().getDrawable(R.drawable.reactions_bubble_shadow).mutate();
                this.y = mutate;
                md2Var.setHideSideButtonByQuickShare(true);
                t69Var.performHapticFeedback(3, 1);
                int v0 = wtb.v0(wtb.G8, this.E.getResourcesProvider());
                mutate.setColorFilter(new PorterDuffColorFilter(wtb.w0(null, wtb.Ke, false), PorterDuff.Mode.MULTIPLY));
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(100.0f), new int[]{v0, 16777215 & v0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.f = linearGradient;
                this.c.setShader(linearGradient);
                ObjectAnimator objectAnimator = this.a0;
                LinearInterpolator linearInterpolator = r69.b;
                objectAnimator.setInterpolator(linearInterpolator);
                this.a0.addListener(this);
                this.b0.setInterpolator(linearInterpolator);
                this.b0.addListener(this);
                pl.l2(new lm7(this, (byte) 26), 15.0f);
                return;
            }
            p69VarArr[i] = new p69(this, ((Long) arrayList.get(i)).longValue());
            i++;
        }
    }

    public static float b(float f, float f2, float f3, float f4) {
        return (float) Math.toDegrees((float) Math.atan2(f4 - f2, f3 - f));
    }

    public static PointF g(float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        float f7 = f4 - f;
        float f8 = f5 - f2;
        float sqrt = (float) Math.sqrt(Math.pow(f8, 2.0d) + Math.pow(f7, 2.0d));
        if (sqrt > f3 + f6 || sqrt < Math.abs(f3 - f6)) {
            return null;
        }
        float f9 = ((sqrt * sqrt) + ((f3 * f3) - (f6 * f6))) / (2.0f * sqrt);
        float sqrt2 = (float) Math.sqrt(r8 - (f9 * f9));
        float A = en4.A(f9, f7, sqrt, f);
        float A2 = en4.A(f9, f8, sqrt, f2);
        float f10 = (f8 * sqrt2) / sqrt;
        float f11 = A + f10;
        float f12 = (sqrt2 * f7) / sqrt;
        float f13 = A2 - f12;
        float f14 = A - f10;
        float f15 = A2 + f12;
        return (f11 == f14 || f11 >= f14) ? f13 > f15 ? new PointF(f11, f13) : new PointF(f14, f15) : z ? new PointF(f11, f13) : new PointF(f14, f15);
    }

    public static float h(float f, float f2, float f3) {
        return en4.z(f2, f, f3, f);
    }

    public static q69 j(Interpolator interpolator, int i, int i2, int i3, boolean z) {
        float f = i3;
        return new q69(z, i / f, i2 / f, interpolator);
    }

    public static float k(float f) {
        return f <= 0.0f ? f + 180.0f : f - 180.0f;
    }

    public final void a(Path path, RectF rectF, float f, float f2, boolean z, boolean z2) {
        float f3 = f2 - f;
        if (z) {
            if (f3 > 0.0f) {
                f3 -= 360.0f;
            }
        } else if (f3 < 0.0f) {
            f3 += 360.0f;
        }
        if (Math.abs(f3) > 270.0f && z2) {
            this.R = false;
        }
        path.arcTo(rectF, f, f3);
    }

    public final void c() {
        float interpolation = 1.0f - r69.p.getInterpolation(this.H);
        float interpolation2 = (r69.h.getInterpolation(this.H) - r69.i.getInterpolation(this.H)) * pl.M(13.0f);
        RectF rectF = this.n;
        RectF rectF2 = this.h;
        rectF.set(rectF2);
        rectF.offset(0.0f, -interpolation2);
        float h = h(rectF.height(), (pl.M(2.0f) * interpolation) + pl.M(s3f.a), r69.l.getInterpolation(this.H)) / 2.0f;
        q69 q69Var = r69.m;
        float h2 = h(rectF.width(), (pl.M(10.0f) * interpolation) + i(), q69Var.getInterpolation(this.H));
        float f = h * 2.0f;
        float max = Math.max(h2, f);
        float interpolation3 = (q69Var.getInterpolation(this.H) * Math.min(pl.M(-12.0f) + this.G, (max - Math.max(rectF.width(), f)) / 2.0f)) + rectF2.centerX() + h;
        float interpolation4 = ((rectF2.bottom - h) - 1.0f) - (r69.n.getInterpolation(this.H) * ((pl.M(6.0f) * interpolation) + pl.M(38.0f)));
        RectF rectF3 = this.r;
        rectF3.left = interpolation3 - max;
        rectF3.top = interpolation4 - h;
        rectF3.right = interpolation3;
        rectF3.bottom = interpolation4 + h;
        if (!this.R || this.N) {
            return;
        }
        float h3 = h(pl.M(5.0f), pl.M(3.0f), r69.o.getInterpolation(this.H));
        float f2 = rectF3.bottom + h3;
        double width = (rectF.width() / 2.0f) + h3;
        double abs = Math.abs(f2 - rectF.centerY());
        float sqrt = (float) (width <= abs ? 0.0d : Math.sqrt((width * width) - (abs * abs)));
        float centerX = rectF.centerX() - sqrt;
        boolean z = centerX < (rectF3.height() / 2.0f) + rectF3.left;
        if (z) {
            PointF g = g(rectF.centerX(), rectF.centerY(), (rectF.height() / 2.0f) + h3, (rectF3.height() / 2.0f) + rectF3.left, rectF3.centerY(), (rectF3.height() / 2.0f) + h3, true);
            if (g != null) {
                centerX = g.x;
                f2 = g.y;
            } else {
                this.R = false;
            }
        }
        RectF rectF4 = this.s;
        rectF4.set(centerX - h3, f2 - h3, centerX + h3, f2 + h3);
        float f3 = rectF3.bottom + h3;
        float centerX2 = rectF.centerX() + sqrt;
        boolean z2 = centerX2 > rectF3.right - (rectF3.height() / 2.0f);
        if (z2) {
            PointF g2 = g(rectF.centerX(), rectF.centerY(), (rectF.height() / 2.0f) + h3, rectF3.right - (rectF3.height() / 2.0f), rectF3.centerY(), (rectF3.height() / 2.0f) + h3, false);
            if (g2 != null) {
                centerX2 = g2.x;
                f3 = g2.y;
            } else {
                this.R = false;
            }
        }
        RectF rectF5 = this.w;
        rectF5.set(centerX2 - h3, f3 - h3, centerX2 + h3, f3 + h3);
        float abs2 = Math.abs(rectF4.centerX() - rectF5.centerX());
        float abs3 = Math.abs(rectF4.centerY() - rectF5.centerY());
        if (Math.sqrt((abs3 * abs3) + (abs2 * abs2)) <= (rectF5.width() + rectF4.width()) / 2.0f && this.R) {
            this.R = false;
        }
        if (this.R) {
            Path path = this.e;
            path.reset();
            float b = b(rectF.centerX(), rectF.centerY(), rectF5.centerX(), rectF5.centerY());
            float b2 = b(rectF.centerX(), rectF.centerY(), rectF4.centerX(), rectF4.centerY());
            a(path, rectF, b, b2, false, false);
            float b3 = z ? b(rectF4.centerX(), rectF4.centerY(), (rectF3.height() / 2.0f) + rectF3.left, rectF3.centerY()) : -90.0f;
            float k = k(b2);
            float f4 = b3;
            a(path, rectF4, k, f4, true, true);
            if (!z) {
                path.lineTo((rectF3.height() / 2.0f) + rectF3.left, rectF3.bottom);
            }
            float f5 = rectF3.left;
            float f6 = rectF3.top;
            float height = rectF3.height() + f5;
            float f7 = rectF3.bottom;
            RectF rectF6 = c0;
            rectF6.set(f5, f6, height, f7);
            a(path, rectF6, k(f4), -90.0f, false, false);
            path.lineTo(rectF3.right - (rectF3.height() / 2.0f), rectF3.top);
            float b4 = z2 ? b(rectF5.centerX(), rectF5.centerY(), rectF3.right - (rectF3.height() / 2.0f), rectF3.centerY()) : -90.0f;
            rectF6.set(rectF3.right - rectF3.height(), rectF3.top, rectF3.right, rectF3.bottom);
            a(path, rectF6, -90.0f, k(b4), false, false);
            if (!z2) {
                path.lineTo(rectF5.centerX(), rectF3.bottom);
            }
            a(path, rectF5, b4, k(b), true, true);
            path.close();
        }
    }

    public final void d() {
        this.b0.start();
        this.P = true;
        if (this.N && !this.U) {
            yl0 yl0Var = new yl0(new i48((Object) this, (byte) 24));
            this.Q = yl0Var;
            RectF rectF = this.r;
            yl0Var.b((int) rectF.width(), (int) (rectF.height() + pl.M(30.0f)), 4.0f, pl.M(10.0f));
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        f(canvas, false, es7.d4);
    }

    public final void e() {
        this.E.setHideSideButtonByQuickShare(false);
        if (this.U) {
            return;
        }
        this.U = true;
        Bitmap bitmap = this.J;
        if (bitmap != null) {
            bitmap.recycle();
        }
        yl0 yl0Var = this.Q;
        if (yl0Var != null) {
            yl0Var.a();
        }
        for (p69 p69Var : this.x) {
            yl0 yl0Var2 = p69Var.f;
            if (yl0Var2 != null) {
                yl0Var2.a();
            }
            yl0 yl0Var3 = p69Var.e;
            if (yl0Var3 != null) {
                yl0Var3.a();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0439  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Canvas canvas, boolean z, int i) {
        float f;
        float f2;
        t69 t69Var;
        float f3;
        float f4;
        int i2;
        final p69 p69Var;
        float f5;
        int i3;
        RectF rectF;
        float f6;
        int i4;
        final byte b;
        yl0 yl0Var;
        s69 s69Var = this;
        boolean z2 = s69Var.T;
        t69 t69Var2 = s69Var.a;
        byte b2 = 0;
        md2 md2Var = s69Var.E;
        if (!z2) {
            int[] iArr = e0;
            md2Var.getLocationInWindow(iArr);
            int i5 = iArr[0];
            int i6 = iArr[1];
            t69Var2.getLocationInWindow(iArr);
            int i7 = iArr[0];
            int i8 = iArr[1];
            s69Var.V = i5 - i7;
            s69Var.W = i6 - i8;
            float M = pl.M(16.0f);
            float sideButtonStartX = md2Var.getSideButtonStartX() + s69Var.V + M;
            float sideButtonStartY = md2Var.getSideButtonStartY() + s69Var.W + M;
            float f7 = sideButtonStartX - M;
            float f8 = sideButtonStartY - M;
            float f9 = sideButtonStartX + M;
            float f10 = sideButtonStartY + M;
            RectF rectF2 = s69Var.h;
            rectF2.set(f7, f8, f9, f10);
            float M2 = pl.M(16.0f);
            if (rectF2.right + pl.M(48.0f) + M2 > t69Var2.getMeasuredWidth()) {
                s69Var.G = Math.max(0.0f, (t69Var2.getMeasuredWidth() - M2) - rectF2.right);
            } else if (((rectF2.right + pl.M(48.0f)) - s69Var.i()) - M2 < 0.0f) {
                s69Var.G = Math.max(0.0f, (M2 + s69Var.i()) - rectF2.right);
            } else {
                s69Var.G = pl.M(48.0f);
            }
            s69Var.a0.start();
            s69Var.T = true;
        }
        yl0 yl0Var2 = s69Var.Q;
        float f11 = 53.0f;
        p69[] p69VarArr = s69Var.x;
        int i9 = 2;
        RectF rectF3 = s69Var.r;
        if (yl0Var2 != null && !z) {
            yl0Var2.setBounds((int) rectF3.left, (int) (rectF3.top - pl.M(30.0f)), (int) rectF3.right, (int) rectF3.bottom);
            s69Var.Q.i = (int) ((1.0f - r69.c.getInterpolation(s69Var.I)) * 255.0f);
            s69Var.Q.draw(canvas);
            if (s69Var.S != -1) {
                float interpolation = 1.0f - r69.e.getInterpolation(s69Var.I);
                float interpolation2 = r69.d.getInterpolation(s69Var.I);
                float centerX = rectF3.centerX() + (pl.M(53.0f) * (s69Var.S - 2));
                float centerY = rectF3.centerY();
                float f12 = s69Var.Y;
                float f13 = s69Var.Z;
                float f14 = (centerX + f12) / 2.0f;
                b31 b31Var = s69Var.X;
                float min = (b31Var == null || !b31Var.top) ? Math.min(centerY, f13) - pl.M(15.0f) : Math.max(centerY, f13) + pl.M(15.0f);
                float h = h(centerX, f12, interpolation2);
                double d = centerX;
                double d2 = centerY;
                double d3 = f12;
                double d4 = f13;
                double d5 = f14;
                double d6 = d3 - d;
                double d7 = ((d3 * d) + ((d5 * d5) - (d3 * d5))) - (d5 * d);
                double d8 = d7 == 0.0d ? 0.0d : ((min - (((d4 - d2) * (d5 - d)) / d6)) - d2) / d7;
                double d9 = d * d;
                double d10 = d6 != 0.0d ? ((d4 - (((d3 * d3) - d9) * d8)) - d2) / d6 : 0.0d;
                double h2 = h(centerX, f12, interpolation2);
                float f15 = (float) ((d10 * h2) + (d8 * h2 * h2) + ((d2 - (d9 * d8)) - (d10 * d)));
                float h3 = h((pl.M(42.0f) / 2.0f) + pl.M(2.0f), pl.M(12.0f), interpolation2);
                final p69 p69Var2 = p69VarArr[s69Var.S];
                if (p69Var2.e == null) {
                    final byte b3 = 1;
                    yl0 yl0Var3 = new yl0(new xl0() { // from class: o69
                        @Override // xl0
                        public final void m(Canvas canvas2, int i10) {
                            switch (b3) {
                                case 0:
                                    p69 p69Var3 = p69Var2;
                                    p69Var3.getClass();
                                    canvas2.save();
                                    canvas2.translate(-p69Var3.i, -p69Var3.j);
                                    float f16 = p69Var3.i;
                                    float f17 = p69Var3.j;
                                    float f18 = i10 / 255.0f;
                                    RectF rectF4 = pl.P;
                                    float M3 = pl.M(21.0f) / 2.0f;
                                    rectF4.set(f16, f17, p69Var3.h.getWidth() + f16 + (pl.M(8.0f) << 1), pl.M(21.0f) + f17);
                                    md2 md2Var2 = p69Var3.b;
                                    boolean i22 = md2Var2.i2();
                                    Paint paint = p69Var3.g;
                                    if (paint != null) {
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (255.0f * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, paint);
                                        paint.setAlpha(alpha);
                                    } else {
                                        Point point = pl.q;
                                        md2Var2.z(0.0f, 0.0f, point.x, point.y);
                                        Paint c2 = md2Var2.c2("paintChatActionBackground");
                                        int alpha2 = c2.getAlpha();
                                        c2.setAlpha((int) ((i22 ? alpha2 : 229.5f) * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, c2);
                                        c2.setAlpha(alpha2);
                                    }
                                    if (i22 || paint != null) {
                                        int alpha3 = wtb.h2.getAlpha();
                                        wtb.h2.setAlpha((int) (alpha3 * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, wtb.h2);
                                        wtb.h2.setAlpha(alpha3);
                                    }
                                    canvas2.save();
                                    canvas2.translate(f16 + pl.M(8.0f), ((pl.M(21.0f) - p69Var3.h.getHeight()) / 2.0f) + f17);
                                    int alpha4 = p69Var3.h.getPaint().getAlpha();
                                    p69Var3.h.getPaint().setAlpha((int) (alpha4 * f18));
                                    p69Var3.h.draw(canvas2);
                                    p69Var3.h.getPaint().setAlpha(alpha4);
                                    canvas2.restore();
                                    canvas2.restore();
                                    break;
                                default:
                                    float M4 = pl.M(21.0f);
                                    p69Var2.a(M4, M4, M4, i10 / 255.0f, canvas2);
                                    break;
                            }
                        }
                    });
                    p69Var2.e = yl0Var3;
                    yl0Var3.b(pl.M(42.0f), pl.M(42.0f), 4.0f, pl.M(10.0f));
                }
                canvas.save();
                canvas.translate(h - h3, f15 - h3);
                canvas.scale(h3 / pl.M(21.0f), h3 / pl.M(21.0f));
                yl0 yl0Var4 = p69Var2.e;
                yl0Var4.i = (int) (interpolation * 255.0f);
                yl0Var4.draw(canvas);
                canvas.restore();
                return;
            }
            return;
        }
        float f16 = !z ? 1.0f - s69Var.I : i / 255.0f;
        float h4 = h(0.3f, 0.075f, r69.k.getInterpolation(s69Var.H));
        Matrix matrix = s69Var.d;
        matrix.reset();
        matrix.setScale(h4, h4);
        matrix.postTranslate(0.0f, rectF3.bottom);
        s69Var.f.setLocalMatrix(matrix);
        int interpolation3 = (int) (r69.j.getInterpolation(s69Var.H) * 255.0f * f16);
        Paint paint = s69Var.c;
        paint.setAlpha(interpolation3);
        RectF rectF4 = c0;
        rectF4.set(rectF3);
        float f17 = 8.0f;
        rectF4.inset(-pl.M(8.0f), -pl.M(8.0f));
        Rect rect = d0;
        rectF4.round(rect);
        Drawable drawable = s69Var.y;
        drawable.setAlpha((int) (f16 * 255.0f));
        drawable.setBounds(rect);
        drawable.draw(canvas);
        boolean z3 = s69Var.N;
        RectF rectF5 = s69Var.n;
        if (z3) {
            f = 16.0f;
        } else {
            f = 16.0f;
            float interpolation4 = (r69.f.getInterpolation(s69Var.H) - r69.g.getInterpolation(s69Var.H)) * (-40.0f);
            canvas.save();
            canvas.translate(rectF5.left, rectF5.top);
            canvas.rotate(interpolation4, pl.M(16.0f), pl.M(16.0f));
            canvas.translate(-md2Var.getSideButtonStartX(), -md2Var.getSideButtonStartY());
            md2Var.x1(canvas, true);
            canvas.restore();
        }
        if (!s69Var.R || s69Var.N) {
            float min2 = Math.min(rectF3.width(), rectF3.height()) / 2.0f;
            float min3 = Math.min(rectF5.width(), rectF5.height()) / 2.0f;
            canvas.drawRoundRect(rectF3, min2, min2, paint);
            if (!s69Var.N) {
                canvas.drawRoundRect(rectF5, min3, min3, paint);
            }
        } else {
            canvas.drawPath(s69Var.e, paint);
        }
        float interpolation5 = r69.t.getInterpolation(s69Var.H) * pl.M(2.0f);
        float interpolation6 = ((r69.q.getInterpolation(s69Var.H) * pl.M(44.0f)) / 2.0f) - interpolation5;
        float interpolation7 = ((r69.r.getInterpolation(s69Var.H) * pl.M(44.0f)) / 2.0f) - interpolation5;
        float interpolation8 = ((r69.s.getInterpolation(s69Var.H) * pl.M(44.0f)) / 2.0f) - interpolation5;
        int i10 = 0;
        while (i10 < i9) {
            int i11 = b2;
            while (i11 < p69VarArr.length) {
                if (!(i10 == 0 && i11 == s69Var.S) && (i10 != 1 || i11 == s69Var.S)) {
                    f2 = f17;
                    float length = i11 - ((p69VarArr.length / 2.0f) - 0.5f);
                    float f18 = i11 == i9 ? interpolation6 : (i11 == 1 || i11 == 3) ? interpolation7 : interpolation8;
                    float M3 = (pl.M(f11) * length) + rectF3.centerX();
                    float centerY2 = rectF3.centerY();
                    p69 p69Var3 = p69VarArr[i11];
                    float M4 = pl.M(f);
                    float measuredWidth = t69Var2.getMeasuredWidth() - pl.M(f);
                    t69Var = t69Var2;
                    float f19 = rectF3.left;
                    f3 = interpolation8;
                    float f20 = rectF3.right;
                    if (i11 == s69Var.S && s69Var.P) {
                        f4 = M3;
                        i2 = i11;
                        p69Var = p69Var3;
                        f5 = measuredWidth;
                        i3 = 2;
                        rectF = rectF3;
                        f6 = f16;
                    } else {
                        p69Var3.getClass();
                        float M5 = (pl.M(2.0f) * p69Var3.o) + f18;
                        i2 = i11;
                        p69Var = p69Var3;
                        f5 = measuredWidth;
                        i3 = 2;
                        rectF = rectF3;
                        f6 = f16;
                        f4 = M3;
                        p69Var.a(f4, centerY2, M5, f6, canvas);
                    }
                    float f21 = p69Var.o;
                    i4 = i2;
                    if (f21 <= 0.0f || p69Var.h == null) {
                        b = 0;
                    } else {
                        float f22 = (f21 * 0.15f) + 0.85f;
                        canvas.save();
                        canvas.scale(f22, f22, f4, centerY2);
                        float f23 = p69Var.o * f6;
                        float width = p69Var.h.getWidth() + (pl.M(f2) << 1);
                        p69Var.i = p69.b(p69.b(f4, width, f19, f20), width, M4, f5) - (width / 2.0f);
                        p69Var.j = centerY2 - pl.M(58.0f);
                        if (p69Var.f == null) {
                            s69 s69Var2 = p69Var.a;
                            if (!s69Var2.U) {
                                p69Var.g = s69Var2.M;
                                b = 0;
                                yl0 yl0Var5 = new yl0(new xl0() { // from class: o69
                                    @Override // xl0
                                    public final void m(Canvas canvas2, int i102) {
                                        switch (b) {
                                            case 0:
                                                p69 p69Var32 = p69Var;
                                                p69Var32.getClass();
                                                canvas2.save();
                                                canvas2.translate(-p69Var32.i, -p69Var32.j);
                                                float f162 = p69Var32.i;
                                                float f172 = p69Var32.j;
                                                float f182 = i102 / 255.0f;
                                                RectF rectF42 = pl.P;
                                                float M32 = pl.M(21.0f) / 2.0f;
                                                rectF42.set(f162, f172, p69Var32.h.getWidth() + f162 + (pl.M(8.0f) << 1), pl.M(21.0f) + f172);
                                                md2 md2Var2 = p69Var32.b;
                                                boolean i22 = md2Var2.i2();
                                                Paint paint2 = p69Var32.g;
                                                if (paint2 != null) {
                                                    int alpha = paint2.getAlpha();
                                                    paint2.setAlpha((int) (255.0f * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, paint2);
                                                    paint2.setAlpha(alpha);
                                                } else {
                                                    Point point = pl.q;
                                                    md2Var2.z(0.0f, 0.0f, point.x, point.y);
                                                    Paint c2 = md2Var2.c2("paintChatActionBackground");
                                                    int alpha2 = c2.getAlpha();
                                                    c2.setAlpha((int) ((i22 ? alpha2 : 229.5f) * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, c2);
                                                    c2.setAlpha(alpha2);
                                                }
                                                if (i22 || paint2 != null) {
                                                    int alpha3 = wtb.h2.getAlpha();
                                                    wtb.h2.setAlpha((int) (alpha3 * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, wtb.h2);
                                                    wtb.h2.setAlpha(alpha3);
                                                }
                                                canvas2.save();
                                                canvas2.translate(f162 + pl.M(8.0f), ((pl.M(21.0f) - p69Var32.h.getHeight()) / 2.0f) + f172);
                                                int alpha4 = p69Var32.h.getPaint().getAlpha();
                                                p69Var32.h.getPaint().setAlpha((int) (alpha4 * f182));
                                                p69Var32.h.draw(canvas2);
                                                p69Var32.h.getPaint().setAlpha(alpha4);
                                                canvas2.restore();
                                                canvas2.restore();
                                                break;
                                            default:
                                                float M42 = pl.M(21.0f);
                                                p69Var.a(M42, M42, M42, i102 / 255.0f, canvas2);
                                                break;
                                        }
                                    }
                                });
                                p69Var.f = yl0Var5;
                                yl0Var5.b((int) width, pl.M(21.0f), 3.0f, pl.M(4.0f));
                                yl0Var = p69Var.f;
                                if (yl0Var != null) {
                                    float f24 = p69Var.i;
                                    float f25 = p69Var.j;
                                    yl0Var.setBounds((int) f24, (int) f25, (int) (f24 + width), (int) (f25 + pl.M(21.0f)));
                                    yl0 yl0Var6 = p69Var.f;
                                    yl0Var6.i = (int) (f23 * 255.0f);
                                    yl0Var6.draw(canvas);
                                }
                                canvas.restore();
                            }
                        }
                        b = 0;
                        yl0Var = p69Var.f;
                        if (yl0Var != null) {
                        }
                        canvas.restore();
                    }
                } else {
                    i4 = i11;
                    i3 = i9;
                    rectF = rectF3;
                    t69Var = t69Var2;
                    f3 = interpolation8;
                    b = b2;
                    f2 = f17;
                    f6 = f16;
                }
                i11 = i4 + 1;
                s69Var = this;
                f17 = f2;
                f16 = f6;
                b2 = b;
                rectF3 = rectF;
                i9 = i3;
                t69Var2 = t69Var;
                interpolation8 = f3;
                f11 = 53.0f;
            }
            i10++;
            s69Var = this;
            rectF3 = rectF3;
            t69Var2 = t69Var2;
            f11 = 53.0f;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    public final int i() {
        return pl.M((53 * this.x.length) + 7);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ObjectAnimator objectAnimator = this.a0;
        s49 s49Var = this.b;
        if (animator == objectAnimator) {
            this.E.setHideSideButtonByQuickShare(false);
            this.N = true;
            invalidateSelf();
            if (this.O) {
                s49Var.run();
                return;
            }
            return;
        }
        if (animator == this.b0) {
            this.O = true;
            invalidateSelf();
            b31 b31Var = this.X;
            if (b31Var != null) {
                b31Var.a.setVisibility(0);
            }
            if (this.N) {
                s49Var.run();
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
