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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class q39 extends Drawable implements Animator.AnimatorListener {
    public static final RectF c0 = new RectF();
    public static final Rect d0 = new Rect();
    public static final int[] e0 = new int[2];
    public static final pm f0 = new pm("openFactor", (byte) 11);
    public static final pm g0 = new pm("openFactor", (byte) 12);
    public final ec2 E;
    public final y57 F;
    public float G;
    public Bitmap J;
    public BitmapShader K;
    public Paint M;
    public al0 Q;
    public boolean T;
    public boolean U;
    public int V;
    public int W;
    public d21 X;
    public float Y;
    public float Z;
    public final r39 a;
    public final v19 b;
    public final LinearGradient f;
    public final n39[] x;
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

    public q39(r39 r39Var, ec2 ec2Var, ArrayList arrayList, v19 v19Var) {
        this.b = v19Var;
        this.a = r39Var;
        this.E = ec2Var;
        this.F = ec2Var.getMessageObject();
        this.x = new n39[Math.min(5, arrayList.size())];
        int i = 0;
        while (true) {
            n39[] n39VarArr = this.x;
            if (i >= n39VarArr.length) {
                this.c.setStyle(Paint.Style.FILL);
                Drawable mutate = r39Var.getContext().getDrawable(R.drawable.reactions_bubble_shadow).mutate();
                this.y = mutate;
                ec2Var.setHideSideButtonByQuickShare(true);
                r39Var.performHapticFeedback(3, 1);
                int v0 = pqb.v0(pqb.G8, this.E.getResourcesProvider());
                mutate.setColorFilter(new PorterDuffColorFilter(pqb.w0(null, pqb.Ke, false), PorterDuff.Mode.MULTIPLY));
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(100.0f), new int[]{v0, 16777215 & v0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.f = linearGradient;
                this.c.setShader(linearGradient);
                ObjectAnimator objectAnimator = this.a0;
                LinearInterpolator linearInterpolator = p39.b;
                objectAnimator.setInterpolator(linearInterpolator);
                this.a0.addListener(this);
                this.b0.setInterpolator(linearInterpolator);
                this.b0.addListener(this);
                gl.k2(new sj7(this, (byte) 26), 15.0f);
                return;
            }
            n39VarArr[i] = new n39(this, ((Long) arrayList.get(i)).longValue());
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
        float d = uv6.d(f9, f7, sqrt, f);
        float d2 = uv6.d(f9, f8, sqrt, f2);
        float f10 = (f8 * sqrt2) / sqrt;
        float f11 = d + f10;
        float f12 = (sqrt2 * f7) / sqrt;
        float f13 = d2 - f12;
        float f14 = d - f10;
        float f15 = d2 + f12;
        return (f11 == f14 || f11 >= f14) ? f13 > f15 ? new PointF(f11, f13) : new PointF(f14, f15) : z ? new PointF(f11, f13) : new PointF(f14, f15);
    }

    public static float h(float f, float f2, float f3) {
        return me4.A(f2, f, f3, f);
    }

    public static o39 j(Interpolator interpolator, int i, int i2, int i3, boolean z) {
        float f = i3;
        return new o39(z, i / f, i2 / f, interpolator);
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
        float interpolation = 1.0f - p39.p.getInterpolation(this.H);
        float interpolation2 = (p39.h.getInterpolation(this.H) - p39.i.getInterpolation(this.H)) * gl.M(13.0f);
        RectF rectF = this.n;
        RectF rectF2 = this.h;
        rectF.set(rectF2);
        rectF.offset(0.0f, -interpolation2);
        float h = h(rectF.height(), (gl.M(2.0f) * interpolation) + gl.M(wze.a), p39.l.getInterpolation(this.H)) / 2.0f;
        o39 o39Var = p39.m;
        float h2 = h(rectF.width(), (gl.M(10.0f) * interpolation) + i(), o39Var.getInterpolation(this.H));
        float f = h * 2.0f;
        float max = Math.max(h2, f);
        float interpolation3 = (o39Var.getInterpolation(this.H) * Math.min(gl.M(-12.0f) + this.G, (max - Math.max(rectF.width(), f)) / 2.0f)) + rectF2.centerX() + h;
        float interpolation4 = ((rectF2.bottom - h) - 1.0f) - (p39.n.getInterpolation(this.H) * ((gl.M(6.0f) * interpolation) + gl.M(38.0f)));
        RectF rectF3 = this.r;
        rectF3.left = interpolation3 - max;
        rectF3.top = interpolation4 - h;
        rectF3.right = interpolation3;
        rectF3.bottom = interpolation4 + h;
        if (!this.R || this.N) {
            return;
        }
        float h3 = h(gl.M(5.0f), gl.M(3.0f), p39.o.getInterpolation(this.H));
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
            al0 al0Var = new al0(new t08((Object) this, (byte) 25));
            this.Q = al0Var;
            RectF rectF = this.r;
            al0Var.b((int) rectF.width(), (int) (rectF.height() + gl.M(30.0f)), 4.0f, gl.M(10.0f));
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        f(canvas, false, ep7.d4);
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
        al0 al0Var = this.Q;
        if (al0Var != null) {
            al0Var.a();
        }
        for (n39 n39Var : this.x) {
            al0 al0Var2 = n39Var.f;
            if (al0Var2 != null) {
                al0Var2.a();
            }
            al0 al0Var3 = n39Var.e;
            if (al0Var3 != null) {
                al0Var3.a();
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
        r39 r39Var;
        float f3;
        float f4;
        int i2;
        final n39 n39Var;
        float f5;
        int i3;
        RectF rectF;
        float f6;
        int i4;
        final byte b;
        al0 al0Var;
        q39 q39Var = this;
        boolean z2 = q39Var.T;
        r39 r39Var2 = q39Var.a;
        byte b2 = 0;
        ec2 ec2Var = q39Var.E;
        if (!z2) {
            int[] iArr = e0;
            ec2Var.getLocationInWindow(iArr);
            int i5 = iArr[0];
            int i6 = iArr[1];
            r39Var2.getLocationInWindow(iArr);
            int i7 = iArr[0];
            int i8 = iArr[1];
            q39Var.V = i5 - i7;
            q39Var.W = i6 - i8;
            float M = gl.M(16.0f);
            float sideButtonStartX = ec2Var.getSideButtonStartX() + q39Var.V + M;
            float sideButtonStartY = ec2Var.getSideButtonStartY() + q39Var.W + M;
            float f7 = sideButtonStartX - M;
            float f8 = sideButtonStartY - M;
            float f9 = sideButtonStartX + M;
            float f10 = sideButtonStartY + M;
            RectF rectF2 = q39Var.h;
            rectF2.set(f7, f8, f9, f10);
            float M2 = gl.M(16.0f);
            if (rectF2.right + gl.M(48.0f) + M2 > r39Var2.getMeasuredWidth()) {
                q39Var.G = Math.max(0.0f, (r39Var2.getMeasuredWidth() - M2) - rectF2.right);
            } else if (((rectF2.right + gl.M(48.0f)) - q39Var.i()) - M2 < 0.0f) {
                q39Var.G = Math.max(0.0f, (M2 + q39Var.i()) - rectF2.right);
            } else {
                q39Var.G = gl.M(48.0f);
            }
            q39Var.a0.start();
            q39Var.T = true;
        }
        al0 al0Var2 = q39Var.Q;
        float f11 = 53.0f;
        n39[] n39VarArr = q39Var.x;
        int i9 = 2;
        RectF rectF3 = q39Var.r;
        if (al0Var2 != null && !z) {
            al0Var2.setBounds((int) rectF3.left, (int) (rectF3.top - gl.M(30.0f)), (int) rectF3.right, (int) rectF3.bottom);
            q39Var.Q.i = (int) ((1.0f - p39.c.getInterpolation(q39Var.I)) * 255.0f);
            q39Var.Q.draw(canvas);
            if (q39Var.S != -1) {
                float interpolation = 1.0f - p39.e.getInterpolation(q39Var.I);
                float interpolation2 = p39.d.getInterpolation(q39Var.I);
                float centerX = rectF3.centerX() + (gl.M(53.0f) * (q39Var.S - 2));
                float centerY = rectF3.centerY();
                float f12 = q39Var.Y;
                float f13 = q39Var.Z;
                float f14 = (centerX + f12) / 2.0f;
                d21 d21Var = q39Var.X;
                float min = (d21Var == null || !d21Var.top) ? Math.min(centerY, f13) - gl.M(15.0f) : Math.max(centerY, f13) + gl.M(15.0f);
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
                float h3 = h((gl.M(42.0f) / 2.0f) + gl.M(2.0f), gl.M(12.0f), interpolation2);
                final n39 n39Var2 = n39VarArr[q39Var.S];
                if (n39Var2.e == null) {
                    final byte b3 = 1;
                    al0 al0Var3 = new al0(new zk0() { // from class: m39
                        @Override // zk0
                        public final void o(Canvas canvas2, int i10) {
                            switch (b3) {
                                case 0:
                                    n39 n39Var3 = n39Var2;
                                    n39Var3.getClass();
                                    canvas2.save();
                                    canvas2.translate(-n39Var3.i, -n39Var3.j);
                                    float f16 = n39Var3.i;
                                    float f17 = n39Var3.j;
                                    float f18 = i10 / 255.0f;
                                    RectF rectF4 = gl.P;
                                    float M3 = gl.M(21.0f) / 2.0f;
                                    rectF4.set(f16, f17, n39Var3.h.getWidth() + f16 + (gl.M(8.0f) << 1), gl.M(21.0f) + f17);
                                    ec2 ec2Var2 = n39Var3.b;
                                    boolean i22 = ec2Var2.i2();
                                    Paint paint = n39Var3.g;
                                    if (paint != null) {
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (255.0f * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, paint);
                                        paint.setAlpha(alpha);
                                    } else {
                                        Point point = gl.q;
                                        ec2Var2.D(0.0f, 0.0f, point.x, point.y);
                                        Paint c2 = ec2Var2.c2("paintChatActionBackground");
                                        int alpha2 = c2.getAlpha();
                                        c2.setAlpha((int) ((i22 ? alpha2 : 229.5f) * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, c2);
                                        c2.setAlpha(alpha2);
                                    }
                                    if (i22 || paint != null) {
                                        int alpha3 = pqb.h2.getAlpha();
                                        pqb.h2.setAlpha((int) (alpha3 * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, pqb.h2);
                                        pqb.h2.setAlpha(alpha3);
                                    }
                                    canvas2.save();
                                    canvas2.translate(f16 + gl.M(8.0f), ((gl.M(21.0f) - n39Var3.h.getHeight()) / 2.0f) + f17);
                                    int alpha4 = n39Var3.h.getPaint().getAlpha();
                                    n39Var3.h.getPaint().setAlpha((int) (alpha4 * f18));
                                    n39Var3.h.draw(canvas2);
                                    n39Var3.h.getPaint().setAlpha(alpha4);
                                    canvas2.restore();
                                    canvas2.restore();
                                    break;
                                default:
                                    float M4 = gl.M(21.0f);
                                    n39Var2.a(M4, M4, M4, i10 / 255.0f, canvas2);
                                    break;
                            }
                        }
                    });
                    n39Var2.e = al0Var3;
                    al0Var3.b(gl.M(42.0f), gl.M(42.0f), 4.0f, gl.M(10.0f));
                }
                canvas.save();
                canvas.translate(h - h3, f15 - h3);
                canvas.scale(h3 / gl.M(21.0f), h3 / gl.M(21.0f));
                al0 al0Var4 = n39Var2.e;
                al0Var4.i = (int) (interpolation * 255.0f);
                al0Var4.draw(canvas);
                canvas.restore();
                return;
            }
            return;
        }
        float f16 = !z ? 1.0f - q39Var.I : i / 255.0f;
        float h4 = h(0.3f, 0.075f, p39.k.getInterpolation(q39Var.H));
        Matrix matrix = q39Var.d;
        matrix.reset();
        matrix.setScale(h4, h4);
        matrix.postTranslate(0.0f, rectF3.bottom);
        q39Var.f.setLocalMatrix(matrix);
        int interpolation3 = (int) (p39.j.getInterpolation(q39Var.H) * 255.0f * f16);
        Paint paint = q39Var.c;
        paint.setAlpha(interpolation3);
        RectF rectF4 = c0;
        rectF4.set(rectF3);
        float f17 = 8.0f;
        rectF4.inset(-gl.M(8.0f), -gl.M(8.0f));
        Rect rect = d0;
        rectF4.round(rect);
        Drawable drawable = q39Var.y;
        drawable.setAlpha((int) (f16 * 255.0f));
        drawable.setBounds(rect);
        drawable.draw(canvas);
        boolean z3 = q39Var.N;
        RectF rectF5 = q39Var.n;
        if (z3) {
            f = 16.0f;
        } else {
            f = 16.0f;
            float interpolation4 = (p39.f.getInterpolation(q39Var.H) - p39.g.getInterpolation(q39Var.H)) * (-40.0f);
            canvas.save();
            canvas.translate(rectF5.left, rectF5.top);
            canvas.rotate(interpolation4, gl.M(16.0f), gl.M(16.0f));
            canvas.translate(-ec2Var.getSideButtonStartX(), -ec2Var.getSideButtonStartY());
            ec2Var.x1(canvas, true);
            canvas.restore();
        }
        if (!q39Var.R || q39Var.N) {
            float min2 = Math.min(rectF3.width(), rectF3.height()) / 2.0f;
            float min3 = Math.min(rectF5.width(), rectF5.height()) / 2.0f;
            canvas.drawRoundRect(rectF3, min2, min2, paint);
            if (!q39Var.N) {
                canvas.drawRoundRect(rectF5, min3, min3, paint);
            }
        } else {
            canvas.drawPath(q39Var.e, paint);
        }
        float interpolation5 = p39.t.getInterpolation(q39Var.H) * gl.M(2.0f);
        float interpolation6 = ((p39.q.getInterpolation(q39Var.H) * gl.M(44.0f)) / 2.0f) - interpolation5;
        float interpolation7 = ((p39.r.getInterpolation(q39Var.H) * gl.M(44.0f)) / 2.0f) - interpolation5;
        float interpolation8 = ((p39.s.getInterpolation(q39Var.H) * gl.M(44.0f)) / 2.0f) - interpolation5;
        int i10 = 0;
        while (i10 < i9) {
            int i11 = b2;
            while (i11 < n39VarArr.length) {
                if (!(i10 == 0 && i11 == q39Var.S) && (i10 != 1 || i11 == q39Var.S)) {
                    f2 = f17;
                    float length = i11 - ((n39VarArr.length / 2.0f) - 0.5f);
                    float f18 = i11 == i9 ? interpolation6 : (i11 == 1 || i11 == 3) ? interpolation7 : interpolation8;
                    float M3 = (gl.M(f11) * length) + rectF3.centerX();
                    float centerY2 = rectF3.centerY();
                    n39 n39Var3 = n39VarArr[i11];
                    float M4 = gl.M(f);
                    float measuredWidth = r39Var2.getMeasuredWidth() - gl.M(f);
                    r39Var = r39Var2;
                    float f19 = rectF3.left;
                    f3 = interpolation8;
                    float f20 = rectF3.right;
                    if (i11 == q39Var.S && q39Var.P) {
                        f4 = M3;
                        i2 = i11;
                        n39Var = n39Var3;
                        f5 = measuredWidth;
                        i3 = 2;
                        rectF = rectF3;
                        f6 = f16;
                    } else {
                        n39Var3.getClass();
                        float M5 = (gl.M(2.0f) * n39Var3.o) + f18;
                        i2 = i11;
                        n39Var = n39Var3;
                        f5 = measuredWidth;
                        i3 = 2;
                        rectF = rectF3;
                        f6 = f16;
                        f4 = M3;
                        n39Var.a(f4, centerY2, M5, f6, canvas);
                    }
                    float f21 = n39Var.o;
                    i4 = i2;
                    if (f21 <= 0.0f || n39Var.h == null) {
                        b = 0;
                    } else {
                        float f22 = (f21 * 0.15f) + 0.85f;
                        canvas.save();
                        canvas.scale(f22, f22, f4, centerY2);
                        float f23 = n39Var.o * f6;
                        float width = n39Var.h.getWidth() + (gl.M(f2) << 1);
                        n39Var.i = n39.b(n39.b(f4, width, f19, f20), width, M4, f5) - (width / 2.0f);
                        n39Var.j = centerY2 - gl.M(58.0f);
                        if (n39Var.f == null) {
                            q39 q39Var2 = n39Var.a;
                            if (!q39Var2.U) {
                                n39Var.g = q39Var2.M;
                                b = 0;
                                al0 al0Var5 = new al0(new zk0() { // from class: m39
                                    @Override // zk0
                                    public final void o(Canvas canvas2, int i102) {
                                        switch (b) {
                                            case 0:
                                                n39 n39Var32 = n39Var;
                                                n39Var32.getClass();
                                                canvas2.save();
                                                canvas2.translate(-n39Var32.i, -n39Var32.j);
                                                float f162 = n39Var32.i;
                                                float f172 = n39Var32.j;
                                                float f182 = i102 / 255.0f;
                                                RectF rectF42 = gl.P;
                                                float M32 = gl.M(21.0f) / 2.0f;
                                                rectF42.set(f162, f172, n39Var32.h.getWidth() + f162 + (gl.M(8.0f) << 1), gl.M(21.0f) + f172);
                                                ec2 ec2Var2 = n39Var32.b;
                                                boolean i22 = ec2Var2.i2();
                                                Paint paint2 = n39Var32.g;
                                                if (paint2 != null) {
                                                    int alpha = paint2.getAlpha();
                                                    paint2.setAlpha((int) (255.0f * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, paint2);
                                                    paint2.setAlpha(alpha);
                                                } else {
                                                    Point point = gl.q;
                                                    ec2Var2.D(0.0f, 0.0f, point.x, point.y);
                                                    Paint c2 = ec2Var2.c2("paintChatActionBackground");
                                                    int alpha2 = c2.getAlpha();
                                                    c2.setAlpha((int) ((i22 ? alpha2 : 229.5f) * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, c2);
                                                    c2.setAlpha(alpha2);
                                                }
                                                if (i22 || paint2 != null) {
                                                    int alpha3 = pqb.h2.getAlpha();
                                                    pqb.h2.setAlpha((int) (alpha3 * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, pqb.h2);
                                                    pqb.h2.setAlpha(alpha3);
                                                }
                                                canvas2.save();
                                                canvas2.translate(f162 + gl.M(8.0f), ((gl.M(21.0f) - n39Var32.h.getHeight()) / 2.0f) + f172);
                                                int alpha4 = n39Var32.h.getPaint().getAlpha();
                                                n39Var32.h.getPaint().setAlpha((int) (alpha4 * f182));
                                                n39Var32.h.draw(canvas2);
                                                n39Var32.h.getPaint().setAlpha(alpha4);
                                                canvas2.restore();
                                                canvas2.restore();
                                                break;
                                            default:
                                                float M42 = gl.M(21.0f);
                                                n39Var.a(M42, M42, M42, i102 / 255.0f, canvas2);
                                                break;
                                        }
                                    }
                                });
                                n39Var.f = al0Var5;
                                al0Var5.b((int) width, gl.M(21.0f), 3.0f, gl.M(4.0f));
                                al0Var = n39Var.f;
                                if (al0Var != null) {
                                    float f24 = n39Var.i;
                                    float f25 = n39Var.j;
                                    al0Var.setBounds((int) f24, (int) f25, (int) (f24 + width), (int) (f25 + gl.M(21.0f)));
                                    al0 al0Var6 = n39Var.f;
                                    al0Var6.i = (int) (f23 * 255.0f);
                                    al0Var6.draw(canvas);
                                }
                                canvas.restore();
                            }
                        }
                        b = 0;
                        al0Var = n39Var.f;
                        if (al0Var != null) {
                        }
                        canvas.restore();
                    }
                } else {
                    i4 = i11;
                    i3 = i9;
                    rectF = rectF3;
                    r39Var = r39Var2;
                    f3 = interpolation8;
                    b = b2;
                    f2 = f17;
                    f6 = f16;
                }
                i11 = i4 + 1;
                q39Var = this;
                f17 = f2;
                f16 = f6;
                b2 = b;
                rectF3 = rectF;
                i9 = i3;
                r39Var2 = r39Var;
                interpolation8 = f3;
                f11 = 53.0f;
            }
            i10++;
            q39Var = this;
            rectF3 = rectF3;
            r39Var2 = r39Var2;
            f11 = 53.0f;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    public final int i() {
        return gl.M((53 * this.x.length) + 7);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ObjectAnimator objectAnimator = this.a0;
        v19 v19Var = this.b;
        if (animator == objectAnimator) {
            this.E.setHideSideButtonByQuickShare(false);
            this.N = true;
            invalidateSelf();
            if (this.O) {
                v19Var.run();
                return;
            }
            return;
        }
        if (animator == this.b0) {
            this.O = true;
            invalidateSelf();
            d21 d21Var = this.X;
            if (d21Var != null) {
                d21Var.a.setVisibility(0);
            }
            if (this.N) {
                v19Var.run();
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
