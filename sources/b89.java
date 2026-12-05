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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class b89 extends Drawable implements Animator.AnimatorListener {
    public static final RectF c0 = new RectF();
    public static final Rect d0 = new Rect();
    public static final int[] e0 = new int[2];
    public static final dn f0 = new dn("openFactor", (byte) 12);
    public static final dn g0 = new dn("openFactor", (byte) 13);
    public final ld2 E;
    public final e97 F;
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
    public final c89 a;
    public final qy8 b;
    public final LinearGradient f;
    public final y79[] x;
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

    public b89(c89 c89Var, ld2 ld2Var, ArrayList arrayList, qy8 qy8Var) {
        this.b = qy8Var;
        this.a = c89Var;
        this.E = ld2Var;
        this.F = ld2Var.getMessageObject();
        this.x = new y79[Math.min(5, arrayList.size())];
        int i = 0;
        while (true) {
            y79[] y79VarArr = this.x;
            if (i >= y79VarArr.length) {
                this.c.setStyle(Paint.Style.FILL);
                Drawable mutate = c89Var.getContext().getDrawable(R.drawable.reactions_bubble_shadow).mutate();
                this.y = mutate;
                ld2Var.setHideSideButtonByQuickShare(true);
                c89Var.performHapticFeedback(3, 1);
                int v0 = lvb.v0(lvb.G8, this.E.getResourcesProvider());
                mutate.setColorFilter(new PorterDuffColorFilter(lvb.w0(null, lvb.Ke, false), PorterDuff.Mode.MULTIPLY));
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(100.0f), new int[]{v0, 16777215 & v0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.f = linearGradient;
                this.c.setShader(linearGradient);
                ObjectAnimator objectAnimator = this.a0;
                LinearInterpolator linearInterpolator = a89.b;
                objectAnimator.setInterpolator(linearInterpolator);
                this.a0.addListener(this);
                this.b0.setInterpolator(linearInterpolator);
                this.b0.addListener(this);
                pl.l2(new wm7(this, (byte) 25), 15.0f);
                return;
            }
            y79VarArr[i] = new y79(this, ((Long) arrayList.get(i)).longValue());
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
        float d = wx6.d(f9, f7, sqrt, f);
        float d2 = wx6.d(f9, f8, sqrt, f2);
        float f10 = (f8 * sqrt2) / sqrt;
        float f11 = d + f10;
        float f12 = (sqrt2 * f7) / sqrt;
        float f13 = d2 - f12;
        float f14 = d - f10;
        float f15 = d2 + f12;
        return (f11 == f14 || f11 >= f14) ? f13 > f15 ? new PointF(f11, f13) : new PointF(f14, f15) : z ? new PointF(f11, f13) : new PointF(f14, f15);
    }

    public static float h(float f, float f2, float f3) {
        return tg4.A(f2, f, f3, f);
    }

    public static z79 j(Interpolator interpolator, int i, int i2, int i3, boolean z) {
        float f = i3;
        return new z79(z, i / f, i2 / f, interpolator);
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
        float interpolation = 1.0f - a89.p.getInterpolation(this.H);
        float interpolation2 = (a89.h.getInterpolation(this.H) - a89.i.getInterpolation(this.H)) * pl.M(13.0f);
        RectF rectF = this.n;
        RectF rectF2 = this.h;
        rectF.set(rectF2);
        rectF.offset(0.0f, -interpolation2);
        float h = h(rectF.height(), (pl.M(2.0f) * interpolation) + pl.M(m5f.a), a89.l.getInterpolation(this.H)) / 2.0f;
        z79 z79Var = a89.m;
        float h2 = h(rectF.width(), (pl.M(10.0f) * interpolation) + i(), z79Var.getInterpolation(this.H));
        float f = h * 2.0f;
        float max = Math.max(h2, f);
        float interpolation3 = (z79Var.getInterpolation(this.H) * Math.min(pl.M(-12.0f) + this.G, (max - Math.max(rectF.width(), f)) / 2.0f)) + rectF2.centerX() + h;
        float interpolation4 = ((rectF2.bottom - h) - 1.0f) - (a89.n.getInterpolation(this.H) * ((pl.M(6.0f) * interpolation) + pl.M(38.0f)));
        RectF rectF3 = this.r;
        rectF3.left = interpolation3 - max;
        rectF3.top = interpolation4 - h;
        rectF3.right = interpolation3;
        rectF3.bottom = interpolation4 + h;
        if (!this.R || this.N) {
            return;
        }
        float h3 = h(pl.M(5.0f), pl.M(3.0f), a89.o.getInterpolation(this.H));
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
            yl0 yl0Var = new yl0(new r58((Object) this, (byte) 24));
            this.Q = yl0Var;
            RectF rectF = this.r;
            yl0Var.b((int) rectF.width(), (int) (rectF.height() + pl.M(30.0f)), 4.0f, pl.M(10.0f));
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        f(canvas, false, rt7.d4);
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
        for (y79 y79Var : this.x) {
            yl0 yl0Var2 = y79Var.f;
            if (yl0Var2 != null) {
                yl0Var2.a();
            }
            yl0 yl0Var3 = y79Var.e;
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
        c89 c89Var;
        float f3;
        float f4;
        int i2;
        final y79 y79Var;
        float f5;
        int i3;
        RectF rectF;
        float f6;
        int i4;
        final byte b;
        yl0 yl0Var;
        b89 b89Var = this;
        boolean z2 = b89Var.T;
        c89 c89Var2 = b89Var.a;
        byte b2 = 0;
        ld2 ld2Var = b89Var.E;
        if (!z2) {
            int[] iArr = e0;
            ld2Var.getLocationInWindow(iArr);
            int i5 = iArr[0];
            int i6 = iArr[1];
            c89Var2.getLocationInWindow(iArr);
            int i7 = iArr[0];
            int i8 = iArr[1];
            b89Var.V = i5 - i7;
            b89Var.W = i6 - i8;
            float M = pl.M(16.0f);
            float sideButtonStartX = ld2Var.getSideButtonStartX() + b89Var.V + M;
            float sideButtonStartY = ld2Var.getSideButtonStartY() + b89Var.W + M;
            float f7 = sideButtonStartX - M;
            float f8 = sideButtonStartY - M;
            float f9 = sideButtonStartX + M;
            float f10 = sideButtonStartY + M;
            RectF rectF2 = b89Var.h;
            rectF2.set(f7, f8, f9, f10);
            float M2 = pl.M(16.0f);
            if (rectF2.right + pl.M(48.0f) + M2 > c89Var2.getMeasuredWidth()) {
                b89Var.G = Math.max(0.0f, (c89Var2.getMeasuredWidth() - M2) - rectF2.right);
            } else if (((rectF2.right + pl.M(48.0f)) - b89Var.i()) - M2 < 0.0f) {
                b89Var.G = Math.max(0.0f, (M2 + b89Var.i()) - rectF2.right);
            } else {
                b89Var.G = pl.M(48.0f);
            }
            b89Var.a0.start();
            b89Var.T = true;
        }
        yl0 yl0Var2 = b89Var.Q;
        float f11 = 53.0f;
        y79[] y79VarArr = b89Var.x;
        int i9 = 2;
        RectF rectF3 = b89Var.r;
        if (yl0Var2 != null && !z) {
            yl0Var2.setBounds((int) rectF3.left, (int) (rectF3.top - pl.M(30.0f)), (int) rectF3.right, (int) rectF3.bottom);
            b89Var.Q.i = (int) ((1.0f - a89.c.getInterpolation(b89Var.I)) * 255.0f);
            b89Var.Q.draw(canvas);
            if (b89Var.S != -1) {
                float interpolation = 1.0f - a89.e.getInterpolation(b89Var.I);
                float interpolation2 = a89.d.getInterpolation(b89Var.I);
                float centerX = rectF3.centerX() + (pl.M(53.0f) * (b89Var.S - 2));
                float centerY = rectF3.centerY();
                float f12 = b89Var.Y;
                float f13 = b89Var.Z;
                float f14 = (centerX + f12) / 2.0f;
                b31 b31Var = b89Var.X;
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
                final y79 y79Var2 = y79VarArr[b89Var.S];
                if (y79Var2.e == null) {
                    final byte b3 = 1;
                    yl0 yl0Var3 = new yl0(new xl0() { // from class: x79
                        @Override // xl0
                        public final void m(Canvas canvas2, int i10) {
                            switch (b3) {
                                case 0:
                                    y79 y79Var3 = y79Var2;
                                    y79Var3.getClass();
                                    canvas2.save();
                                    canvas2.translate(-y79Var3.i, -y79Var3.j);
                                    float f16 = y79Var3.i;
                                    float f17 = y79Var3.j;
                                    float f18 = i10 / 255.0f;
                                    RectF rectF4 = pl.P;
                                    float M3 = pl.M(21.0f) / 2.0f;
                                    rectF4.set(f16, f17, y79Var3.h.getWidth() + f16 + (pl.M(8.0f) << 1), pl.M(21.0f) + f17);
                                    ld2 ld2Var2 = y79Var3.b;
                                    boolean i22 = ld2Var2.i2();
                                    Paint paint = y79Var3.g;
                                    if (paint != null) {
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (255.0f * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, paint);
                                        paint.setAlpha(alpha);
                                    } else {
                                        Point point = pl.q;
                                        ld2Var2.y(0.0f, 0.0f, point.x, point.y);
                                        Paint c2 = ld2Var2.c2("paintChatActionBackground");
                                        int alpha2 = c2.getAlpha();
                                        c2.setAlpha((int) ((i22 ? alpha2 : 229.5f) * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, c2);
                                        c2.setAlpha(alpha2);
                                    }
                                    if (i22 || paint != null) {
                                        int alpha3 = lvb.h2.getAlpha();
                                        lvb.h2.setAlpha((int) (alpha3 * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, lvb.h2);
                                        lvb.h2.setAlpha(alpha3);
                                    }
                                    canvas2.save();
                                    canvas2.translate(f16 + pl.M(8.0f), ((pl.M(21.0f) - y79Var3.h.getHeight()) / 2.0f) + f17);
                                    int alpha4 = y79Var3.h.getPaint().getAlpha();
                                    y79Var3.h.getPaint().setAlpha((int) (alpha4 * f18));
                                    y79Var3.h.draw(canvas2);
                                    y79Var3.h.getPaint().setAlpha(alpha4);
                                    canvas2.restore();
                                    canvas2.restore();
                                    break;
                                default:
                                    float M4 = pl.M(21.0f);
                                    y79Var2.a(M4, M4, M4, i10 / 255.0f, canvas2);
                                    break;
                            }
                        }
                    });
                    y79Var2.e = yl0Var3;
                    yl0Var3.b(pl.M(42.0f), pl.M(42.0f), 4.0f, pl.M(10.0f));
                }
                canvas.save();
                canvas.translate(h - h3, f15 - h3);
                canvas.scale(h3 / pl.M(21.0f), h3 / pl.M(21.0f));
                yl0 yl0Var4 = y79Var2.e;
                yl0Var4.i = (int) (interpolation * 255.0f);
                yl0Var4.draw(canvas);
                canvas.restore();
                return;
            }
            return;
        }
        float f16 = !z ? 1.0f - b89Var.I : i / 255.0f;
        float h4 = h(0.3f, 0.075f, a89.k.getInterpolation(b89Var.H));
        Matrix matrix = b89Var.d;
        matrix.reset();
        matrix.setScale(h4, h4);
        matrix.postTranslate(0.0f, rectF3.bottom);
        b89Var.f.setLocalMatrix(matrix);
        int interpolation3 = (int) (a89.j.getInterpolation(b89Var.H) * 255.0f * f16);
        Paint paint = b89Var.c;
        paint.setAlpha(interpolation3);
        RectF rectF4 = c0;
        rectF4.set(rectF3);
        float f17 = 8.0f;
        rectF4.inset(-pl.M(8.0f), -pl.M(8.0f));
        Rect rect = d0;
        rectF4.round(rect);
        Drawable drawable = b89Var.y;
        drawable.setAlpha((int) (f16 * 255.0f));
        drawable.setBounds(rect);
        drawable.draw(canvas);
        boolean z3 = b89Var.N;
        RectF rectF5 = b89Var.n;
        if (z3) {
            f = 16.0f;
        } else {
            f = 16.0f;
            float interpolation4 = (a89.f.getInterpolation(b89Var.H) - a89.g.getInterpolation(b89Var.H)) * (-40.0f);
            canvas.save();
            canvas.translate(rectF5.left, rectF5.top);
            canvas.rotate(interpolation4, pl.M(16.0f), pl.M(16.0f));
            canvas.translate(-ld2Var.getSideButtonStartX(), -ld2Var.getSideButtonStartY());
            ld2Var.x1(canvas, true);
            canvas.restore();
        }
        if (!b89Var.R || b89Var.N) {
            float min2 = Math.min(rectF3.width(), rectF3.height()) / 2.0f;
            float min3 = Math.min(rectF5.width(), rectF5.height()) / 2.0f;
            canvas.drawRoundRect(rectF3, min2, min2, paint);
            if (!b89Var.N) {
                canvas.drawRoundRect(rectF5, min3, min3, paint);
            }
        } else {
            canvas.drawPath(b89Var.e, paint);
        }
        float interpolation5 = a89.t.getInterpolation(b89Var.H) * pl.M(2.0f);
        float interpolation6 = ((a89.q.getInterpolation(b89Var.H) * pl.M(44.0f)) / 2.0f) - interpolation5;
        float interpolation7 = ((a89.r.getInterpolation(b89Var.H) * pl.M(44.0f)) / 2.0f) - interpolation5;
        float interpolation8 = ((a89.s.getInterpolation(b89Var.H) * pl.M(44.0f)) / 2.0f) - interpolation5;
        int i10 = 0;
        while (i10 < i9) {
            int i11 = b2;
            while (i11 < y79VarArr.length) {
                if (!(i10 == 0 && i11 == b89Var.S) && (i10 != 1 || i11 == b89Var.S)) {
                    f2 = f17;
                    float length = i11 - ((y79VarArr.length / 2.0f) - 0.5f);
                    float f18 = i11 == i9 ? interpolation6 : (i11 == 1 || i11 == 3) ? interpolation7 : interpolation8;
                    float M3 = (pl.M(f11) * length) + rectF3.centerX();
                    float centerY2 = rectF3.centerY();
                    y79 y79Var3 = y79VarArr[i11];
                    float M4 = pl.M(f);
                    float measuredWidth = c89Var2.getMeasuredWidth() - pl.M(f);
                    c89Var = c89Var2;
                    float f19 = rectF3.left;
                    f3 = interpolation8;
                    float f20 = rectF3.right;
                    if (i11 == b89Var.S && b89Var.P) {
                        f4 = M3;
                        i2 = i11;
                        y79Var = y79Var3;
                        f5 = measuredWidth;
                        i3 = 2;
                        rectF = rectF3;
                        f6 = f16;
                    } else {
                        y79Var3.getClass();
                        float M5 = (pl.M(2.0f) * y79Var3.o) + f18;
                        i2 = i11;
                        y79Var = y79Var3;
                        f5 = measuredWidth;
                        i3 = 2;
                        rectF = rectF3;
                        f6 = f16;
                        f4 = M3;
                        y79Var.a(f4, centerY2, M5, f6, canvas);
                    }
                    float f21 = y79Var.o;
                    i4 = i2;
                    if (f21 <= 0.0f || y79Var.h == null) {
                        b = 0;
                    } else {
                        float f22 = (f21 * 0.15f) + 0.85f;
                        canvas.save();
                        canvas.scale(f22, f22, f4, centerY2);
                        float f23 = y79Var.o * f6;
                        float width = y79Var.h.getWidth() + (pl.M(f2) << 1);
                        y79Var.i = y79.b(y79.b(f4, width, f19, f20), width, M4, f5) - (width / 2.0f);
                        y79Var.j = centerY2 - pl.M(58.0f);
                        if (y79Var.f == null) {
                            b89 b89Var2 = y79Var.a;
                            if (!b89Var2.U) {
                                y79Var.g = b89Var2.M;
                                b = 0;
                                yl0 yl0Var5 = new yl0(new xl0() { // from class: x79
                                    @Override // xl0
                                    public final void m(Canvas canvas2, int i102) {
                                        switch (b) {
                                            case 0:
                                                y79 y79Var32 = y79Var;
                                                y79Var32.getClass();
                                                canvas2.save();
                                                canvas2.translate(-y79Var32.i, -y79Var32.j);
                                                float f162 = y79Var32.i;
                                                float f172 = y79Var32.j;
                                                float f182 = i102 / 255.0f;
                                                RectF rectF42 = pl.P;
                                                float M32 = pl.M(21.0f) / 2.0f;
                                                rectF42.set(f162, f172, y79Var32.h.getWidth() + f162 + (pl.M(8.0f) << 1), pl.M(21.0f) + f172);
                                                ld2 ld2Var2 = y79Var32.b;
                                                boolean i22 = ld2Var2.i2();
                                                Paint paint2 = y79Var32.g;
                                                if (paint2 != null) {
                                                    int alpha = paint2.getAlpha();
                                                    paint2.setAlpha((int) (255.0f * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, paint2);
                                                    paint2.setAlpha(alpha);
                                                } else {
                                                    Point point = pl.q;
                                                    ld2Var2.y(0.0f, 0.0f, point.x, point.y);
                                                    Paint c2 = ld2Var2.c2("paintChatActionBackground");
                                                    int alpha2 = c2.getAlpha();
                                                    c2.setAlpha((int) ((i22 ? alpha2 : 229.5f) * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, c2);
                                                    c2.setAlpha(alpha2);
                                                }
                                                if (i22 || paint2 != null) {
                                                    int alpha3 = lvb.h2.getAlpha();
                                                    lvb.h2.setAlpha((int) (alpha3 * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, lvb.h2);
                                                    lvb.h2.setAlpha(alpha3);
                                                }
                                                canvas2.save();
                                                canvas2.translate(f162 + pl.M(8.0f), ((pl.M(21.0f) - y79Var32.h.getHeight()) / 2.0f) + f172);
                                                int alpha4 = y79Var32.h.getPaint().getAlpha();
                                                y79Var32.h.getPaint().setAlpha((int) (alpha4 * f182));
                                                y79Var32.h.draw(canvas2);
                                                y79Var32.h.getPaint().setAlpha(alpha4);
                                                canvas2.restore();
                                                canvas2.restore();
                                                break;
                                            default:
                                                float M42 = pl.M(21.0f);
                                                y79Var.a(M42, M42, M42, i102 / 255.0f, canvas2);
                                                break;
                                        }
                                    }
                                });
                                y79Var.f = yl0Var5;
                                yl0Var5.b((int) width, pl.M(21.0f), 3.0f, pl.M(4.0f));
                                yl0Var = y79Var.f;
                                if (yl0Var != null) {
                                    float f24 = y79Var.i;
                                    float f25 = y79Var.j;
                                    yl0Var.setBounds((int) f24, (int) f25, (int) (f24 + width), (int) (f25 + pl.M(21.0f)));
                                    yl0 yl0Var6 = y79Var.f;
                                    yl0Var6.i = (int) (f23 * 255.0f);
                                    yl0Var6.draw(canvas);
                                }
                                canvas.restore();
                            }
                        }
                        b = 0;
                        yl0Var = y79Var.f;
                        if (yl0Var != null) {
                        }
                        canvas.restore();
                    }
                } else {
                    i4 = i11;
                    i3 = i9;
                    rectF = rectF3;
                    c89Var = c89Var2;
                    f3 = interpolation8;
                    b = b2;
                    f2 = f17;
                    f6 = f16;
                }
                i11 = i4 + 1;
                b89Var = this;
                f17 = f2;
                f16 = f6;
                b2 = b;
                rectF3 = rectF;
                i9 = i3;
                c89Var2 = c89Var;
                interpolation8 = f3;
                f11 = 53.0f;
            }
            i10++;
            b89Var = this;
            rectF3 = rectF3;
            c89Var2 = c89Var2;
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
        qy8 qy8Var = this.b;
        if (animator == objectAnimator) {
            this.E.setHideSideButtonByQuickShare(false);
            this.N = true;
            invalidateSelf();
            if (this.O) {
                qy8Var.run();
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
                qy8Var.run();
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
