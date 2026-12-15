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
import android.os.Build;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bv4 extends FrameLayout {
    public static final float[] U = {0.0f, 11.2f, 11.0f, 6.0f, 1.0f, -30.5f, 11.0f, 6.0f};
    public static final float[] V = {150.0f, 22.0f, 7.0f, 0.0f, 210.0f, 22.0f, 7.0f, 0.0f, 120.0f, 35.0f, 6.0f, 0.0f, 240.0f, 35.0f, 6.0f, 0.0f, 181.0f, 42.0f, 20.0f, 1.0f, 114.0f, 56.0f, 17.0f, 2.0f, 246.0f, 56.0f, 17.0f, 3.0f, 15.0f, 59.0f, 15.0f, 3.0f, 80.0f, 59.0f, 6.0f, 0.0f, 280.0f, 58.0f, 6.0f, 0.0f, 339.0f, 60.0f, 15.0f, 4.0f, 66.0f, 80.0f, 15.0f, 4.0f, 297.0f, 83.0f, 17.0f, 2.0f, 62.0f, 118.0f, 17.0f, 3.0f, 299.0f, 124.0f, 18.0f, 1.0f, 45.0f, 129.0f, 6.0f, 0.0f, 316.0f, 130.0f, 6.0f, 0.0f, 27.0f, 152.0f, 13.0f, 1.0f, 85.0f, 148.0f, 6.0f, 0.0f, 276.0f, 148.0f, 6.0f, 0.0f, 348.0f, 152.0f, 14.0f, 4.0f, 83.0f, 168.0f, 17.0f, 4.0f, 277.0f, 170.0f, 15.0f, 2.0f, 179.0f, 180.0f, 15.0f, 3.0f};
    public int[] E;
    public float F;
    public int G;
    public ValueAnimator H;
    public final ll4 I;
    public final int[] J;
    public final int[] K;
    public int L;
    public float M;
    public float N;
    public ValueAnimator O;
    public ValueAnimator P;
    public final OvershootInterpolator Q;
    public final float[] R;
    public final long[] S;
    public long T;
    public final Paint[] a;
    public final Paint b;
    private final Path c;
    private final Path d;
    public final Matrix e;
    public final Drawable[] f;
    public final TextView h;
    public final TextView n;
    public final Rect r;
    public final Rect s;
    public final RectF w;
    public int x;
    public int[] y;

    public bv4(Activity activity, String str) {
        super(activity);
        this.a = new Paint[]{new Paint(1), new Paint(1)};
        this.b = new Paint(1);
        this.c = new Path();
        this.d = new Path();
        this.e = new Matrix();
        this.f = new Drawable[5];
        this.r = new Rect();
        this.s = new Rect();
        this.w = new RectF();
        this.I = new ll4(this, (byte) 11);
        this.J = new int[24];
        this.K = new int[24];
        this.M = 1.0f;
        this.N = 1.0f;
        this.Q = new OvershootInterpolator(2.0f);
        this.R = new float[12];
        this.S = new long[3];
        setWillNotDraw(false);
        this.y = cv4.b(this.x);
        int i = 0;
        while (true) {
            int[] iArr = this.J;
            if (i >= iArr.length) {
                break;
            }
            iArr[i] = (int) V[(i << 2) + 3];
            i++;
        }
        int[] iArr2 = {0, R.drawable.wallet_gram_large, R.drawable.filled_crown_on, R.drawable.send_plane_24, R.drawable.star_small_inner};
        int i2 = 1;
        while (true) {
            Drawable[] drawableArr = this.f;
            if (i2 >= drawableArr.length) {
                c(this.y[2]);
                this.b.setColor(-1);
                TextView textView = new TextView(activity);
                this.h = textView;
                textView.setTypeface(bm.q1("fonts/username.ttf"));
                textView.setTextColor(-1);
                textView.setTextSize(1, 40.0f);
                textView.setLetterSpacing(-0.02f);
                textView.setSingleLine();
                textView.setGravity(17);
                textView.setText("@" + str);
                addView(textView, l3f.d(-1, -2.0f, 48, 0.0f, 75.4f, 0.0f, 0.0f));
                TextView textView2 = new TextView(activity);
                this.n = textView2;
                textView2.setTextColor(this.y[3]);
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setText(ki6.M0(2131750469, null));
                addView(textView2, l3f.d(-1, -2.0f, 48, 20.0f, 132.0f, 20.0f, 0.0f));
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
        d((0.582f * f4) + drawable.getBounds().left, (0.43f * f4) + drawable.getBounds().top, f4 * 0.143f);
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

    public final void b(int[] iArr, int i) {
        float max = Math.max(1, getWidth());
        float M = bm.M(220.0f);
        float f = max / 2.0f;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, f, iArr[0], iArr[1], Shader.TileMode.CLAMP);
        Matrix matrix = this.e;
        matrix.reset();
        matrix.postScale(1.0f, M / max);
        matrix.postTranslate(f, bm.M(106.0f));
        radialGradient.setLocalMatrix(matrix);
        this.a[i].setShader(radialGradient);
    }

    public final void c(int i) {
        if (this.G == i) {
            return;
        }
        this.G = i;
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

    public final void d(float f, float f2, float f3) {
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

    /* JADX WARN: Code restructure failed: missing block: B:60:0x02b1, code lost:
    
        r2 = r26 + 1;
        r3 = r25;
        r6 = r27;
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
        bv4 bv4Var = this;
        canvas.save();
        canvas.clipPath(bv4Var.c);
        Paint[] paintArr = bv4Var.a;
        paintArr[0].setAlpha(uv7.d4);
        canvas.drawRect(0.0f, 0.0f, bv4Var.getWidth(), bv4Var.getHeight(), paintArr[0]);
        float f2 = bv4Var.F;
        boolean z = true;
        if (f2 > 0.0f) {
            paintArr[1].setAlpha((int) (f2 * 255.0f));
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, bv4Var.getWidth(), bv4Var.getHeight(), paintArr[1]);
        } else {
            canvas2 = canvas;
        }
        TextView textView = bv4Var.h;
        float measureText = textView.getPaint().measureText(textView.getText().toString());
        float f3 = 2.0f;
        float y = ds1.y(textView.getWidth(), measureText, 2.0f, textView.getX());
        float f4 = y + measureText;
        float y2 = textView.getY() + textView.getBaseline();
        Rect rect = bv4Var.s;
        RectF rectF = bv4Var.w;
        rectF.set(rect.left + y, rect.top + y2, rect.right + y, rect.bottom + y2);
        rectF.inset(-bm.M(4.0f), -bm.M(4.0f));
        float width = (bv4Var.getWidth() - bm.M(360.0f)) / 2.0f;
        float width2 = bv4Var.getWidth() / 2.0f;
        float height = bv4Var.getHeight() / 2.0f;
        int i4 = 0;
        while (true) {
            paint = bv4Var.b;
            if (i4 >= 96) {
                break;
            }
            float[] fArr = V;
            float f5 = f3;
            float M = bm.M(fArr[i4]) + width;
            float M2 = bm.M(fArr[i4 + 1]);
            boolean z2 = z;
            float M3 = bm.M(fArr[i4 + 2]) / f5;
            int i5 = i4;
            if (rectF.intersects(M - M3, M2 - M3, M + M3, M2 + M3)) {
                f = height;
            } else {
                float i6 = 1.0f - (Utilities.i(((Math.abs(fArr[i5] - 180.0f) / 180.0f) - 0.55f) / 0.45f, 1.0f, 0.0f) * 0.55f);
                float f6 = bv4Var.N;
                float f7 = ((M - width2) * f6) + width2;
                float z3 = jo4.z(M2, height, f6, height);
                float f8 = M3 * f6;
                int i7 = i5 / 4;
                int[] iArr = bv4Var.J;
                float f9 = height;
                int i8 = iArr[i7];
                if (i8 == 0) {
                    bv4Var.d(f7, z3, f8);
                    paint.setAlpha((int) (i6 * 51.0f));
                    canvas2.drawPath(bv4Var.d, paint);
                    f = f9;
                } else {
                    float f10 = bv4Var.M;
                    if (f10 < 1.0f) {
                        float f11 = i6 * 68.0f;
                        f = f9;
                        bv4Var.a(canvas2, bv4Var.K[i7], f7, z3, f8, (int) ((1.0f - f10) * f11));
                        canvas2.save();
                        float interpolation = bv4Var.Q.getInterpolation(bv4Var.M);
                        canvas2.scale(interpolation, interpolation, f7, z3);
                        bv4Var.a(canvas2, iArr[i7], f7, z3, f8, (int) f11);
                        canvas.restore();
                        bv4Var = this;
                        canvas2 = canvas;
                    } else {
                        f = f9;
                        bv4Var = this;
                        canvas2 = canvas;
                        bv4Var.a(canvas2, i8, f7, z3, f8, (int) (i6 * 68.0f));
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
        float f13 = bv4Var.r.top + y2;
        int i9 = 0;
        while (true) {
            i = 8;
            if (i9 >= 8) {
                break;
            }
            bv4Var.d((U[i9] == 0.0f ? y : f4) + bm.M(r4[i9 + 1]), f13 - bm.M(r4[i9 + 2]), bm.M(r4[i9 + 3]) / f12);
            paint.setAlpha(51);
            canvas2.drawPath(bv4Var.d, paint);
            i9 += 4;
        }
        float f14 = 0.0f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j4 = bv4Var.T;
        int i10 = 3;
        float[] fArr2 = bv4Var.R;
        long[] jArr = bv4Var.S;
        if (elapsedRealtime >= j4) {
            int i11 = 0;
            while (i11 < 3) {
                long j5 = jArr[i11];
                if (j5 == 0 || elapsedRealtime - j5 >= 1400) {
                    j2 = 0;
                    sed sedVar = Utilities.c;
                    float f15 = 0.0f;
                    int i12 = 0;
                    loop3: while (i12 < i) {
                        if (sedVar.nextInt(i10) > 0) {
                            f14 = sedVar.nextBoolean() ? y - bm.M((sedVar.nextFloat() * 10.0f) + 6.0f) : bm.M((sedVar.nextFloat() * 10.0f) + 6.0f) + f4;
                            f15 = (sedVar.nextFloat() * (y2 - f13)) + f13;
                        } else {
                            float nextFloat = (sedVar.nextFloat() * (f4 - y)) + y;
                            f15 = sedVar.nextBoolean() ? f13 - bm.M((sedVar.nextFloat() * 8.0f) + 6.0f) : bm.M((sedVar.nextFloat() * 6.0f) + 10.0f) + y2;
                            f14 = nextFloat;
                        }
                        int i13 = 0;
                        while (i13 < i10) {
                            if (i13 != i11 && jArr[i13] != 0) {
                                int i14 = i13 << 2;
                                i2 = i12;
                                i3 = i11;
                                j3 = elapsedRealtime;
                                if (Math.hypot(fArr2[i14] - f14, fArr2[i14 + 1] - f15) < bm.M(24.0f)) {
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
                    fArr2[i16 + 2] = (sedVar.nextFloat() * 2.5f) + 3.5f;
                    jArr[i15] = j;
                    bv4Var.T = j + 350 + Utilities.c.nextInt(400);
                } else {
                    i11++;
                }
            }
            j = elapsedRealtime;
            j2 = 0;
            bv4Var.T = j + 350 + Utilities.c.nextInt(400);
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
                    bv4Var.d(fArr2[i18], fArr2[i18 + 1], n4c.f(sin, 0.5f, 0.5f, bm.M(fArr2[i18 + 2]) / f12));
                    paint.setAlpha((int) (sin * 230.0f));
                    canvas2.drawPath(bv4Var.d, paint);
                }
            }
        }
        bv4Var.postInvalidateOnAnimation();
        canvas2.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ll4 ll4Var = this.I;
        bm.r(ll4Var);
        bm.g3(ll4Var, 2000L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bm.r(this.I);
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.O;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.P;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        int size = View.MeasureSpec.getSize(i) - bm.M(64.0f);
        TextView textView = this.h;
        textView.setTextSize(1, 40.0f);
        float measureText = textView.getPaint().measureText(textView.getText().toString());
        float f2 = size;
        if (measureText <= f2 || measureText <= 0.0f) {
            f = 40.0f;
        } else {
            f = Math.max(20.0f, (f2 * 40.0f) / measureText);
            textView.setTextSize(1, f);
        }
        TextPaint paint = textView.getPaint();
        paint.getTextBounds("k", 0, 1, this.r);
        textView.setTranslationY(((40.0f / f) - 1.0f) * ((-paint.getFontMetrics().top) + r7.top));
        String charSequence = textView.getText().toString();
        paint.getTextBounds(charSequence, 0, charSequence.length(), this.s);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b(this.y, 0);
        int[] iArr = this.E;
        if (iArr != null) {
            b(iArr, 1);
        }
        float M = bm.M(12.0f);
        this.c.rewind();
        this.c.addRoundRect(0.0f, 0.0f, i, i2 + M, M, M, Path.Direction.CW);
    }
}
