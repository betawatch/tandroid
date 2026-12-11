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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class g99 extends Drawable implements Animator.AnimatorListener {
    public static final RectF c0 = new RectF();
    public static final Rect d0 = new Rect();
    public static final int[] e0 = new int[2];
    public static final on f0 = new on("openFactor", (byte) 12);
    public static final on g0 = new on("openFactor", (byte) 13);
    public final td2 E;
    public final ca7 F;
    public float G;
    public Bitmap J;
    public BitmapShader K;
    public Paint M;
    public im0 Q;
    public boolean T;
    public boolean U;
    public int V;
    public int W;
    public l31 X;
    public float Y;
    public float Z;
    public final h99 a;
    public final iz8 b;
    public final LinearGradient f;
    public final d99[] x;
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

    public g99(h99 h99Var, td2 td2Var, ArrayList arrayList, iz8 iz8Var) {
        this.b = iz8Var;
        this.a = h99Var;
        this.E = td2Var;
        this.F = td2Var.getMessageObject();
        this.x = new d99[Math.min(5, arrayList.size())];
        int i = 0;
        while (true) {
            d99[] d99VarArr = this.x;
            if (i >= d99VarArr.length) {
                this.c.setStyle(Paint.Style.FILL);
                Drawable mutate = h99Var.getContext().getDrawable(R.drawable.reactions_bubble_shadow).mutate();
                this.y = mutate;
                td2Var.setHideSideButtonByQuickShare(true);
                h99Var.performHapticFeedback(3, 1);
                int w0 = jwb.w0(jwb.G8, this.E.getResourcesProvider());
                mutate.setColorFilter(new PorterDuffColorFilter(jwb.x0(null, jwb.Ke, false), PorterDuff.Mode.MULTIPLY));
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, am.M(100.0f), new int[]{w0, 16777215 & w0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.f = linearGradient;
                this.c.setShader(linearGradient);
                ObjectAnimator objectAnimator = this.a0;
                LinearInterpolator linearInterpolator = f99.b;
                objectAnimator.setInterpolator(linearInterpolator);
                this.a0.addListener(this);
                this.b0.setInterpolator(linearInterpolator);
                this.b0.addListener(this);
                am.m2(new vn7(this, (byte) 25), 15.0f);
                return;
            }
            d99VarArr[i] = new d99(this, ((Long) arrayList.get(i)).longValue());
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
        float d = xz6.d(f9, f7, sqrt, f);
        float d2 = xz6.d(f9, f8, sqrt, f2);
        float f10 = (f8 * sqrt2) / sqrt;
        float f11 = d + f10;
        float f12 = (sqrt2 * f7) / sqrt;
        float f13 = d2 - f12;
        float f14 = d - f10;
        float f15 = d2 + f12;
        return (f11 == f14 || f11 >= f14) ? f13 > f15 ? new PointF(f11, f13) : new PointF(f14, f15) : z ? new PointF(f11, f13) : new PointF(f14, f15);
    }

    public static float h(float f, float f2, float f3) {
        return ah4.A(f2, f, f3, f);
    }

    public static e99 j(Interpolator interpolator, int i, int i2, int i3, boolean z) {
        float f = i3;
        return new e99(z, i / f, i2 / f, interpolator);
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
        float interpolation = 1.0f - f99.p.getInterpolation(this.H);
        float interpolation2 = (f99.h.getInterpolation(this.H) - f99.i.getInterpolation(this.H)) * am.M(13.0f);
        RectF rectF = this.n;
        RectF rectF2 = this.h;
        rectF.set(rectF2);
        rectF.offset(0.0f, -interpolation2);
        float h = h(rectF.height(), (am.M(2.0f) * interpolation) + am.M(d6f.a), f99.l.getInterpolation(this.H)) / 2.0f;
        e99 e99Var = f99.m;
        float h2 = h(rectF.width(), (am.M(10.0f) * interpolation) + i(), e99Var.getInterpolation(this.H));
        float f = h * 2.0f;
        float max = Math.max(h2, f);
        float interpolation3 = (e99Var.getInterpolation(this.H) * Math.min(am.M(-12.0f) + this.G, (max - Math.max(rectF.width(), f)) / 2.0f)) + rectF2.centerX() + h;
        float interpolation4 = ((rectF2.bottom - h) - 1.0f) - (f99.n.getInterpolation(this.H) * ((am.M(6.0f) * interpolation) + am.M(38.0f)));
        RectF rectF3 = this.r;
        rectF3.left = interpolation3 - max;
        rectF3.top = interpolation4 - h;
        rectF3.right = interpolation3;
        rectF3.bottom = interpolation4 + h;
        if (!this.R || this.N) {
            return;
        }
        float h3 = h(am.M(5.0f), am.M(3.0f), f99.o.getInterpolation(this.H));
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
            im0 im0Var = new im0(new e68((Object) this, (byte) 25));
            this.Q = im0Var;
            RectF rectF = this.r;
            im0Var.b((int) rectF.width(), (int) (rectF.height() + am.M(30.0f)), 4.0f, am.M(10.0f));
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        f(canvas, false, ru7.d4);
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
        im0 im0Var = this.Q;
        if (im0Var != null) {
            im0Var.a();
        }
        for (d99 d99Var : this.x) {
            im0 im0Var2 = d99Var.f;
            if (im0Var2 != null) {
                im0Var2.a();
            }
            im0 im0Var3 = d99Var.e;
            if (im0Var3 != null) {
                im0Var3.a();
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
        h99 h99Var;
        float f3;
        float f4;
        int i2;
        final d99 d99Var;
        float f5;
        int i3;
        RectF rectF;
        float f6;
        int i4;
        final byte b;
        im0 im0Var;
        g99 g99Var = this;
        boolean z2 = g99Var.T;
        h99 h99Var2 = g99Var.a;
        byte b2 = 0;
        td2 td2Var = g99Var.E;
        if (!z2) {
            int[] iArr = e0;
            td2Var.getLocationInWindow(iArr);
            int i5 = iArr[0];
            int i6 = iArr[1];
            h99Var2.getLocationInWindow(iArr);
            int i7 = iArr[0];
            int i8 = iArr[1];
            g99Var.V = i5 - i7;
            g99Var.W = i6 - i8;
            float M = am.M(16.0f);
            float sideButtonStartX = td2Var.getSideButtonStartX() + g99Var.V + M;
            float sideButtonStartY = td2Var.getSideButtonStartY() + g99Var.W + M;
            float f7 = sideButtonStartX - M;
            float f8 = sideButtonStartY - M;
            float f9 = sideButtonStartX + M;
            float f10 = sideButtonStartY + M;
            RectF rectF2 = g99Var.h;
            rectF2.set(f7, f8, f9, f10);
            float M2 = am.M(16.0f);
            if (rectF2.right + am.M(48.0f) + M2 > h99Var2.getMeasuredWidth()) {
                g99Var.G = Math.max(0.0f, (h99Var2.getMeasuredWidth() - M2) - rectF2.right);
            } else if (((rectF2.right + am.M(48.0f)) - g99Var.i()) - M2 < 0.0f) {
                g99Var.G = Math.max(0.0f, (M2 + g99Var.i()) - rectF2.right);
            } else {
                g99Var.G = am.M(48.0f);
            }
            g99Var.a0.start();
            g99Var.T = true;
        }
        im0 im0Var2 = g99Var.Q;
        float f11 = 53.0f;
        d99[] d99VarArr = g99Var.x;
        int i9 = 2;
        RectF rectF3 = g99Var.r;
        if (im0Var2 != null && !z) {
            im0Var2.setBounds((int) rectF3.left, (int) (rectF3.top - am.M(30.0f)), (int) rectF3.right, (int) rectF3.bottom);
            g99Var.Q.i = (int) ((1.0f - f99.c.getInterpolation(g99Var.I)) * 255.0f);
            g99Var.Q.draw(canvas);
            if (g99Var.S != -1) {
                float interpolation = 1.0f - f99.e.getInterpolation(g99Var.I);
                float interpolation2 = f99.d.getInterpolation(g99Var.I);
                float centerX = rectF3.centerX() + (am.M(53.0f) * (g99Var.S - 2));
                float centerY = rectF3.centerY();
                float f12 = g99Var.Y;
                float f13 = g99Var.Z;
                float f14 = (centerX + f12) / 2.0f;
                l31 l31Var = g99Var.X;
                float min = (l31Var == null || !l31Var.top) ? Math.min(centerY, f13) - am.M(15.0f) : Math.max(centerY, f13) + am.M(15.0f);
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
                float h3 = h((am.M(42.0f) / 2.0f) + am.M(2.0f), am.M(12.0f), interpolation2);
                final d99 d99Var2 = d99VarArr[g99Var.S];
                if (d99Var2.e == null) {
                    final byte b3 = 1;
                    im0 im0Var3 = new im0(new hm0() { // from class: c99
                        @Override // hm0
                        public final void m(Canvas canvas2, int i10) {
                            switch (b3) {
                                case 0:
                                    d99 d99Var3 = d99Var2;
                                    d99Var3.getClass();
                                    canvas2.save();
                                    canvas2.translate(-d99Var3.i, -d99Var3.j);
                                    float f16 = d99Var3.i;
                                    float f17 = d99Var3.j;
                                    float f18 = i10 / 255.0f;
                                    RectF rectF4 = am.P;
                                    float M3 = am.M(21.0f) / 2.0f;
                                    rectF4.set(f16, f17, d99Var3.h.getWidth() + f16 + (am.M(8.0f) << 1), am.M(21.0f) + f17);
                                    td2 td2Var2 = d99Var3.b;
                                    boolean k2 = td2Var2.k2();
                                    Paint paint = d99Var3.g;
                                    if (paint != null) {
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (255.0f * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, paint);
                                        paint.setAlpha(alpha);
                                    } else {
                                        Point point = am.q;
                                        td2Var2.y(0.0f, 0.0f, point.x, point.y);
                                        Paint e2 = td2Var2.e2("paintChatActionBackground");
                                        int alpha2 = e2.getAlpha();
                                        e2.setAlpha((int) ((k2 ? alpha2 : 229.5f) * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, e2);
                                        e2.setAlpha(alpha2);
                                    }
                                    if (k2 || paint != null) {
                                        int alpha3 = jwb.h2.getAlpha();
                                        jwb.h2.setAlpha((int) (alpha3 * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, jwb.h2);
                                        jwb.h2.setAlpha(alpha3);
                                    }
                                    canvas2.save();
                                    canvas2.translate(f16 + am.M(8.0f), ((am.M(21.0f) - d99Var3.h.getHeight()) / 2.0f) + f17);
                                    int alpha4 = d99Var3.h.getPaint().getAlpha();
                                    d99Var3.h.getPaint().setAlpha((int) (alpha4 * f18));
                                    d99Var3.h.draw(canvas2);
                                    d99Var3.h.getPaint().setAlpha(alpha4);
                                    canvas2.restore();
                                    canvas2.restore();
                                    break;
                                default:
                                    float M4 = am.M(21.0f);
                                    d99Var2.a(M4, M4, M4, i10 / 255.0f, canvas2);
                                    break;
                            }
                        }
                    });
                    d99Var2.e = im0Var3;
                    im0Var3.b(am.M(42.0f), am.M(42.0f), 4.0f, am.M(10.0f));
                }
                canvas.save();
                canvas.translate(h - h3, f15 - h3);
                canvas.scale(h3 / am.M(21.0f), h3 / am.M(21.0f));
                im0 im0Var4 = d99Var2.e;
                im0Var4.i = (int) (interpolation * 255.0f);
                im0Var4.draw(canvas);
                canvas.restore();
                return;
            }
            return;
        }
        float f16 = !z ? 1.0f - g99Var.I : i / 255.0f;
        float h4 = h(0.3f, 0.075f, f99.k.getInterpolation(g99Var.H));
        Matrix matrix = g99Var.d;
        matrix.reset();
        matrix.setScale(h4, h4);
        matrix.postTranslate(0.0f, rectF3.bottom);
        g99Var.f.setLocalMatrix(matrix);
        int interpolation3 = (int) (f99.j.getInterpolation(g99Var.H) * 255.0f * f16);
        Paint paint = g99Var.c;
        paint.setAlpha(interpolation3);
        RectF rectF4 = c0;
        rectF4.set(rectF3);
        float f17 = 8.0f;
        rectF4.inset(-am.M(8.0f), -am.M(8.0f));
        Rect rect = d0;
        rectF4.round(rect);
        Drawable drawable = g99Var.y;
        drawable.setAlpha((int) (f16 * 255.0f));
        drawable.setBounds(rect);
        drawable.draw(canvas);
        boolean z3 = g99Var.N;
        RectF rectF5 = g99Var.n;
        if (z3) {
            f = 16.0f;
        } else {
            f = 16.0f;
            float interpolation4 = (f99.f.getInterpolation(g99Var.H) - f99.g.getInterpolation(g99Var.H)) * (-40.0f);
            canvas.save();
            canvas.translate(rectF5.left, rectF5.top);
            canvas.rotate(interpolation4, am.M(16.0f), am.M(16.0f));
            canvas.translate(-td2Var.getSideButtonStartX(), -td2Var.getSideButtonStartY());
            td2Var.y1(canvas, true);
            canvas.restore();
        }
        if (!g99Var.R || g99Var.N) {
            float min2 = Math.min(rectF3.width(), rectF3.height()) / 2.0f;
            float min3 = Math.min(rectF5.width(), rectF5.height()) / 2.0f;
            canvas.drawRoundRect(rectF3, min2, min2, paint);
            if (!g99Var.N) {
                canvas.drawRoundRect(rectF5, min3, min3, paint);
            }
        } else {
            canvas.drawPath(g99Var.e, paint);
        }
        float interpolation5 = f99.t.getInterpolation(g99Var.H) * am.M(2.0f);
        float interpolation6 = ((f99.q.getInterpolation(g99Var.H) * am.M(44.0f)) / 2.0f) - interpolation5;
        float interpolation7 = ((f99.r.getInterpolation(g99Var.H) * am.M(44.0f)) / 2.0f) - interpolation5;
        float interpolation8 = ((f99.s.getInterpolation(g99Var.H) * am.M(44.0f)) / 2.0f) - interpolation5;
        int i10 = 0;
        while (i10 < i9) {
            int i11 = b2;
            while (i11 < d99VarArr.length) {
                if (!(i10 == 0 && i11 == g99Var.S) && (i10 != 1 || i11 == g99Var.S)) {
                    f2 = f17;
                    float length = i11 - ((d99VarArr.length / 2.0f) - 0.5f);
                    float f18 = i11 == i9 ? interpolation6 : (i11 == 1 || i11 == 3) ? interpolation7 : interpolation8;
                    float M3 = (am.M(f11) * length) + rectF3.centerX();
                    float centerY2 = rectF3.centerY();
                    d99 d99Var3 = d99VarArr[i11];
                    float M4 = am.M(f);
                    float measuredWidth = h99Var2.getMeasuredWidth() - am.M(f);
                    h99Var = h99Var2;
                    float f19 = rectF3.left;
                    f3 = interpolation8;
                    float f20 = rectF3.right;
                    if (i11 == g99Var.S && g99Var.P) {
                        f4 = M3;
                        i2 = i11;
                        d99Var = d99Var3;
                        f5 = measuredWidth;
                        i3 = 2;
                        rectF = rectF3;
                        f6 = f16;
                    } else {
                        d99Var3.getClass();
                        float M5 = (am.M(2.0f) * d99Var3.o) + f18;
                        i2 = i11;
                        d99Var = d99Var3;
                        f5 = measuredWidth;
                        i3 = 2;
                        rectF = rectF3;
                        f6 = f16;
                        f4 = M3;
                        d99Var.a(f4, centerY2, M5, f6, canvas);
                    }
                    float f21 = d99Var.o;
                    i4 = i2;
                    if (f21 <= 0.0f || d99Var.h == null) {
                        b = 0;
                    } else {
                        float f22 = (f21 * 0.15f) + 0.85f;
                        canvas.save();
                        canvas.scale(f22, f22, f4, centerY2);
                        float f23 = d99Var.o * f6;
                        float width = d99Var.h.getWidth() + (am.M(f2) << 1);
                        d99Var.i = d99.b(d99.b(f4, width, f19, f20), width, M4, f5) - (width / 2.0f);
                        d99Var.j = centerY2 - am.M(58.0f);
                        if (d99Var.f == null) {
                            g99 g99Var2 = d99Var.a;
                            if (!g99Var2.U) {
                                d99Var.g = g99Var2.M;
                                b = 0;
                                im0 im0Var5 = new im0(new hm0() { // from class: c99
                                    @Override // hm0
                                    public final void m(Canvas canvas2, int i102) {
                                        switch (b) {
                                            case 0:
                                                d99 d99Var32 = d99Var;
                                                d99Var32.getClass();
                                                canvas2.save();
                                                canvas2.translate(-d99Var32.i, -d99Var32.j);
                                                float f162 = d99Var32.i;
                                                float f172 = d99Var32.j;
                                                float f182 = i102 / 255.0f;
                                                RectF rectF42 = am.P;
                                                float M32 = am.M(21.0f) / 2.0f;
                                                rectF42.set(f162, f172, d99Var32.h.getWidth() + f162 + (am.M(8.0f) << 1), am.M(21.0f) + f172);
                                                td2 td2Var2 = d99Var32.b;
                                                boolean k2 = td2Var2.k2();
                                                Paint paint2 = d99Var32.g;
                                                if (paint2 != null) {
                                                    int alpha = paint2.getAlpha();
                                                    paint2.setAlpha((int) (255.0f * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, paint2);
                                                    paint2.setAlpha(alpha);
                                                } else {
                                                    Point point = am.q;
                                                    td2Var2.y(0.0f, 0.0f, point.x, point.y);
                                                    Paint e2 = td2Var2.e2("paintChatActionBackground");
                                                    int alpha2 = e2.getAlpha();
                                                    e2.setAlpha((int) ((k2 ? alpha2 : 229.5f) * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, e2);
                                                    e2.setAlpha(alpha2);
                                                }
                                                if (k2 || paint2 != null) {
                                                    int alpha3 = jwb.h2.getAlpha();
                                                    jwb.h2.setAlpha((int) (alpha3 * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, jwb.h2);
                                                    jwb.h2.setAlpha(alpha3);
                                                }
                                                canvas2.save();
                                                canvas2.translate(f162 + am.M(8.0f), ((am.M(21.0f) - d99Var32.h.getHeight()) / 2.0f) + f172);
                                                int alpha4 = d99Var32.h.getPaint().getAlpha();
                                                d99Var32.h.getPaint().setAlpha((int) (alpha4 * f182));
                                                d99Var32.h.draw(canvas2);
                                                d99Var32.h.getPaint().setAlpha(alpha4);
                                                canvas2.restore();
                                                canvas2.restore();
                                                break;
                                            default:
                                                float M42 = am.M(21.0f);
                                                d99Var.a(M42, M42, M42, i102 / 255.0f, canvas2);
                                                break;
                                        }
                                    }
                                });
                                d99Var.f = im0Var5;
                                im0Var5.b((int) width, am.M(21.0f), 3.0f, am.M(4.0f));
                                im0Var = d99Var.f;
                                if (im0Var != null) {
                                    float f24 = d99Var.i;
                                    float f25 = d99Var.j;
                                    im0Var.setBounds((int) f24, (int) f25, (int) (f24 + width), (int) (f25 + am.M(21.0f)));
                                    im0 im0Var6 = d99Var.f;
                                    im0Var6.i = (int) (f23 * 255.0f);
                                    im0Var6.draw(canvas);
                                }
                                canvas.restore();
                            }
                        }
                        b = 0;
                        im0Var = d99Var.f;
                        if (im0Var != null) {
                        }
                        canvas.restore();
                    }
                } else {
                    i4 = i11;
                    i3 = i9;
                    rectF = rectF3;
                    h99Var = h99Var2;
                    f3 = interpolation8;
                    b = b2;
                    f2 = f17;
                    f6 = f16;
                }
                i11 = i4 + 1;
                g99Var = this;
                f17 = f2;
                f16 = f6;
                b2 = b;
                rectF3 = rectF;
                i9 = i3;
                h99Var2 = h99Var;
                interpolation8 = f3;
                f11 = 53.0f;
            }
            i10++;
            g99Var = this;
            rectF3 = rectF3;
            h99Var2 = h99Var2;
            f11 = 53.0f;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    public final int i() {
        return am.M((53 * this.x.length) + 7);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ObjectAnimator objectAnimator = this.a0;
        iz8 iz8Var = this.b;
        if (animator == objectAnimator) {
            this.E.setHideSideButtonByQuickShare(false);
            this.N = true;
            invalidateSelf();
            if (this.O) {
                iz8Var.run();
                return;
            }
            return;
        }
        if (animator == this.b0) {
            this.O = true;
            invalidateSelf();
            l31 l31Var = this.X;
            if (l31Var != null) {
                l31Var.a.setVisibility(0);
            }
            if (this.N) {
                iz8Var.run();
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
