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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ha9 extends Drawable implements Animator.AnimatorListener {
    public static final RectF c0 = new RectF();
    public static final Rect d0 = new Rect();
    public static final int[] e0 = new int[2];
    public static final pn f0 = new pn("openFactor", (byte) 12);
    public static final pn g0 = new pn("openFactor", (byte) 13);
    public final yd2 E;
    public final xa7 F;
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
    public final ia9 a;
    public final j09 b;
    public final LinearGradient f;
    public final ea9[] x;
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

    public ha9(ia9 ia9Var, yd2 yd2Var, ArrayList arrayList, j09 j09Var) {
        this.b = j09Var;
        this.a = ia9Var;
        this.E = yd2Var;
        this.F = yd2Var.getMessageObject();
        this.x = new ea9[Math.min(5, arrayList.size())];
        int i = 0;
        while (true) {
            ea9[] ea9VarArr = this.x;
            if (i >= ea9VarArr.length) {
                this.c.setStyle(Paint.Style.FILL);
                Drawable mutate = ia9Var.getContext().getDrawable(R.drawable.reactions_bubble_shadow).mutate();
                this.y = mutate;
                yd2Var.setHideSideButtonByQuickShare(true);
                ia9Var.performHapticFeedback(3, 1);
                int u0 = vxb.u0(vxb.A8, this.E.getResourcesProvider());
                mutate.setColorFilter(new PorterDuffColorFilter(vxb.v0(null, vxb.Ee, false), PorterDuff.Mode.MULTIPLY));
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(100.0f), new int[]{u0, 16777215 & u0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.f = linearGradient;
                this.c.setShader(linearGradient);
                ObjectAnimator objectAnimator = this.a0;
                LinearInterpolator linearInterpolator = ga9.b;
                objectAnimator.setInterpolator(linearInterpolator);
                this.a0.addListener(this);
                this.b0.setInterpolator(linearInterpolator);
                this.b0.addListener(this);
                bm.m2(new lc7(this, (byte) 26), 15.0f);
                return;
            }
            ea9VarArr[i] = new ea9(this, ((Long) arrayList.get(i)).longValue());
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
        float A = go4.A(f9, f7, sqrt, f);
        float A2 = go4.A(f9, f8, sqrt, f2);
        float f10 = (f8 * sqrt2) / sqrt;
        float f11 = A + f10;
        float f12 = (sqrt2 * f7) / sqrt;
        float f13 = A2 - f12;
        float f14 = A - f10;
        float f15 = A2 + f12;
        return (f11 == f14 || f11 >= f14) ? f13 > f15 ? new PointF(f11, f13) : new PointF(f14, f15) : z ? new PointF(f11, f13) : new PointF(f14, f15);
    }

    public static float h(float f, float f2, float f3) {
        return go4.z(f2, f, f3, f);
    }

    public static fa9 j(Interpolator interpolator, int i, int i2, int i3, boolean z) {
        float f = i3;
        return new fa9(z, i / f, i2 / f, interpolator);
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
        float interpolation = 1.0f - ga9.p.getInterpolation(this.H);
        float interpolation2 = (ga9.h.getInterpolation(this.H) - ga9.i.getInterpolation(this.H)) * bm.M(13.0f);
        RectF rectF = this.n;
        RectF rectF2 = this.h;
        rectF.set(rectF2);
        rectF.offset(0.0f, -interpolation2);
        float h = h(rectF.height(), (bm.M(2.0f) * interpolation) + bm.M(x7f.a), ga9.l.getInterpolation(this.H)) / 2.0f;
        fa9 fa9Var = ga9.m;
        float h2 = h(rectF.width(), (bm.M(10.0f) * interpolation) + i(), fa9Var.getInterpolation(this.H));
        float f = h * 2.0f;
        float max = Math.max(h2, f);
        float interpolation3 = (fa9Var.getInterpolation(this.H) * Math.min(bm.M(-12.0f) + this.G, (max - Math.max(rectF.width(), f)) / 2.0f)) + rectF2.centerX() + h;
        float interpolation4 = ((rectF2.bottom - h) - 1.0f) - (ga9.n.getInterpolation(this.H) * ((bm.M(6.0f) * interpolation) + bm.M(38.0f)));
        RectF rectF3 = this.r;
        rectF3.left = interpolation3 - max;
        rectF3.top = interpolation4 - h;
        rectF3.right = interpolation3;
        rectF3.bottom = interpolation4 + h;
        if (!this.R || this.N) {
            return;
        }
        float h3 = h(bm.M(5.0f), bm.M(3.0f), ga9.o.getInterpolation(this.H));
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
            im0 im0Var = new im0(new u78((Object) this, (byte) 24));
            this.Q = im0Var;
            RectF rectF = this.r;
            im0Var.b((int) rectF.width(), (int) (rectF.height() + bm.M(30.0f)), 4.0f, bm.M(10.0f));
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        f(canvas, false, ov7.d4);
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
        for (ea9 ea9Var : this.x) {
            im0 im0Var2 = ea9Var.f;
            if (im0Var2 != null) {
                im0Var2.a();
            }
            im0 im0Var3 = ea9Var.e;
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
        ia9 ia9Var;
        float f3;
        float f4;
        int i2;
        final ea9 ea9Var;
        float f5;
        int i3;
        RectF rectF;
        float f6;
        int i4;
        final byte b;
        im0 im0Var;
        ha9 ha9Var = this;
        boolean z2 = ha9Var.T;
        ia9 ia9Var2 = ha9Var.a;
        byte b2 = 0;
        yd2 yd2Var = ha9Var.E;
        if (!z2) {
            int[] iArr = e0;
            yd2Var.getLocationInWindow(iArr);
            int i5 = iArr[0];
            int i6 = iArr[1];
            ia9Var2.getLocationInWindow(iArr);
            int i7 = iArr[0];
            int i8 = iArr[1];
            ha9Var.V = i5 - i7;
            ha9Var.W = i6 - i8;
            float M = bm.M(16.0f);
            float sideButtonStartX = yd2Var.getSideButtonStartX() + ha9Var.V + M;
            float sideButtonStartY = yd2Var.getSideButtonStartY() + ha9Var.W + M;
            float f7 = sideButtonStartX - M;
            float f8 = sideButtonStartY - M;
            float f9 = sideButtonStartX + M;
            float f10 = sideButtonStartY + M;
            RectF rectF2 = ha9Var.h;
            rectF2.set(f7, f8, f9, f10);
            float M2 = bm.M(16.0f);
            if (rectF2.right + bm.M(48.0f) + M2 > ia9Var2.getMeasuredWidth()) {
                ha9Var.G = Math.max(0.0f, (ia9Var2.getMeasuredWidth() - M2) - rectF2.right);
            } else if (((rectF2.right + bm.M(48.0f)) - ha9Var.i()) - M2 < 0.0f) {
                ha9Var.G = Math.max(0.0f, (M2 + ha9Var.i()) - rectF2.right);
            } else {
                ha9Var.G = bm.M(48.0f);
            }
            ha9Var.a0.start();
            ha9Var.T = true;
        }
        im0 im0Var2 = ha9Var.Q;
        float f11 = 53.0f;
        ea9[] ea9VarArr = ha9Var.x;
        int i9 = 2;
        RectF rectF3 = ha9Var.r;
        if (im0Var2 != null && !z) {
            im0Var2.setBounds((int) rectF3.left, (int) (rectF3.top - bm.M(30.0f)), (int) rectF3.right, (int) rectF3.bottom);
            ha9Var.Q.i = (int) ((1.0f - ga9.c.getInterpolation(ha9Var.I)) * 255.0f);
            ha9Var.Q.draw(canvas);
            if (ha9Var.S != -1) {
                float interpolation = 1.0f - ga9.e.getInterpolation(ha9Var.I);
                float interpolation2 = ga9.d.getInterpolation(ha9Var.I);
                float centerX = rectF3.centerX() + (bm.M(53.0f) * (ha9Var.S - 2));
                float centerY = rectF3.centerY();
                float f12 = ha9Var.Y;
                float f13 = ha9Var.Z;
                float f14 = (centerX + f12) / 2.0f;
                l31 l31Var = ha9Var.X;
                float min = (l31Var == null || !l31Var.top) ? Math.min(centerY, f13) - bm.M(15.0f) : Math.max(centerY, f13) + bm.M(15.0f);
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
                float h3 = h((bm.M(42.0f) / 2.0f) + bm.M(2.0f), bm.M(12.0f), interpolation2);
                final ea9 ea9Var2 = ea9VarArr[ha9Var.S];
                if (ea9Var2.e == null) {
                    final byte b3 = 1;
                    im0 im0Var3 = new im0(new hm0() { // from class: da9
                        @Override // hm0
                        public final void n(Canvas canvas2, int i10) {
                            switch (b3) {
                                case 0:
                                    ea9 ea9Var3 = ea9Var2;
                                    ea9Var3.getClass();
                                    canvas2.save();
                                    canvas2.translate(-ea9Var3.i, -ea9Var3.j);
                                    float f16 = ea9Var3.i;
                                    float f17 = ea9Var3.j;
                                    float f18 = i10 / 255.0f;
                                    RectF rectF4 = bm.P;
                                    float M3 = bm.M(21.0f) / 2.0f;
                                    rectF4.set(f16, f17, ea9Var3.h.getWidth() + f16 + (bm.M(8.0f) << 1), bm.M(21.0f) + f17);
                                    yd2 yd2Var2 = ea9Var3.b;
                                    boolean i22 = yd2Var2.i2();
                                    Paint paint = ea9Var3.g;
                                    if (paint != null) {
                                        int alpha = paint.getAlpha();
                                        paint.setAlpha((int) (255.0f * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, paint);
                                        paint.setAlpha(alpha);
                                    } else {
                                        Point point = bm.q;
                                        yd2Var2.E3(0.0f, 0.0f, point.x, point.y);
                                        Paint Z1 = yd2Var2.Z1(1.0f, 1);
                                        int alpha2 = Z1.getAlpha();
                                        Z1.setAlpha((int) ((i22 ? alpha2 : 229.5f) * f18));
                                        canvas2.drawRoundRect(rectF4, M3, M3, Z1);
                                        Z1.setAlpha(alpha2);
                                    }
                                    canvas2.save();
                                    canvas2.translate(f16 + bm.M(8.0f), ((bm.M(21.0f) - ea9Var3.h.getHeight()) / 2.0f) + f17);
                                    int alpha3 = ea9Var3.h.getPaint().getAlpha();
                                    ea9Var3.h.getPaint().setAlpha((int) (alpha3 * f18));
                                    ea9Var3.h.draw(canvas2);
                                    ea9Var3.h.getPaint().setAlpha(alpha3);
                                    canvas2.restore();
                                    canvas2.restore();
                                    break;
                                default:
                                    float M4 = bm.M(21.0f);
                                    ea9Var2.a(M4, M4, M4, i10 / 255.0f, canvas2);
                                    break;
                            }
                        }
                    });
                    ea9Var2.e = im0Var3;
                    im0Var3.b(bm.M(42.0f), bm.M(42.0f), 4.0f, bm.M(10.0f));
                }
                canvas.save();
                canvas.translate(h - h3, f15 - h3);
                canvas.scale(h3 / bm.M(21.0f), h3 / bm.M(21.0f));
                im0 im0Var4 = ea9Var2.e;
                im0Var4.i = (int) (interpolation * 255.0f);
                im0Var4.draw(canvas);
                canvas.restore();
                return;
            }
            return;
        }
        float f16 = !z ? 1.0f - ha9Var.I : i / 255.0f;
        float h4 = h(0.3f, 0.075f, ga9.k.getInterpolation(ha9Var.H));
        Matrix matrix = ha9Var.d;
        matrix.reset();
        matrix.setScale(h4, h4);
        matrix.postTranslate(0.0f, rectF3.bottom);
        ha9Var.f.setLocalMatrix(matrix);
        int interpolation3 = (int) (ga9.j.getInterpolation(ha9Var.H) * 255.0f * f16);
        Paint paint = ha9Var.c;
        paint.setAlpha(interpolation3);
        RectF rectF4 = c0;
        rectF4.set(rectF3);
        float f17 = 8.0f;
        rectF4.inset(-bm.M(8.0f), -bm.M(8.0f));
        Rect rect = d0;
        rectF4.round(rect);
        Drawable drawable = ha9Var.y;
        drawable.setAlpha((int) (f16 * 255.0f));
        drawable.setBounds(rect);
        drawable.draw(canvas);
        boolean z3 = ha9Var.N;
        RectF rectF5 = ha9Var.n;
        if (z3) {
            f = 16.0f;
        } else {
            f = 16.0f;
            float interpolation4 = (ga9.f.getInterpolation(ha9Var.H) - ga9.g.getInterpolation(ha9Var.H)) * (-40.0f);
            canvas.save();
            canvas.translate(rectF5.left, rectF5.top);
            canvas.rotate(interpolation4, bm.M(16.0f), bm.M(16.0f));
            canvas.translate(-yd2Var.getSideButtonStartX(), -yd2Var.getSideButtonStartY());
            yd2Var.v1(canvas, true);
            canvas.restore();
        }
        if (!ha9Var.R || ha9Var.N) {
            float min2 = Math.min(rectF3.width(), rectF3.height()) / 2.0f;
            float min3 = Math.min(rectF5.width(), rectF5.height()) / 2.0f;
            canvas.drawRoundRect(rectF3, min2, min2, paint);
            if (!ha9Var.N) {
                canvas.drawRoundRect(rectF5, min3, min3, paint);
            }
        } else {
            canvas.drawPath(ha9Var.e, paint);
        }
        float interpolation5 = ga9.t.getInterpolation(ha9Var.H) * bm.M(2.0f);
        float interpolation6 = ((ga9.q.getInterpolation(ha9Var.H) * bm.M(44.0f)) / 2.0f) - interpolation5;
        float interpolation7 = ((ga9.r.getInterpolation(ha9Var.H) * bm.M(44.0f)) / 2.0f) - interpolation5;
        float interpolation8 = ((ga9.s.getInterpolation(ha9Var.H) * bm.M(44.0f)) / 2.0f) - interpolation5;
        int i10 = 0;
        while (i10 < i9) {
            int i11 = b2;
            while (i11 < ea9VarArr.length) {
                if (!(i10 == 0 && i11 == ha9Var.S) && (i10 != 1 || i11 == ha9Var.S)) {
                    f2 = f17;
                    float length = i11 - ((ea9VarArr.length / 2.0f) - 0.5f);
                    float f18 = i11 == i9 ? interpolation6 : (i11 == 1 || i11 == 3) ? interpolation7 : interpolation8;
                    float M3 = (bm.M(f11) * length) + rectF3.centerX();
                    float centerY2 = rectF3.centerY();
                    ea9 ea9Var3 = ea9VarArr[i11];
                    float M4 = bm.M(f);
                    float measuredWidth = ia9Var2.getMeasuredWidth() - bm.M(f);
                    ia9Var = ia9Var2;
                    float f19 = rectF3.left;
                    f3 = interpolation8;
                    float f20 = rectF3.right;
                    if (i11 == ha9Var.S && ha9Var.P) {
                        f4 = M3;
                        i2 = i11;
                        ea9Var = ea9Var3;
                        f5 = measuredWidth;
                        i3 = 2;
                        rectF = rectF3;
                        f6 = f16;
                    } else {
                        ea9Var3.getClass();
                        float M5 = (bm.M(2.0f) * ea9Var3.o) + f18;
                        i2 = i11;
                        ea9Var = ea9Var3;
                        f5 = measuredWidth;
                        i3 = 2;
                        rectF = rectF3;
                        f6 = f16;
                        f4 = M3;
                        ea9Var.a(f4, centerY2, M5, f6, canvas);
                    }
                    float f21 = ea9Var.o;
                    i4 = i2;
                    if (f21 <= 0.0f || ea9Var.h == null) {
                        b = 0;
                    } else {
                        float f22 = (f21 * 0.15f) + 0.85f;
                        canvas.save();
                        canvas.scale(f22, f22, f4, centerY2);
                        float f23 = ea9Var.o * f6;
                        float width = ea9Var.h.getWidth() + (bm.M(f2) << 1);
                        ea9Var.i = ea9.b(ea9.b(f4, width, f19, f20), width, M4, f5) - (width / 2.0f);
                        ea9Var.j = centerY2 - bm.M(58.0f);
                        if (ea9Var.f == null) {
                            ha9 ha9Var2 = ea9Var.a;
                            if (!ha9Var2.U) {
                                ea9Var.g = ha9Var2.M;
                                b = 0;
                                im0 im0Var5 = new im0(new hm0() { // from class: da9
                                    @Override // hm0
                                    public final void n(Canvas canvas2, int i102) {
                                        switch (b) {
                                            case 0:
                                                ea9 ea9Var32 = ea9Var;
                                                ea9Var32.getClass();
                                                canvas2.save();
                                                canvas2.translate(-ea9Var32.i, -ea9Var32.j);
                                                float f162 = ea9Var32.i;
                                                float f172 = ea9Var32.j;
                                                float f182 = i102 / 255.0f;
                                                RectF rectF42 = bm.P;
                                                float M32 = bm.M(21.0f) / 2.0f;
                                                rectF42.set(f162, f172, ea9Var32.h.getWidth() + f162 + (bm.M(8.0f) << 1), bm.M(21.0f) + f172);
                                                yd2 yd2Var2 = ea9Var32.b;
                                                boolean i22 = yd2Var2.i2();
                                                Paint paint2 = ea9Var32.g;
                                                if (paint2 != null) {
                                                    int alpha = paint2.getAlpha();
                                                    paint2.setAlpha((int) (255.0f * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, paint2);
                                                    paint2.setAlpha(alpha);
                                                } else {
                                                    Point point = bm.q;
                                                    yd2Var2.E3(0.0f, 0.0f, point.x, point.y);
                                                    Paint Z1 = yd2Var2.Z1(1.0f, 1);
                                                    int alpha2 = Z1.getAlpha();
                                                    Z1.setAlpha((int) ((i22 ? alpha2 : 229.5f) * f182));
                                                    canvas2.drawRoundRect(rectF42, M32, M32, Z1);
                                                    Z1.setAlpha(alpha2);
                                                }
                                                canvas2.save();
                                                canvas2.translate(f162 + bm.M(8.0f), ((bm.M(21.0f) - ea9Var32.h.getHeight()) / 2.0f) + f172);
                                                int alpha3 = ea9Var32.h.getPaint().getAlpha();
                                                ea9Var32.h.getPaint().setAlpha((int) (alpha3 * f182));
                                                ea9Var32.h.draw(canvas2);
                                                ea9Var32.h.getPaint().setAlpha(alpha3);
                                                canvas2.restore();
                                                canvas2.restore();
                                                break;
                                            default:
                                                float M42 = bm.M(21.0f);
                                                ea9Var.a(M42, M42, M42, i102 / 255.0f, canvas2);
                                                break;
                                        }
                                    }
                                });
                                ea9Var.f = im0Var5;
                                im0Var5.b((int) width, bm.M(21.0f), 3.0f, bm.M(4.0f));
                                im0Var = ea9Var.f;
                                if (im0Var != null) {
                                    float f24 = ea9Var.i;
                                    float f25 = ea9Var.j;
                                    im0Var.setBounds((int) f24, (int) f25, (int) (f24 + width), (int) (f25 + bm.M(21.0f)));
                                    im0 im0Var6 = ea9Var.f;
                                    im0Var6.i = (int) (f23 * 255.0f);
                                    im0Var6.draw(canvas);
                                }
                                canvas.restore();
                            }
                        }
                        b = 0;
                        im0Var = ea9Var.f;
                        if (im0Var != null) {
                        }
                        canvas.restore();
                    }
                } else {
                    i4 = i11;
                    i3 = i9;
                    rectF = rectF3;
                    ia9Var = ia9Var2;
                    f3 = interpolation8;
                    b = b2;
                    f2 = f17;
                    f6 = f16;
                }
                i11 = i4 + 1;
                ha9Var = this;
                f17 = f2;
                f16 = f6;
                b2 = b;
                rectF3 = rectF;
                i9 = i3;
                ia9Var2 = ia9Var;
                interpolation8 = f3;
                f11 = 53.0f;
            }
            i10++;
            ha9Var = this;
            rectF3 = rectF3;
            ia9Var2 = ia9Var2;
            f11 = 53.0f;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    public final int i() {
        return bm.M((53 * this.x.length) + 7);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ObjectAnimator objectAnimator = this.a0;
        j09 j09Var = this.b;
        if (animator == objectAnimator) {
            this.E.setHideSideButtonByQuickShare(false);
            this.N = true;
            invalidateSelf();
            if (this.O) {
                j09Var.run();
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
                j09Var.run();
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
