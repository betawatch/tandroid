package org.telegram.ui.Components;

import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class CheckBoxBase {
    public static Paint K;
    public static Paint L;
    public int A;
    public int B;
    public int C;
    public float D;
    public String E;
    public xk2 F;
    public vg7 G;
    public krd H;
    public g45 I;
    public long J;
    public View a;
    public final Paint d;
    public final Paint f;
    public TextPaint g;
    public boolean i;
    public boolean l;
    public boolean n;
    public float o;
    public ObjectAnimator p;
    public boolean q;
    public int s;
    public int t;
    public int u;
    public float v;
    public float w;
    public int x;
    public boolean y;
    public boolean z;
    public final Rect b = new Rect();
    public final RectF c = new RectF();
    public float e = 1.0f;
    public float h = 1.0f;
    private Path j = new Path();
    public boolean k = true;
    public float m = 1.0f;
    public int r = ord.e7;

    public CheckBoxBase(int i, krd krdVar, View view) {
        int i2 = ord.Wc;
        this.s = i2;
        this.t = i2;
        this.u = ord.b5;
        this.v = 0.0f;
        this.w = 1.0f;
        this.z = true;
        this.A = -1;
        this.I = new uz1((byte) 14);
        this.J = 200L;
        this.H = krdVar;
        this.a = view;
        this.D = i;
        if (K == null) {
            K = new Paint(1);
        }
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setStrokeCap(Paint.Cap.ROUND);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(an.M(1.9f));
        Paint paint2 = new Paint(1);
        this.f = paint2;
        paint2.setStyle(style);
        paint2.setStrokeWidth(an.M(1.2f));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:211:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x028b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0381  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z;
        float f4;
        Rect rect;
        int i;
        float f5;
        float f6;
        Canvas canvas2;
        int i2;
        int i3;
        Paint paint;
        int i4;
        float f7;
        int i5;
        int i6;
        int i7;
        int i8;
        Paint paint2;
        int i9;
        int i10;
        int i11;
        float f8;
        float f9;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        RectF rectF;
        int i17;
        int i18;
        int i19 = this.A;
        this.B = i19 >= 0 ? ord.u0(i19, this.H) | 16777216 : 0;
        float M = an.M(this.D / 2.0f);
        int i20 = this.C;
        if (i20 == 12 || i20 == 13) {
            M = an.M(10.0f);
        } else if (i20 != 0 && i20 != 11) {
            f = M;
            f2 = M - an.M(0.2f);
            float f10 = !this.n ? 1.0f : this.o;
            f3 = f10 < 0.5f ? 1.0f : f10 / 0.5f;
            Rect rect2 = this.b;
            int centerX = rect2.centerX();
            int centerY = rect2.centerY();
            z = !this.i && f3 > 0.0f && f10 >= 0.5f && !this.n && this.E == null;
            if (z) {
                f4 = f10;
                rect = rect2;
                i = centerY;
                f5 = 0.0f;
                f6 = 2.0f;
                canvas2 = canvas;
                i2 = centerX;
            } else {
                float f11 = centerX;
                float f12 = centerY;
                f4 = f10;
                rect = rect2;
                f6 = 2.0f;
                i = centerY;
                f5 = 0.0f;
                canvas2 = canvas;
                i2 = centerX;
                canvas2.saveLayerAlpha((f11 - f) - an.M(1.0f), (f12 - f) - an.M(1.0f), f11 + f + an.M(1.0f), f12 + f + an.M(1.0f), e38.d4, 31);
            }
            i3 = this.s;
            boolean z2 = this.z;
            Paint paint3 = this.f;
            if (i3 < 0) {
                if (z2) {
                    int i21 = this.C;
                    if (i21 == 12 || i21 == 13) {
                        K.setColor(ord.u0(i3, this.H));
                        K.setAlpha((int) (this.m * 255.0f));
                        paint3.setColor(ord.u0(this.r, this.H));
                    } else if (i21 == 6 || i21 == 7) {
                        K.setColor(ord.u0(this.t, this.H));
                        paint3.setColor(ord.u0(this.r, this.H));
                    } else if (i21 == 10 || i21 == 14) {
                        paint3.setColor(ord.u0(this.t, this.H));
                    } else {
                        int i22 = this.B;
                        Paint paint4 = K;
                        if (i22 != 0) {
                            paint4.setColor(0);
                            paint3.setColor(ord.q1(1.0f - (f10 >= 0.5f ? 1.0f : f4 / 0.5f), this.B));
                        } else {
                            int indexOfKey = ord.dm.indexOfKey(ord.Wc);
                            paint4.setColor(((indexOfKey >= 0 ? ord.dm.valueAt(indexOfKey) : ord.W) & 16777215) | 671088640);
                            paint3.setColor(ord.u0(this.r, this.H));
                        }
                    }
                } else {
                    int i23 = this.t;
                    if (i23 < 0) {
                        i23 = this.r;
                    }
                    paint3.setColor(an.U0(f4, this.m, 16777215, ord.u0(i23, this.H)));
                }
            } else if (z2) {
                K.setColor(Color.argb((int) (this.m * 25.0f), 0, 0, 0));
                if (this.C == 8) {
                    paint3.setColor(ord.u0(this.t, this.H));
                } else {
                    paint3.setColor(an.U0(f4, this.m, -1, ord.u0(this.r, this.H)));
                }
            } else if (this.x != 0) {
                paint3.setColor(0);
            } else {
                int i24 = this.t;
                if (i24 < 0) {
                    i24 = this.r;
                }
                paint3.setColor(an.U0(f4, this.m, 16777215, ord.u0(i24, this.H)));
            }
            if (this.z && (i18 = this.C) >= 0 && i18 != 12 && i18 != 13) {
                if (i18 != 8 || i18 == 10 || i18 == 14) {
                    if (this.v <= f5) {
                        float M2 = f - an.M(1.5f);
                        float V1 = an.V1(M2, this.v, this.w);
                        float f13 = i2;
                        float f14 = i;
                        i4 = 0;
                        f7 = 1.0f;
                        i5 = 8;
                        i6 = -1;
                        i7 = 7;
                        canvas2.drawRoundRect(f13 - M2, f14 - M2, f13 + M2, f14 + M2, V1, V1, paint3);
                        paint = paint3;
                    } else {
                        paint = paint3;
                        i4 = 0;
                        f7 = 1.0f;
                        i5 = 8;
                        i6 = -1;
                        i7 = 7;
                        canvas2.drawCircle(i2, i, f - an.M(1.5f), paint);
                    }
                    K.setColor(ord.u0(this.r, this.H));
                    i8 = this.C;
                    if (i8 != i6 || i8 == i7 || i8 == i5 || i8 == 9 || i8 == 10 || i8 == 14) {
                        paint2 = paint;
                        i9 = 6;
                    } else {
                        if (i8 != 12 && i8 != 13) {
                            if (i8 == 0 || i8 == 11) {
                                paint2 = paint;
                                i9 = 6;
                                canvas2.drawCircle(i2, i, f, paint2);
                            } else {
                                float f15 = i2;
                                float f16 = i;
                                RectF rectF2 = this.c;
                                rectF2.set(f15 - f2, f16 - f2, f15 + f2, f16 + f2);
                                int i25 = this.C;
                                if (i25 == 6) {
                                    i14 = (int) ((-360.0f) * f4);
                                    i15 = i4;
                                } else if (i25 == 1) {
                                    i14 = (int) ((-270.0f) * f4);
                                    i15 = -90;
                                } else {
                                    i14 = (int) (270.0f * f4);
                                    if (qo6.a0) {
                                        i14 = -i14;
                                    }
                                    i15 = 90;
                                }
                                if (i25 == 6) {
                                    int u0 = ord.u0(this.u, this.H);
                                    int alpha = Color.alpha(u0);
                                    paint.setColor(u0);
                                    paint.setAlpha((int) (alpha * f4));
                                    int i26 = i14;
                                    float f17 = i26;
                                    i16 = i26;
                                    rectF = rectF2;
                                    i17 = i15;
                                    i9 = 6;
                                    canvas2.drawArc(rectF, i15, f17, false, paint);
                                    int u02 = ord.u0(ord.R9, this.H);
                                    int alpha2 = Color.alpha(u02);
                                    paint.setColor(u02);
                                    paint.setAlpha((int) (alpha2 * f4));
                                } else {
                                    i9 = 6;
                                    i16 = i14;
                                    rectF = rectF2;
                                    i17 = i15;
                                }
                                canvas2 = canvas;
                                canvas2.drawArc(rectF, i17, i16, false, paint);
                                paint2 = paint;
                            }
                            if (f3 > f5) {
                                float f18 = f4 < 0.5f ? 0.0f : (f4 - 0.5f) / 0.5f;
                                int i27 = this.C;
                                if (i27 == 9) {
                                    K.setColor(ord.u0(this.t, this.H));
                                } else if (i27 == 11 || i27 == i9 || i27 == 7 || i27 == 10 || ((!this.z && this.s >= 0) || i27 == 14)) {
                                    K.setColor(ord.u0(this.s, this.H));
                                } else {
                                    int i28 = this.x;
                                    Paint paint5 = K;
                                    if (i28 != 0) {
                                        paint5.setColor(i28);
                                    } else {
                                        paint5.setColor(ord.u0(this.k ? ord.c7 : ord.d7, this.H));
                                    }
                                }
                                if (this.n) {
                                    K.setColor(paint2.getColor());
                                } else if (this.h < f7) {
                                    K.setColor(gr2.f(this.h, paint2.getColor(), K.getColor()));
                                }
                                boolean z3 = this.y;
                                Paint paint6 = this.d;
                                if (z3 || (i13 = this.r) < 0) {
                                    paint6.setColor(ord.u0(ord.e7, this.H));
                                } else {
                                    paint6.setColor(ord.u0(i13, this.H));
                                }
                                if (this.h < f7 && ord.I.o()) {
                                    paint6.setColor(gr2.f(this.h, K.getColor(), paint6.getColor()));
                                }
                                if (this.C != -1) {
                                    float M3 = an.M(this.D) / f6;
                                    int save = canvas2.save();
                                    canvas2.translate(i2 - M3, i - M3);
                                    int i29 = f3 < f7 ? 1 : i4;
                                    if (i29 != 0) {
                                        i12 = save;
                                        canvas2.saveLayerAlpha(-an.M(f7), -an.M(f7), an.M(this.D + f7), an.M(this.D + f7), e38.d4, 31);
                                    } else {
                                        i12 = save;
                                    }
                                    Paint paint7 = (Paint) this.I.k(null);
                                    int i30 = this.C;
                                    if (i30 == 12 || i30 == 13) {
                                        canvas2 = canvas;
                                        int alpha3 = paint7.getAlpha();
                                        paint7.setAlpha((int) (f3 * 255.0f));
                                        canvas2.drawCircle(M3, M3, f * f3, paint7);
                                        if (paint7 != K) {
                                            paint7.setAlpha(alpha3);
                                        }
                                    } else if (this.v > 0.0f) {
                                        float M4 = f - an.M(0.5f);
                                        float V12 = an.V1(M4, this.v, this.w);
                                        float f19 = M3 - M4;
                                        float f20 = M3 + M4;
                                        canvas.drawRoundRect(f19, f19, f20, f20, V12, V12, paint7);
                                        float f21 = (f7 - f3) * M4;
                                        float V13 = an.V1(f21, this.v, this.w);
                                        if (i29 == 0 || f21 <= 0.0f) {
                                            canvas2 = canvas;
                                        } else {
                                            float f22 = M3 - f21;
                                            float f23 = M3 + f21;
                                            canvas2 = canvas;
                                            canvas2.drawRoundRect(f22, f22, f23, f23, V13, V13, ord.ym);
                                        }
                                    } else {
                                        canvas2 = canvas;
                                        float strokeWidth = f + (this.B != 0 ? paint2.getStrokeWidth() / f6 : -an.M(0.5f));
                                        canvas2.drawCircle(M3, M3, strokeWidth, paint7);
                                        float f24 = (f7 - f3) * strokeWidth;
                                        if (i29 != 0 && f24 > 0.0f) {
                                            canvas2.drawCircle(M3, M3, f24, ord.ym);
                                        }
                                    }
                                    canvas2.restoreToCount(i12);
                                }
                                if (this.n) {
                                    if (L == null) {
                                        Paint paint8 = new Paint(1);
                                        L = paint8;
                                        paint8.setStyle(Paint.Style.STROKE);
                                        L.setStrokeCap(Paint.Cap.ROUND);
                                        L.setStrokeJoin(Paint.Join.ROUND);
                                        Paint paint9 = L;
                                        float M5 = an.M(0.66f);
                                        float M6 = an.M(4.0f);
                                        float[] fArr = new float[2];
                                        fArr[i4] = M5;
                                        fArr[1] = M6;
                                        paint9.setPathEffect(new DashPathEffect(fArr, 0.0f));
                                    }
                                    L.setStrokeWidth(an.M(1.66f));
                                    L.setColor(ord.u0(ord.G6, this.H));
                                    canvas2.drawCircle(i2, i, an.M(9.0f), L);
                                } else if (f18 != 0.0f) {
                                    if (this.E != null) {
                                        if (this.g == null) {
                                            i11 = 1;
                                            TextPaint textPaint = new TextPaint(1);
                                            this.g = textPaint;
                                            textPaint.setTypeface(an.o());
                                        } else {
                                            i11 = 1;
                                        }
                                        int length = this.E.length();
                                        if (length == 0 || length == i11 || length == 2) {
                                            f8 = 14.0f;
                                            f9 = 18.0f;
                                        } else if (length != 3) {
                                            f8 = 8.0f;
                                            f9 = 15.75f;
                                        } else {
                                            f9 = 16.5f;
                                            f8 = 10.0f;
                                        }
                                        this.g.setTextSize(an.M(f8));
                                        this.g.setColor(ord.u0(this.r, this.H));
                                        canvas2.save();
                                        float f25 = i2;
                                        canvas2.scale(f18, f7, f25, i);
                                        String str = this.E;
                                        canvas2.drawText(str, f25 - (this.g.measureText(str) / f6), an.M(f9), this.g);
                                        canvas2.restore();
                                    } else {
                                        float f26 = f7;
                                        this.j.reset();
                                        int i31 = this.C;
                                        float f27 = i31 == -1 ? 1.4f : i31 == 5 ? 0.8f : f26;
                                        float M7 = an.M(9.0f * f27) * f18;
                                        float M8 = an.M(f27 * 4.0f) * f18;
                                        int M9 = i2 - an.M(1.5f);
                                        int M10 = an.M(4.0f) + i;
                                        float sqrt = (float) Math.sqrt((M8 * M8) / f6);
                                        float f28 = M9;
                                        float f29 = M10;
                                        this.j.moveTo(f28 - sqrt, f29 - sqrt);
                                        this.j.lineTo(f28, f29);
                                        float sqrt2 = (float) Math.sqrt((M7 * M7) / f6);
                                        this.j.lineTo(f28 + sqrt2, f29 - sqrt2);
                                        if (z || this.e != f26) {
                                            canvas2.save();
                                            float f30 = this.e;
                                            canvas2.scale(f30, f30, i2, i);
                                            i10 = 1;
                                        } else {
                                            i10 = i4;
                                        }
                                        canvas2.drawPath(this.j, paint6);
                                        if (i10 != 0) {
                                            canvas2.restore();
                                        }
                                    }
                                }
                            }
                            if (z) {
                                canvas2.restore();
                                return;
                            }
                            return;
                        }
                        paint2 = paint;
                        i9 = 6;
                        paint2.setStyle(Paint.Style.FILL);
                        vg7 vg7Var = this.G;
                        if (vg7Var == null || !vg7Var.l()) {
                            paint2.setShader(null);
                        } else {
                            vg7 vg7Var2 = this.G;
                            Shader shader = vg7Var2.a;
                            Matrix matrix = vg7Var2.k;
                            matrix.reset();
                            this.G.a();
                            matrix.postTranslate(f5, (-this.G.r) + rect.top);
                            shader.setLocalMatrix(matrix);
                            paint2.setShader(shader);
                        }
                        canvas2.drawCircle(i2, i, (f - an.M(f7)) * this.m, paint2);
                        paint2.setStyle(Paint.Style.STROKE);
                    }
                    f5 = 0.0f;
                    if (f3 > f5) {
                    }
                    if (z) {
                    }
                } else if (i18 == 6 || i18 == 7) {
                    float f31 = i2;
                    float f32 = i;
                    canvas2.drawCircle(f31, f32, f - an.M(1.0f), K);
                    canvas2.drawCircle(f31, f32, f - an.M(1.5f), paint3);
                } else {
                    canvas2.drawCircle(i2, i, f, K);
                }
            }
            paint = paint3;
            i4 = 0;
            f7 = 1.0f;
            i5 = 8;
            i6 = -1;
            i7 = 7;
            K.setColor(ord.u0(this.r, this.H));
            i8 = this.C;
            if (i8 != i6) {
            }
            paint2 = paint;
            i9 = 6;
            f5 = 0.0f;
            if (f3 > f5) {
            }
            if (z) {
            }
        }
        f = M;
        f2 = f;
        if (!this.n) {
        }
        if (f10 < 0.5f) {
        }
        Rect rect22 = this.b;
        int centerX2 = rect22.centerX();
        int centerY2 = rect22.centerY();
        if (this.i) {
        }
        if (z) {
        }
        i3 = this.s;
        boolean z22 = this.z;
        Paint paint32 = this.f;
        if (i3 < 0) {
        }
        if (this.z) {
            if (i18 != 8) {
            }
            if (this.v <= f5) {
            }
            K.setColor(ord.u0(this.r, this.H));
            i8 = this.C;
            if (i8 != i6) {
            }
            paint2 = paint;
            i9 = 6;
            f5 = 0.0f;
            if (f3 > f5) {
            }
            if (z) {
            }
        }
        paint = paint32;
        i4 = 0;
        f7 = 1.0f;
        i5 = 8;
        i6 = -1;
        i7 = 7;
        K.setColor(ord.u0(this.r, this.H));
        i8 = this.C;
        if (i8 != i6) {
        }
        paint2 = paint;
        i9 = 6;
        f5 = 0.0f;
        if (f3 > f5) {
        }
        if (z) {
        }
    }

    public final void b() {
        View view = this.a;
        if (view == null) {
            return;
        }
        if (view.getParent() != null) {
            ((View) this.a.getParent()).invalidate();
        }
        this.a.invalidate();
    }

    public final void c(float f) {
        if (this.m == f) {
            return;
        }
        this.m = f;
        b();
    }

    public final void d(int i) {
        if (this.C == i) {
            return;
        }
        this.C = i;
        Paint paint = this.f;
        if (i == 12 || i == 13) {
            paint.setStrokeWidth(an.M(1.0f));
        } else if (i == 4 || i == 5) {
            paint.setStrokeWidth(an.M(1.9f));
            if (i == 5) {
                this.d.setStrokeWidth(an.M(1.5f));
            }
        } else if (i == 3) {
            paint.setStrokeWidth(an.M(3.0f));
        } else if (i != 0) {
            paint.setStrokeWidth(an.M(1.5f));
        }
        b();
    }

    public final void e(int i, int i2, int i3, int i4) {
        int i5 = i3 + i;
        int i6 = i4 + i2;
        Rect rect = this.b;
        if (rect.left == i && rect.top == i2 && rect.right == i5 && rect.bottom == i6) {
            return;
        }
        rect.left = i;
        rect.top = i2;
        rect.right = i5;
        rect.bottom = i6;
        b();
    }

    public final void f(int i, boolean z, boolean z2) {
        if (i >= 0) {
            String valueOf = String.valueOf(i + 1);
            String str = this.E;
            if (str == null || !str.equals(valueOf)) {
                this.E = valueOf;
                b();
            }
        }
        if (z == this.q) {
            return;
        }
        this.q = z;
        if (!this.l || !z2) {
            ObjectAnimator objectAnimator = this.p;
            if (objectAnimator != null) {
                objectAnimator.cancel();
                this.p = null;
            }
            setProgress(z ? 1.0f : 0.0f);
            return;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "progress", z ? 1.0f : 0.0f);
        this.p = ofFloat;
        ofFloat.addListener(new qi2((Object) this, (byte) 3));
        this.p.setInterpolator(d93.g);
        this.p.setDuration(this.J);
        this.p.start();
    }

    public final void g(boolean z, boolean z2) {
        f(-1, z, z2);
    }

    public float getProgress() {
        return this.o;
    }

    public final void h(int i, int i2, int i3) {
        if (this.s == i && this.t == i2 && this.r == i3) {
            return;
        }
        this.s = i;
        this.t = i2;
        this.r = i3;
        b();
    }

    public final void i(float f) {
        if (this.v == f) {
            return;
        }
        this.v = f;
        b();
    }

    public final void j(boolean z) {
        if (this.i == z) {
            return;
        }
        this.i = z;
        this.d.setXfermode(z ? new PorterDuffXfermode(PorterDuff.Mode.CLEAR) : null);
        b();
    }

    public final void k(boolean z) {
        if (this.z == z) {
            return;
        }
        this.z = z;
        b();
    }

    public final void l(float f) {
        if (this.D == f) {
            return;
        }
        this.D = f;
        b();
    }

    public void setProgress(float f) {
        if (this.o != f) {
            this.o = f;
            b();
            xk2 xk2Var = this.F;
            if (xk2Var != null) {
                xk2Var.f();
            }
        }
    }
}
