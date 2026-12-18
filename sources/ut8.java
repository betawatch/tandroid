// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ut8 extends View {
    public float H;
    public ValueAnimator I;
    public final Paint J;
    public final Paint K;
    public final Paint L;
    public final Paint M;
    public int N;
    public int O;
    public final f6c P;
    public boolean Q;
    public int a;
    public int b;
    public int c;
    public float d;
    public int e;
    public int f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public int w;
    public int x;
    public final RectF y;

    public ut8(Activity activity, f6c f6cVar) {
        super(activity);
        this.a = -1;
        this.b = 0;
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.L = paint;
        Paint paint2 = new Paint(1);
        this.M = paint2;
        this.N = -1;
        this.P = f6cVar;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        Paint paint3 = new Paint();
        this.J = paint3;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(6.0f), new int[]{-1, 0}, new float[]{0.0f, 1.0f}, tileMode));
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint3.setXfermode(new PorterDuffXfermode(mode));
        Paint paint4 = new Paint();
        this.K = paint4;
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(6.0f), new int[]{0, -1}, new float[]{0.0f, 1.0f}, tileMode));
        paint4.setXfermode(new PorterDuffXfermode(mode));
        d();
    }

    public final void a() {
        boolean z = (this.n ? Math.max(this.e, this.f) : this.b) > 3;
        int i = z ? 2 : 0;
        if (getLayerType() != i) {
            setLayerType(i, null);
            invalidate();
        }
        this.Q = z;
    }

    public final void b(int i) {
        if (this.n) {
            this.N = i;
            return;
        }
        if (!this.h) {
            this.d = this.a;
        } else {
            if (this.c == i) {
                return;
            }
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = this.d;
            float f2 = this.H;
            this.d = (this.c * f2) + ((1.0f - f2) * f);
        }
        if (i != this.a) {
            this.c = i;
            this.h = true;
            this.H = 0.0f;
            invalidate();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new st8(this, (byte) 1));
            this.I.addListener(new tt8(this, (byte) 0));
            this.I.setInterpolator(i83.f);
            this.I.setDuration(220L);
            this.I.start();
        }
    }

    public final void c(int i, int i2, boolean z) {
        int i3 = this.a;
        if (i3 < 0 || i2 == 0 || this.b == 0) {
            z = false;
        }
        if (!z) {
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.a = i;
            this.b = i2;
            invalidate();
        } else if (this.b == i2 && (Math.abs(i3 - i) <= 2 || this.h || this.n)) {
            b(i);
        } else {
            ValueAnimator valueAnimator2 = this.I;
            if (valueAnimator2 != null) {
                this.N = 0;
                valueAnimator2.cancel();
            }
            int M = cm.M(8.0f);
            int i4 = M << 1;
            this.w = (getMeasuredHeight() - i4) / Math.min(this.b, 3);
            this.x = (getMeasuredHeight() - i4) / Math.min(i2, 3);
            float f = (this.a - 1) * this.w;
            this.r = f;
            if (f < 0.0f) {
                this.r = 0.0f;
            } else {
                float i5 = fr1.i(this.b, 1, r4, M) - f;
                int measuredHeight = getMeasuredHeight() - M;
                int i6 = this.w;
                if (i5 < measuredHeight - i6) {
                    this.r = fr1.i(this.b, 1, i6, M) - ((getMeasuredHeight() - M) - this.w);
                }
            }
            float f2 = (i - 1) * this.x;
            this.s = f2;
            if (f2 < 0.0f) {
                this.s = 0.0f;
            } else {
                int i7 = i2 - 1;
                float f3 = ((r4 * i7) + M) - f2;
                int measuredHeight2 = getMeasuredHeight() - M;
                int i8 = this.x;
                if (f3 < measuredHeight2 - i8) {
                    this.s = ((i7 * i8) + M) - ((getMeasuredHeight() - M) - this.x);
                }
            }
            this.d = this.a;
            this.c = i;
            this.a = i;
            this.e = this.b;
            this.f = i2;
            this.b = i2;
            this.n = true;
            this.h = true;
            this.H = 0.0f;
            invalidate();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new st8(this, (byte) 0));
            this.I.addListener(new tt8(this, (byte) 1));
            this.I.setInterpolator(i83.f);
            this.I.setDuration(220L);
            this.I.start();
        }
        a();
    }

    public final void d() {
        int u0 = j6c.u0(j6c.Pe, this.P);
        this.O = u0;
        this.L.setColor(lq2.o(u0, (int) ((Color.alpha(u0) / 255.0f) * 112.0f)));
        this.M.setColor(this.O);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float measuredHeight;
        float f;
        RectF rectF;
        float f2;
        super.onDraw(canvas);
        if (this.a < 0 || this.b == 0) {
            return;
        }
        int M = cm.M(8.0f);
        float f3 = 1.0f;
        if (this.n) {
            float f4 = this.w;
            float f5 = this.H;
            measuredHeight = (this.x * f5) + ((1.0f - f5) * f4);
        } else if (this.b == 0) {
            return;
        } else {
            measuredHeight = (getMeasuredHeight() - (M << 1)) / Math.min(this.b, 3);
        }
        if (measuredHeight != 0.0f) {
            float O = cm.O(0.7f);
            if (this.n) {
                float f6 = this.r;
                float f7 = this.H;
                f = (this.s * f7) + ((1.0f - f7) * f6);
            } else {
                if (this.h) {
                    float f8 = (this.d - 1.0f) * measuredHeight;
                    float f9 = this.H;
                    f = ((this.c - 1) * measuredHeight * f9) + ((1.0f - f9) * f8);
                } else {
                    f = (this.a - 1) * measuredHeight;
                }
                if (f < 0.0f) {
                    f = 0.0f;
                } else {
                    float f10 = M;
                    if ((((this.b - 1) * measuredHeight) + f10) - f < (getMeasuredHeight() - M) - measuredHeight) {
                        f = (((this.b - 1) * measuredHeight) + f10) - ((getMeasuredHeight() - M) - measuredHeight);
                    }
                }
            }
            float measuredWidth = getMeasuredWidth() / 2.0f;
            float f11 = M;
            int max = Math.max(0, (int) (((f11 + f) / measuredHeight) - 1.0f));
            int min = Math.min(max + 6, this.n ? Math.max(this.e, this.f) : this.b);
            while (true) {
                rectF = this.y;
                if (max >= min) {
                    break;
                }
                float f12 = ((max * measuredHeight) + f11) - f;
                float f13 = f12 + measuredHeight;
                if (f13 < 0.0f || f12 > getMeasuredHeight()) {
                    f2 = f3;
                } else {
                    rectF.set(0.0f, f12 + O, getMeasuredWidth(), f13 - O);
                    boolean z = this.n;
                    Paint paint = this.L;
                    if (!z) {
                        f2 = f3;
                    } else if (max >= this.f) {
                        f2 = f3;
                        paint.setColor(lq2.o(this.O, (int) ((f2 - this.H) * (Color.alpha(r12) / 255.0f) * 76.0f)));
                        canvas.drawRoundRect(rectF, measuredWidth, measuredWidth, paint);
                        paint.setColor(lq2.o(this.O, (int) ((Color.alpha(r4) / 255.0f) * 76.0f)));
                    } else {
                        f2 = f3;
                        if (max >= this.e) {
                            paint.setColor(lq2.o(this.O, (int) ((Color.alpha(r4) / 255.0f) * 76.0f * this.H)));
                            canvas.drawRoundRect(rectF, measuredWidth, measuredWidth, paint);
                            paint.setColor(lq2.o(this.O, (int) ((Color.alpha(r4) / 255.0f) * 76.0f)));
                        }
                    }
                    canvas.drawRoundRect(rectF, measuredWidth, measuredWidth, paint);
                }
                max++;
                f3 = f2;
            }
            float f14 = f3;
            boolean z2 = this.h;
            Paint paint2 = this.M;
            if (z2) {
                float f15 = this.d;
                float f16 = this.H;
                float f17 = ((((this.c * f16) + ((f14 - f16) * f15)) * measuredHeight) + f11) - f;
                rectF.set(0.0f, f17 + O, getMeasuredWidth(), (f17 + measuredHeight) - O);
                canvas.drawRoundRect(rectF, measuredWidth, measuredWidth, paint2);
            } else {
                float f18 = ((this.a * measuredHeight) + f11) - f;
                rectF.set(0.0f, f18 + O, getMeasuredWidth(), (f18 + measuredHeight) - O);
                canvas.drawRoundRect(rectF, measuredWidth, measuredWidth, paint2);
            }
            if (this.Q) {
                float measuredWidth2 = getMeasuredWidth();
                float M2 = cm.M(6.0f);
                Paint paint3 = this.J;
                canvas.drawRect(0.0f, 0.0f, measuredWidth2, M2, paint3);
                canvas.drawRect(0.0f, getMeasuredHeight() - cm.M(6.0f), getMeasuredWidth(), getMeasuredHeight(), paint3);
                canvas.translate(0.0f, getMeasuredHeight() - cm.M(6.0f));
                canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), cm.M(6.0f), this.K);
            }
        }
    }
}
