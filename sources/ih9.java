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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ih9 extends Drawable implements Animator.AnimatorListener {
    public static final RectF f0 = new RectF();
    public static final Rect g0 = new Rect();
    public static final int[] h0 = new int[2];
    public static final qn i0 = new qn("openFactor", (byte) 12);
    public static final qn j0 = new qn("openFactor", (byte) 13);
    public final bf2 H;
    public final ug7 I;
    public float J;
    public Bitmap M;
    public BitmapShader N;
    public Paint P;
    public ym0 T;
    public boolean W;
    public boolean X;
    public int Y;
    public int Z;
    public final jh9 a;
    public d41 a0;
    public final of9 b;
    public float b0;
    public float c0;
    public final LinearGradient f;
    public final fh9[] x;
    public final Drawable y;
    public final Paint c = new Paint(1);
    public final Matrix d = new Matrix();
    private final Path e = new Path();
    public final RectF h = new RectF();
    public final RectF n = new RectF();
    public final RectF r = new RectF();
    public final RectF s = new RectF();
    public final RectF w = new RectF();
    public float K = 0.0f;
    public float L = 0.0f;
    public final Matrix O = new Matrix();
    public boolean Q = false;
    public boolean R = false;
    public boolean S = false;
    public boolean U = true;
    public int V = -1;
    public final ObjectAnimator d0 = ObjectAnimator.ofFloat(this, i0, 1.0f).setDuration(560L);
    public final ObjectAnimator e0 = ObjectAnimator.ofFloat(this, j0, 1.0f).setDuration(240L);

    public ih9(jh9 jh9Var, bf2 bf2Var, ArrayList arrayList, of9 of9Var) {
        this.b = of9Var;
        this.a = jh9Var;
        this.H = bf2Var;
        this.I = bf2Var.getMessageObject();
        this.x = new fh9[Math.min(5, arrayList.size())];
        int i = 0;
        while (true) {
            fh9[] fh9VarArr = this.x;
            if (i >= fh9VarArr.length) {
                this.c.setStyle(Paint.Style.FILL);
                Drawable mutate = jh9Var.getContext().getDrawable(R.drawable.reactions_bubble_shadow).mutate();
                this.y = mutate;
                bf2Var.setHideSideButtonByQuickShare(true);
                jh9Var.performHapticFeedback(3, 1);
                int u0 = j6c.u0(j6c.A8, this.H.getResourcesProvider());
                mutate.setColorFilter(new PorterDuffColorFilter(j6c.v0(null, j6c.Ee, false), PorterDuff.Mode.MULTIPLY));
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(100.0f), new int[]{u0, 16777215 & u0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.f = linearGradient;
                this.c.setShader(linearGradient);
                ObjectAnimator objectAnimator = this.d0;
                LinearInterpolator linearInterpolator = hh9.b;
                objectAnimator.setInterpolator(linearInterpolator);
                this.d0.addListener(this);
                this.e0.setInterpolator(linearInterpolator);
                this.e0.addListener(this);
                cm.m2(new hi7(this, (byte) 26), 15.0f);
                return;
            }
            fh9VarArr[i] = new fh9(this, ((Long) arrayList.get(i)).longValue());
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
        float b = ny6.b(f9, f7, sqrt, f);
        float b2 = ny6.b(f9, f8, sqrt, f2);
        float f10 = (f8 * sqrt2) / sqrt;
        float f11 = b + f10;
        float f12 = (sqrt2 * f7) / sqrt;
        float f13 = b2 - f12;
        float f14 = b - f10;
        float f15 = b2 + f12;
        return (f11 == f14 || f11 >= f14) ? f13 > f15 ? new PointF(f11, f13) : new PointF(f14, f15) : z ? new PointF(f11, f13) : new PointF(f14, f15);
    }

    public static float h(float f, float f2, float f3) {
        return nk4.z(f2, f, f3, f);
    }

    public static gh9 j(Interpolator interpolator, int i, int i2, int i3, boolean z) {
        float f = i3;
        return new gh9(z, i / f, i2 / f, interpolator);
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
            this.U = false;
        }
        path.arcTo(rectF, f, f3);
    }

    public final void c() {
        float interpolation = 1.0f - hh9.p.getInterpolation(this.K);
        float interpolation2 = (hh9.h.getInterpolation(this.K) - hh9.i.getInterpolation(this.K)) * cm.M(13.0f);
        RectF rectF = this.n;
        RectF rectF2 = this.h;
        rectF.set(rectF2);
        rectF.offset(0.0f, -interpolation2);
        float h = h(rectF.height(), (cm.M(2.0f) * interpolation) + cm.M(kjf.a), hh9.l.getInterpolation(this.K)) / 2.0f;
        gh9 gh9Var = hh9.m;
        float h2 = h(rectF.width(), (cm.M(10.0f) * interpolation) + i(), gh9Var.getInterpolation(this.K));
        float f = h * 2.0f;
        float max = Math.max(h2, f);
        float interpolation3 = (gh9Var.getInterpolation(this.K) * Math.min(cm.M(-12.0f) + this.J, (max - Math.max(rectF.width(), f)) / 2.0f)) + rectF2.centerX() + h;
        float interpolation4 = ((rectF2.bottom - h) - 1.0f) - (hh9.n.getInterpolation(this.K) * ((cm.M(6.0f) * interpolation) + cm.M(38.0f)));
        RectF rectF3 = this.r;
        rectF3.left = interpolation3 - max;
        rectF3.top = interpolation4 - h;
        rectF3.right = interpolation3;
        rectF3.bottom = interpolation4 + h;
        if (!this.U || this.Q) {
            return;
        }
        float h3 = h(cm.M(5.0f), cm.M(3.0f), hh9.o.getInterpolation(this.K));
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
                this.U = false;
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
                this.U = false;
            }
        }
        RectF rectF5 = this.w;
        rectF5.set(centerX2 - h3, f3 - h3, centerX2 + h3, f3 + h3);
        float abs2 = Math.abs(rectF4.centerX() - rectF5.centerX());
        float abs3 = Math.abs(rectF4.centerY() - rectF5.centerY());
        if (Math.sqrt((abs3 * abs3) + (abs2 * abs2)) <= (rectF5.width() + rectF4.width()) / 2.0f && this.U) {
            this.U = false;
        }
        if (this.U) {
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
            RectF rectF6 = f0;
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
        this.e0.start();
        this.S = true;
        if (this.Q && !this.X) {
            ym0 ym0Var = new ym0(new td8(this, (byte) 26));
            this.T = ym0Var;
            RectF rectF = this.r;
            ym0Var.b((int) rectF.width(), (int) (rectF.height() + cm.M(30.0f)), 4.0f, cm.M(10.0f));
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        f(canvas, false, v18.d4);
    }

    public final void e() {
        this.H.setHideSideButtonByQuickShare(false);
        if (this.X) {
            return;
        }
        this.X = true;
        Bitmap bitmap = this.M;
        if (bitmap != null) {
            bitmap.recycle();
        }
        ym0 ym0Var = this.T;
        if (ym0Var != null) {
            ym0Var.a();
        }
        for (fh9 fh9Var : this.x) {
            ym0 ym0Var2 = fh9Var.f;
            if (ym0Var2 != null) {
                ym0Var2.a();
            }
            ym0 ym0Var3 = fh9Var.e;
            if (ym0Var3 != null) {
                ym0Var3.a();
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
        jh9 jh9Var;
        float f3;
        float f4;
        int i2;
        final fh9 fh9Var;
        float f5;
        int i3;
        RectF rectF;
        float f6;
        int i4;
        final byte b;
        ym0 ym0Var;
        ih9 ih9Var = this;
        boolean z2 = ih9Var.W;
        jh9 jh9Var2 = ih9Var.a;
        byte b2 = 0;
        bf2 bf2Var = ih9Var.H;
        if (!z2) {
            int[] iArr = h0;
            bf2Var.getLocationInWindow(iArr);
            int i5 = iArr[0];
            int i6 = iArr[1];
            jh9Var2.getLocationInWindow(iArr);
            int i7 = iArr[0];
            int i8 = iArr[1];
            ih9Var.Y = i5 - i7;
            ih9Var.Z = i6 - i8;
            float M = cm.M(16.0f);
            float sideButtonStartX = bf2Var.getSideButtonStartX() + ih9Var.Y + M;
            float sideButtonStartY = bf2Var.getSideButtonStartY() + ih9Var.Z + M;
            float f7 = sideButtonStartX - M;
            float f8 = sideButtonStartY - M;
            float f9 = sideButtonStartX + M;
            float f10 = sideButtonStartY + M;
            RectF rectF2 = ih9Var.h;
            rectF2.set(f7, f8, f9, f10);
            float M2 = cm.M(16.0f);
            if (rectF2.right + cm.M(48.0f) + M2 > jh9Var2.getMeasuredWidth()) {
                ih9Var.J = Math.max(0.0f, (jh9Var2.getMeasuredWidth() - M2) - rectF2.right);
            } else if (((rectF2.right + cm.M(48.0f)) - ih9Var.i()) - M2 < 0.0f) {
                ih9Var.J = Math.max(0.0f, (M2 + ih9Var.i()) - rectF2.right);
            } else {
                ih9Var.J = cm.M(48.0f);
            }
            ih9Var.d0.start();
            ih9Var.W = true;
        }
        ym0 ym0Var2 = ih9Var.T;
        float f11 = 53.0f;
        fh9[] fh9VarArr = ih9Var.x;
        int i9 = 2;
        RectF rectF3 = ih9Var.r;
        if (ym0Var2 != null && !z) {
            ym0Var2.setBounds((int) rectF3.left, (int) (rectF3.top - cm.M(30.0f)), (int) rectF3.right, (int) rectF3.bottom);
            ih9Var.T.i = (int) ((1.0f - hh9.c.getInterpolation(ih9Var.L)) * 255.0f);
            ih9Var.T.draw(canvas);
            if (ih9Var.V != -1) {
                float interpolation = 1.0f - hh9.e.getInterpolation(ih9Var.L);
                float interpolation2 = hh9.d.getInterpolation(ih9Var.L);
                float centerX = rectF3.centerX() + (cm.M(53.0f) * (ih9Var.V - 2));
                float centerY = rectF3.centerY();
                float f12 = ih9Var.b0;
                float f13 = ih9Var.c0;
                float f14 = (centerX + f12) / 2.0f;
                d41 d41Var = ih9Var.a0;
                float min = (d41Var == null || !d41Var.top) ? Math.min(centerY, f13) - cm.M(15.0f) : Math.max(centerY, f13) + cm.M(15.0f);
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
                float h3 = h((cm.M(42.0f) / 2.0f) + cm.M(2.0f), cm.M(12.0f), interpolation2);
                final fh9 fh9Var2 = fh9VarArr[ih9Var.V];
                if (fh9Var2.e == null) {
                    final byte b3 = 1;
                    ym0 ym0Var3 = new ym0(new xm0() { // from class: eh9
                        @Override // xm0
                        public final void l(Canvas canvas2, int i10) {
                            switch (b3) {
                                case 0:
                                    fh9 fh9Var3 = fh9Var2;
                                    fh9Var3.getClass();
                                    canvas2.save();
                                    canvas2.translate(-fh9Var3.i, -fh9Var3.j);
                                    float f16 = fh9Var3.i;
                                    float f17 = fh9Var3.j;
                                    float f18 = i10 / 255.0f;
                                    RectF rectF4 = cm.P;
                                    float M3 = cm.M(21.0f) / 2.0f;
                                    rectF4.set(f16, f17, fh9Var3.h.getWidth() + f16 + (cm.M(8.0f) << 1), cm.M(21.0f) + f17);
                                    bf2 bf2Var2 = fh9Var3.b;
                                    boolean k2 = bf2Var2.k2();
                                    Paint paint = fh9Var3.g;
                                    if (paint != null) {
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (255.0f * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, paint);
                                        paint.setAlpha(alpha);
                                    } else {
                                        Point point = cm.q;
                                        bf2Var2.H3(0.0f, 0.0f, point.x, point.y);
                                        Paint a2 = bf2Var2.a2(1.0f, 1);
                                        int alpha2 = a2.getAlpha();
                                        a2.setAlpha((int) ((k2 ? alpha2 : 229.5f) * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, a2);
                                        a2.setAlpha(alpha2);
                                    }
                                    canvas2.save();
                                    canvas2.translate(f16 + cm.M(8.0f), ((cm.M(21.0f) - fh9Var3.h.getHeight()) / 2.0f) + f17);
                                    int alpha3 = fh9Var3.h.getPaint().getAlpha();
                                    fh9Var3.h.getPaint().setAlpha((int) (alpha3 * f18));
                                    fh9Var3.h.draw(canvas2);
                                    fh9Var3.h.getPaint().setAlpha(alpha3);
                                    canvas2.restore();
                                    canvas2.restore();
                                    break;
                                default:
                                    float M4 = cm.M(21.0f);
                                    fh9Var2.a(M4, M4, M4, i10 / 255.0f, canvas2);
                                    break;
                            }
                        }
                    });
                    fh9Var2.e = ym0Var3;
                    ym0Var3.b(cm.M(42.0f), cm.M(42.0f), 4.0f, cm.M(10.0f));
                }
                canvas.save();
                canvas.translate(h - h3, f15 - h3);
                canvas.scale(h3 / cm.M(21.0f), h3 / cm.M(21.0f));
                ym0 ym0Var4 = fh9Var2.e;
                ym0Var4.i = (int) (interpolation * 255.0f);
                ym0Var4.draw(canvas);
                canvas.restore();
                return;
            }
            return;
        }
        float f16 = !z ? 1.0f - ih9Var.L : i / 255.0f;
        float h4 = h(0.3f, 0.075f, hh9.k.getInterpolation(ih9Var.K));
        Matrix matrix = ih9Var.d;
        matrix.reset();
        matrix.setScale(h4, h4);
        matrix.postTranslate(0.0f, rectF3.bottom);
        ih9Var.f.setLocalMatrix(matrix);
        int interpolation3 = (int) (hh9.j.getInterpolation(ih9Var.K) * 255.0f * f16);
        Paint paint = ih9Var.c;
        paint.setAlpha(interpolation3);
        RectF rectF4 = f0;
        rectF4.set(rectF3);
        float f17 = 8.0f;
        rectF4.inset(-cm.M(8.0f), -cm.M(8.0f));
        Rect rect = g0;
        rectF4.round(rect);
        Drawable drawable = ih9Var.y;
        drawable.setAlpha((int) (f16 * 255.0f));
        drawable.setBounds(rect);
        drawable.draw(canvas);
        boolean z3 = ih9Var.Q;
        RectF rectF5 = ih9Var.n;
        if (z3) {
            f = 16.0f;
        } else {
            f = 16.0f;
            float interpolation4 = (hh9.f.getInterpolation(ih9Var.K) - hh9.g.getInterpolation(ih9Var.K)) * (-40.0f);
            canvas.save();
            canvas.translate(rectF5.left, rectF5.top);
            canvas.rotate(interpolation4, cm.M(16.0f), cm.M(16.0f));
            canvas.translate(-bf2Var.getSideButtonStartX(), -bf2Var.getSideButtonStartY());
            bf2Var.w1(canvas, true);
            canvas.restore();
        }
        if (!ih9Var.U || ih9Var.Q) {
            float min2 = Math.min(rectF3.width(), rectF3.height()) / 2.0f;
            float min3 = Math.min(rectF5.width(), rectF5.height()) / 2.0f;
            canvas.drawRoundRect(rectF3, min2, min2, paint);
            if (!ih9Var.Q) {
                canvas.drawRoundRect(rectF5, min3, min3, paint);
            }
        } else {
            canvas.drawPath(ih9Var.e, paint);
        }
        float interpolation5 = hh9.t.getInterpolation(ih9Var.K) * cm.M(2.0f);
        float interpolation6 = ((hh9.q.getInterpolation(ih9Var.K) * cm.M(44.0f)) / 2.0f) - interpolation5;
        float interpolation7 = ((hh9.r.getInterpolation(ih9Var.K) * cm.M(44.0f)) / 2.0f) - interpolation5;
        float interpolation8 = ((hh9.s.getInterpolation(ih9Var.K) * cm.M(44.0f)) / 2.0f) - interpolation5;
        int i10 = 0;
        while (i10 < i9) {
            int i11 = b2;
            while (i11 < fh9VarArr.length) {
                if (!(i10 == 0 && i11 == ih9Var.V) && (i10 != 1 || i11 == ih9Var.V)) {
                    f2 = f17;
                    float length = i11 - ((fh9VarArr.length / 2.0f) - 0.5f);
                    float f18 = i11 == i9 ? interpolation6 : (i11 == 1 || i11 == 3) ? interpolation7 : interpolation8;
                    float M3 = (cm.M(f11) * length) + rectF3.centerX();
                    float centerY2 = rectF3.centerY();
                    fh9 fh9Var3 = fh9VarArr[i11];
                    float M4 = cm.M(f);
                    float measuredWidth = jh9Var2.getMeasuredWidth() - cm.M(f);
                    jh9Var = jh9Var2;
                    float f19 = rectF3.left;
                    f3 = interpolation8;
                    float f20 = rectF3.right;
                    if (i11 == ih9Var.V && ih9Var.S) {
                        f4 = M3;
                        i2 = i11;
                        fh9Var = fh9Var3;
                        f5 = measuredWidth;
                        i3 = 2;
                        rectF = rectF3;
                        f6 = f16;
                    } else {
                        fh9Var3.getClass();
                        float M5 = (cm.M(2.0f) * fh9Var3.o) + f18;
                        i2 = i11;
                        fh9Var = fh9Var3;
                        f5 = measuredWidth;
                        i3 = 2;
                        rectF = rectF3;
                        f6 = f16;
                        f4 = M3;
                        fh9Var.a(f4, centerY2, M5, f6, canvas);
                    }
                    float f21 = fh9Var.o;
                    i4 = i2;
                    if (f21 <= 0.0f || fh9Var.h == null) {
                        b = 0;
                    } else {
                        float f22 = (f21 * 0.15f) + 0.85f;
                        canvas.save();
                        canvas.scale(f22, f22, f4, centerY2);
                        float f23 = fh9Var.o * f6;
                        float width = fh9Var.h.getWidth() + (cm.M(f2) << 1);
                        fh9Var.i = fh9.b(fh9.b(f4, width, f19, f20), width, M4, f5) - (width / 2.0f);
                        fh9Var.j = centerY2 - cm.M(58.0f);
                        if (fh9Var.f == null) {
                            ih9 ih9Var2 = fh9Var.a;
                            if (!ih9Var2.X) {
                                fh9Var.g = ih9Var2.P;
                                b = 0;
                                ym0 ym0Var5 = new ym0(new xm0() { // from class: eh9
                                    @Override // xm0
                                    public final void l(Canvas canvas2, int i102) {
                                        switch (b) {
                                            case 0:
                                                fh9 fh9Var32 = fh9Var;
                                                fh9Var32.getClass();
                                                canvas2.save();
                                                canvas2.translate(-fh9Var32.i, -fh9Var32.j);
                                                float f162 = fh9Var32.i;
                                                float f172 = fh9Var32.j;
                                                float f182 = i102 / 255.0f;
                                                RectF rectF42 = cm.P;
                                                float M32 = cm.M(21.0f) / 2.0f;
                                                rectF42.set(f162, f172, fh9Var32.h.getWidth() + f162 + (cm.M(8.0f) << 1), cm.M(21.0f) + f172);
                                                bf2 bf2Var2 = fh9Var32.b;
                                                boolean k2 = bf2Var2.k2();
                                                Paint paint2 = fh9Var32.g;
                                                if (paint2 != null) {
                                                    int alpha = paint2.getAlpha();
                                                    paint2.setAlpha((int) (255.0f * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, paint2);
                                                    paint2.setAlpha(alpha);
                                                } else {
                                                    Point point = cm.q;
                                                    bf2Var2.H3(0.0f, 0.0f, point.x, point.y);
                                                    Paint a2 = bf2Var2.a2(1.0f, 1);
                                                    int alpha2 = a2.getAlpha();
                                                    a2.setAlpha((int) ((k2 ? alpha2 : 229.5f) * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, a2);
                                                    a2.setAlpha(alpha2);
                                                }
                                                canvas2.save();
                                                canvas2.translate(f162 + cm.M(8.0f), ((cm.M(21.0f) - fh9Var32.h.getHeight()) / 2.0f) + f172);
                                                int alpha3 = fh9Var32.h.getPaint().getAlpha();
                                                fh9Var32.h.getPaint().setAlpha((int) (alpha3 * f182));
                                                fh9Var32.h.draw(canvas2);
                                                fh9Var32.h.getPaint().setAlpha(alpha3);
                                                canvas2.restore();
                                                canvas2.restore();
                                                break;
                                            default:
                                                float M42 = cm.M(21.0f);
                                                fh9Var.a(M42, M42, M42, i102 / 255.0f, canvas2);
                                                break;
                                        }
                                    }
                                });
                                fh9Var.f = ym0Var5;
                                ym0Var5.b((int) width, cm.M(21.0f), 3.0f, cm.M(4.0f));
                                ym0Var = fh9Var.f;
                                if (ym0Var != null) {
                                    float f24 = fh9Var.i;
                                    float f25 = fh9Var.j;
                                    ym0Var.setBounds((int) f24, (int) f25, (int) (f24 + width), (int) (f25 + cm.M(21.0f)));
                                    ym0 ym0Var6 = fh9Var.f;
                                    ym0Var6.i = (int) (f23 * 255.0f);
                                    ym0Var6.draw(canvas);
                                }
                                canvas.restore();
                            }
                        }
                        b = 0;
                        ym0Var = fh9Var.f;
                        if (ym0Var != null) {
                        }
                        canvas.restore();
                    }
                } else {
                    i4 = i11;
                    i3 = i9;
                    rectF = rectF3;
                    jh9Var = jh9Var2;
                    f3 = interpolation8;
                    b = b2;
                    f2 = f17;
                    f6 = f16;
                }
                i11 = i4 + 1;
                ih9Var = this;
                f17 = f2;
                f16 = f6;
                b2 = b;
                rectF3 = rectF;
                i9 = i3;
                jh9Var2 = jh9Var;
                interpolation8 = f3;
                f11 = 53.0f;
            }
            i10++;
            ih9Var = this;
            rectF3 = rectF3;
            jh9Var2 = jh9Var2;
            f11 = 53.0f;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    public final int i() {
        return cm.M((53 * this.x.length) + 7);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ObjectAnimator objectAnimator = this.d0;
        of9 of9Var = this.b;
        if (animator == objectAnimator) {
            this.H.setHideSideButtonByQuickShare(false);
            this.Q = true;
            invalidateSelf();
            if (this.R) {
                of9Var.run();
                return;
            }
            return;
        }
        if (animator == this.e0) {
            this.R = true;
            invalidateSelf();
            d41 d41Var = this.a0;
            if (d41Var != null) {
                d41Var.a.setVisibility(0);
            }
            if (this.Q) {
                of9Var.run();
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
