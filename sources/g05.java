// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.TextPaint;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g05 extends FrameLayout {
    public static final float[] j0 = {0.0f, 11.2f, 11.0f, 6.0f, 1.0f, -30.5f, 11.0f, 6.0f};
    public static final float[] k0 = {150.0f, 22.0f, 7.0f, 0.0f, 210.0f, 22.0f, 7.0f, 0.0f, 120.0f, 35.0f, 6.0f, 0.0f, 240.0f, 35.0f, 6.0f, 0.0f, 181.0f, 42.0f, 20.0f, 1.0f, 114.0f, 56.0f, 17.0f, 2.0f, 246.0f, 56.0f, 17.0f, 3.0f, 15.0f, 59.0f, 15.0f, 3.0f, 80.0f, 59.0f, 6.0f, 0.0f, 280.0f, 58.0f, 6.0f, 0.0f, 339.0f, 60.0f, 15.0f, 4.0f, 66.0f, 80.0f, 15.0f, 4.0f, 297.0f, 83.0f, 17.0f, 2.0f, 62.0f, 118.0f, 17.0f, 3.0f, 299.0f, 124.0f, 18.0f, 1.0f, 45.0f, 129.0f, 6.0f, 0.0f, 316.0f, 130.0f, 6.0f, 0.0f, 27.0f, 152.0f, 13.0f, 1.0f, 85.0f, 148.0f, 6.0f, 0.0f, 276.0f, 148.0f, 6.0f, 0.0f, 348.0f, 152.0f, 14.0f, 4.0f, 83.0f, 168.0f, 17.0f, 4.0f, 277.0f, 170.0f, 15.0f, 2.0f, 179.0f, 180.0f, 15.0f, 3.0f};
    public ValueAnimator H;
    public bg9[] I;
    public float J;
    public final Rect K;
    public final Rect L;
    public final RectF M;
    public final boolean N;
    public int O;
    public int[] P;
    public int[] Q;
    public float R;
    public int S;
    public ValueAnimator T;
    public final dp4 U;
    public final int[] V;
    public final int[] W;
    public final Paint[] a;
    public int a0;
    public final Paint b;
    public float b0;
    private final Path c;
    public float c0;
    private final Path d;
    public ValueAnimator d0;
    public final Matrix e;
    public ValueAnimator e0;
    public final Drawable[] f;
    public final OvershootInterpolator f0;
    public final float[] g0;
    public final TextView h;
    public final long[] h0;
    public long i0;
    public final TextView n;
    public GradientDrawable r;
    public LinearLayout s;
    public long w;
    public float x;
    public float y;

    public g05(Activity activity, String str, TLRPC.TL_shareThemeBackdropOption tL_shareThemeBackdropOption) {
        super(activity);
        this.a = new Paint[]{new Paint(1), new Paint(1)};
        this.b = new Paint(1);
        this.c = new Path();
        this.d = new Path();
        this.e = new Matrix();
        this.f = new Drawable[5];
        this.K = new Rect();
        this.L = new Rect();
        this.M = new RectF();
        this.U = new dp4(this, (byte) 16);
        this.V = new int[24];
        this.W = new int[24];
        this.b0 = 1.0f;
        this.c0 = 1.0f;
        this.f0 = new OvershootInterpolator(2.0f);
        this.g0 = new float[12];
        this.h0 = new long[3];
        setWillNotDraw(false);
        boolean z = tL_shareThemeBackdropOption == null;
        this.N = z;
        this.P = z ? h05.c(this.O) : new int[]{tL_shareThemeBackdropOption.center_color | (-16777216), tL_shareThemeBackdropOption.edge_color | (-16777216), tL_shareThemeBackdropOption.pattern_color | (-16777216), tL_shareThemeBackdropOption.text_color | (-16777216)};
        int i = 0;
        while (true) {
            int[] iArr = this.V;
            if (i >= iArr.length) {
                break;
            }
            iArr[i] = (int) k0[(i << 2) + 3];
            i++;
        }
        int[] iArr2 = {0, R.drawable.wallet_gram_large, R.drawable.filled_crown_on, R.drawable.send_plane_24, R.drawable.star_small_inner};
        int i2 = 1;
        while (true) {
            Drawable[] drawableArr = this.f;
            if (i2 >= drawableArr.length) {
                d(this.P[2]);
                this.b.setColor(-1);
                TextView textView = new TextView(activity);
                this.h = textView;
                textView.setTypeface(cn.r1("fonts/username.ttf"));
                textView.setTextColor(-1);
                textView.setTextSize(1, 38.9f);
                textView.setSingleLine();
                textView.setGravity(17);
                SpannableString spannableString = new SpannableString(y50.i("@", str));
                spannableString.setSpan(new e05(), 0, 1, 33);
                textView.setText(spannableString);
                addView(textView, mgf.d(-1, -2.0f, 48, 0.0f, 61.9f, 0.0f, 0.0f));
                TextView textView2 = new TextView(activity);
                this.n = textView2;
                textView2.setTextColor(this.P[3]);
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setText(xo6.M0(2131750416, null));
                addView(textView2, mgf.d(-1, -2.0f, 48, 20.0f, 122.4f, 20.0f, 0.0f));
                return;
            }
            drawableArr[i2] = activity.getResources().getDrawable(iArr2[i2]).mutate();
            i2++;
        }
    }

    public final void a(Canvas canvas, int i, float f, float f2, float f3, int i2) {
        Drawable drawable = this.f[i];
        if (i == 1) {
            f3 *= 1.26f;
        }
        drawable.setBounds((int) (f - f3), (int) (f2 - f3), (int) (f + f3), (int) (f2 + f3));
        drawable.setAlpha(i2);
        if (i != 1) {
            drawable.draw(canvas);
            return;
        }
        float f4 = f3 * 2.0f;
        e((0.582f * f4) + drawable.getBounds().left, (0.43f * f4) + drawable.getBounds().top, f4 * 0.143f);
        canvas.save();
        int i3 = Build.VERSION.SDK_INT;
        Path path = this.d;
        if (i3 >= 26) {
            canvas.clipOutPath(path);
        } else {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
        }
        drawable.draw(canvas);
        canvas.restore();
    }

    public final void b() {
        float f = this.s == null ? 0.0f : this.I == null ? 15.0f : 16.0f;
        ((FrameLayout.LayoutParams) this.h.getLayoutParams()).topMargin = cn.M((this.J + 61.9f) - f);
        ((FrameLayout.LayoutParams) this.n.getLayoutParams()).topMargin = cn.M((this.J + 122.4f) - f);
        LinearLayout linearLayout = this.s;
        if (linearLayout != null) {
            ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).topMargin = cn.M((this.J + 137.3f) - (this.I != null ? 1.0f : 0.0f));
        }
    }

    public final void c(int[] iArr, int i) {
        float max = Math.max(1, getWidth());
        float M = cn.M(220.0f);
        float f = max / 2.0f;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, f, iArr[0], iArr[1], Shader.TileMode.CLAMP);
        Matrix matrix = this.e;
        matrix.reset();
        matrix.postScale(1.0f, M / max);
        matrix.postTranslate(f, cn.M(this.J + 94.0f));
        radialGradient.setLocalMatrix(matrix);
        this.a[i].setShader(radialGradient);
    }

    public final void d(int i) {
        if (this.S == i) {
            return;
        }
        this.S = i;
        int i2 = 1;
        while (true) {
            Drawable[] drawableArr = this.f;
            if (i2 >= drawableArr.length) {
                return;
            }
            drawableArr[i2].setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x02ae, code lost:
    
        r2 = r27 + 1;
        r3 = r26;
        r6 = r28;
        r4 = 8;
        r8 = 3;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        int i;
        long j;
        long j2;
        int i2;
        int i3;
        long j3;
        float f;
        g05 g05Var = this;
        canvas.save();
        canvas.clipPath(g05Var.c);
        Paint[] paintArr = g05Var.a;
        paintArr[0].setAlpha(j38.d4);
        canvas.drawRect(0.0f, 0.0f, g05Var.getWidth(), g05Var.getHeight(), paintArr[0]);
        float f2 = g05Var.R;
        boolean z = true;
        if (f2 > 0.0f) {
            paintArr[1].setAlpha((int) (f2 * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, g05Var.getWidth(), g05Var.getHeight(), paintArr[1]);
        } else {
            canvas2 = canvas;
        }
        TextView textView = g05Var.h;
        float e = j19.e(textView, textView.getPaint());
        float f3 = 2.0f;
        float x = ds1.x(textView.getWidth(), e, 2.0f, textView.getX());
        float f4 = x + e;
        float y = textView.getY() + textView.getBaseline();
        Rect rect = g05Var.L;
        RectF rectF = g05Var.M;
        rectF.set(rect.left + x, rect.top + y, rect.right + x, rect.bottom + y);
        rectF.inset(-cn.M(4.0f), -cn.M(4.0f));
        float width = (g05Var.getWidth() - cn.M(360.0f)) / 2.0f;
        float width2 = g05Var.getWidth() / 2.0f;
        float height = g05Var.getHeight() / 2.0f;
        int i4 = 0;
        while (true) {
            paint = g05Var.b;
            if (i4 >= 96) {
                break;
            }
            float[] fArr = k0;
            float f5 = f3;
            float M = cn.M(fArr[i4]) + width;
            float M2 = cn.M(fArr[i4 + 1] - 13.33f);
            boolean z2 = z;
            float M3 = cn.M(fArr[i4 + 2]) / f5;
            int i5 = i4;
            if (rectF.intersects(M - M3, M2 - M3, M + M3, M2 + M3)) {
                f = height;
            } else {
                float i6 = 1.0f - (Utilities.i(((Math.abs(fArr[i5] - 180.0f) / 180.0f) - 0.55f) / 0.45f, 1.0f, 0.0f) * 0.55f);
                float f6 = g05Var.c0;
                float f7 = ((M - width2) * f6) + width2;
                float z3 = rl4.z(M2, height, f6, height);
                float f8 = M3 * f6;
                int i7 = i5 / 4;
                int[] iArr = g05Var.V;
                float f9 = height;
                int i8 = iArr[i7];
                if (i8 == 0) {
                    g05Var.e(f7, z3, f8);
                    paint.setAlpha((int) (i6 * 51.0f));
                    canvas2.drawPath(g05Var.d, paint);
                    f = f9;
                } else {
                    float f10 = g05Var.b0;
                    if (f10 < 1.0f) {
                        float f11 = i6 * 68.0f;
                        f = f9;
                        g05Var.a(canvas2, g05Var.W[i7], f7, z3, f8, (int) ((1.0f - f10) * f11));
                        canvas2.save();
                        float interpolation = g05Var.f0.getInterpolation(g05Var.b0);
                        canvas2.scale(interpolation, interpolation, f7, z3);
                        g05Var.a(canvas2, iArr[i7], f7, z3, f8, (int) f11);
                        canvas.restore();
                        g05Var = this;
                        canvas2 = canvas;
                    } else {
                        f = f9;
                        g05Var = this;
                        canvas2 = canvas;
                        g05Var.a(canvas2, i8, f7, z3, f8, (int) (i6 * 68.0f));
                    }
                }
            }
            i4 = i5 + 4;
            height = f;
            f3 = f5;
            z = z2;
        }
        float f12 = f3;
        super.dispatchDraw(canvas);
        float f13 = g05Var.K.top + y;
        int i9 = 0;
        while (true) {
            i = 8;
            if (i9 >= 8) {
                break;
            }
            g05Var.e((j0[i9] == 0.0f ? x : f4) + cn.M(r4[i9 + 1]), f13 - cn.M(r4[i9 + 2]), cn.M(r4[i9 + 3]) / f12);
            paint.setAlpha(51);
            canvas2.drawPath(g05Var.d, paint);
            i9 += 4;
        }
        float f14 = 0.0f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j4 = g05Var.i0;
        int i10 = 3;
        float[] fArr2 = g05Var.g0;
        long[] jArr = g05Var.h0;
        if (elapsedRealtime >= j4) {
            int i11 = 0;
            while (i11 < 3) {
                long j5 = jArr[i11];
                if (j5 == 0 || elapsedRealtime - j5 >= 1400) {
                    j2 = 0;
                    srd srdVar = Utilities.c;
                    float f15 = 0.0f;
                    int i12 = 0;
                    loop3: while (i12 < i) {
                        if (srdVar.nextInt(i10) > 0) {
                            f14 = srdVar.nextBoolean() ? x - cn.M((srdVar.nextFloat() * 10.0f) + 6.0f) : cn.M((srdVar.nextFloat() * 10.0f) + 6.0f) + f4;
                            f15 = (srdVar.nextFloat() * (y - f13)) + f13;
                        } else {
                            float nextFloat = (srdVar.nextFloat() * (f4 - x)) + x;
                            f15 = srdVar.nextBoolean() ? f13 - cn.M((srdVar.nextFloat() * 8.0f) + 6.0f) : cn.M((srdVar.nextFloat() * 6.0f) + 10.0f) + y;
                            f14 = nextFloat;
                        }
                        int i13 = 0;
                        while (i13 < i10) {
                            if (i13 != i11 && jArr[i13] != 0) {
                                int i14 = i13 << 2;
                                i2 = i12;
                                i3 = i11;
                                j3 = elapsedRealtime;
                                if (Math.hypot(fArr2[i14] - f14, fArr2[i14 + 1] - f15) < cn.M(24.0f)) {
                                    break;
                                }
                            } else {
                                i2 = i12;
                                i3 = i11;
                                j3 = elapsedRealtime;
                            }
                            i13++;
                            i11 = i3;
                            i12 = i2;
                            elapsedRealtime = j3;
                            i10 = 3;
                        }
                        break loop3;
                    }
                    int i15 = i11;
                    j = elapsedRealtime;
                    int i16 = i15 << 2;
                    fArr2[i16] = f14;
                    fArr2[i16 + 1] = f15;
                    fArr2[i16 + 2] = (srdVar.nextFloat() * 2.5f) + 3.5f;
                    jArr[i15] = j;
                    g05Var.i0 = j + 350 + Utilities.c.nextInt(400);
                } else {
                    i11++;
                }
            }
            j = elapsedRealtime;
            j2 = 0;
            g05Var.i0 = j + 350 + Utilities.c.nextInt(400);
        } else {
            j = elapsedRealtime;
            j2 = 0;
        }
        for (int i17 = 0; i17 < 3; i17++) {
            if (jArr[i17] != j2) {
                float f16 = (j - r3) / 1400.0f;
                if (f16 < 1.0f) {
                    float sin = (float) Math.sin(f16 * 3.141592653589793d);
                    int i18 = i17 << 2;
                    g05Var.e(fArr2[i18], fArr2[i18 + 1], xyb.A(sin, 0.5f, 0.5f, cn.M(fArr2[i18 + 2]) / f12));
                    paint.setAlpha((int) (sin * 230.0f));
                    canvas2.drawPath(g05Var.d, paint);
                }
            }
        }
        g05Var.postInvalidateOnAnimation();
        canvas2.restore();
    }

    public final void e(float f, float f2, float f3) {
        this.d.rewind();
        float f4 = f2 - f3;
        this.d.moveTo(f, f4);
        float f5 = 0.28f * f3 * 0.3f;
        float f6 = f + f5;
        float f7 = f2 - f5;
        this.d.quadTo(f6, f7, f + f3, f2);
        float f8 = f2 + f5;
        this.d.quadTo(f6, f8, f, f2 + f3);
        float f9 = f - f5;
        this.d.quadTo(f9, f8, f - f3, f2);
        this.d.quadTo(f9, f7, f, f4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dp4 dp4Var = this.U;
        cn.r(dp4Var);
        if (this.N) {
            cn.h3(dp4Var, 2000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cn.r(this.U);
        ValueAnimator valueAnimator = this.T;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.d0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.e0;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimator4 = this.H;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        int size = View.MeasureSpec.getSize(i) - cn.M(64.0f);
        TextView textView = this.h;
        textView.setTextSize(1, 38.9f);
        float e = j19.e(textView, textView.getPaint());
        float f2 = size;
        if (e <= f2 || e <= 0.0f) {
            f = 38.9f;
        } else {
            f = Math.max(20.0f, (f2 * 38.9f) / e);
            textView.setTextSize(1, f);
        }
        TextPaint paint = textView.getPaint();
        paint.getTextBounds("k", 0, 1, this.K);
        float f3 = ((38.9f / f) - 1.0f) * ((-paint.getFontMetrics().top) + r7.top);
        this.x = f3;
        textView.setTranslationY(f3 + this.y);
        String charSequence = textView.getText().toString();
        paint.getTextBounds(charSequence, 0, charSequence.length(), this.L);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        c(this.P, 0);
        int[] iArr = this.Q;
        if (iArr != null) {
            c(iArr, 1);
        }
        float M = cn.M(20.0f);
        this.c.rewind();
        this.c.addRoundRect(0.0f, 0.0f, i, i2 + M, M, M, Path.Direction.CW);
    }
}
