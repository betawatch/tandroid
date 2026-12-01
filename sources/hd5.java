// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hd5 extends nrc {
    public float h0;
    public final /* synthetic */ yd2 i0;
    public final /* synthetic */ ne5 j0;
    public final /* synthetic */ TextPaint k0;
    public final /* synthetic */ StaticLayout l0;
    public final /* synthetic */ TextPaint m0;
    public final /* synthetic */ String n0;
    public final /* synthetic */ float o0;
    public final /* synthetic */ StaticLayout p0;
    public final /* synthetic */ jc5 q0;
    public final /* synthetic */ String r0;
    public final /* synthetic */ float s0;
    public final /* synthetic */ ld5 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd5(ld5 ld5Var, Context context, yd2 yd2Var, ne5 ne5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, jc5 jc5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = ld5Var;
        this.i0 = yd2Var;
        this.j0 = ne5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = jc5Var;
        this.r0 = str2;
        this.s0 = f2;
    }

    @Override // nrc
    public final void a() {
        super.a();
        this.h0 = this.t0.w0;
    }

    @Override // nrc
    public final void b() {
        int i;
        zd2 zd2Var;
        invalidate();
        ld5 ld5Var = this.t0;
        boolean z = ld5Var.s0;
        mrc mrcVar = this.d;
        if (!z && mrcVar.getAlpha() != 1.0f) {
            mrcVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = ld5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = ld5Var.x0.getAlpha();
            ImageView imageView2 = ld5Var.x0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new gd5((Object) this, (byte) 0)).start();
            } else if (imageView2.getParent() != null) {
                ld5Var.a.removeView(ld5Var.x0);
            }
        }
        int i2 = mrcVar.f;
        if (i2 == 0 || (i = mrcVar.e) == 0 || (zd2Var = ld5Var.x) == null) {
            return;
        }
        zd2Var.a(i, i2, this.i0);
    }

    @Override // nrc, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int i;
        float f4;
        int i2;
        float f5;
        float f6;
        float f7;
        ld5 ld5Var = this.t0;
        i53 i53Var = ld5Var.u0;
        Drawable drawable = ld5Var.v0;
        hd5 hd5Var = ld5Var.a;
        ImageReceiver imageReceiver = ld5Var.l0;
        qx0 qx0Var = ld5Var.O;
        mrc mrcVar = this.d;
        boolean z = mrcVar.c.P;
        TextPaint textPaint = this.k0;
        yd2 yd2Var = this.i0;
        ne5 ne5Var = this.j0;
        if (!z || (!(mrcVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || ld5Var.s0)) {
            float f8 = ld5Var.k0;
            if (f8 != 1.0f) {
                float f9 = f8 + 0.10666667f;
                ld5Var.k0 = f9;
                if (f9 > 1.0f) {
                    ld5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (ld5Var.q0 != null) {
                canvas.save();
                float f10 = this.a0;
                canvas.scale(f10, f10, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (ld5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    ld5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(ld5Var.q0, (getMeasuredWidth() - ld5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - ld5Var.q0.getHeight()) / 2.0f, ld5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(ld5Var.k0);
                imageReceiver.h(canvas, null);
            }
            zd2 zd2Var = ld5Var.x;
            if (zd2Var == yd2Var.z) {
                if (ld5Var.b || !ne5Var.b) {
                    float M = gl.M(48.0f);
                    textPaint.setAlpha(nr7.d4);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (gl.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + gl.M(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (qx0Var.getVisibility() != 4) {
                    qx0Var.setVisibility(4);
                }
            } else if (zd2Var.b && zd2Var.a.self) {
                if (qx0Var.getVisibility() != 0) {
                    qx0Var.setVisibility(0);
                    qx0Var.setScaleX(1.0f);
                    qx0Var.setScaleY(1.0f);
                }
                float f11 = ld5Var.y0 ? f2 : ne5Var.c;
                int M2 = gl.M(33.0f);
                if (ld5Var.r || ld5Var.b) {
                    f3 = 400.0f;
                    i = (int) et2.i(gl.M(39.0f), ne5Var.c, gl.M(10.0f), M2);
                } else {
                    f3 = 400.0f;
                    i = (int) ((Math.max(1.0f - ne5Var.c, (ld5Var.h || ld5Var.f) ? ne5Var.n : f2) * gl.M(10.0f)) + M2);
                }
                int measuredWidth = (getMeasuredWidth() - i) / 2;
                boolean z2 = ld5Var.h;
                float f12 = (z2 || ld5Var.f) ? ne5Var.n : f2;
                if (ld5Var.b) {
                    f4 = f11;
                } else {
                    f11 = ld5Var.r ? ne5Var.c : f12;
                    f4 = (z2 || ld5Var.f) ? ne5Var.n : ne5Var.c;
                }
                float f13 = f11;
                int M3 = (int) ((gl.M(17.0f) * f4) + ((((getMeasuredHeight() - i) / 2) - gl.M(28.0f)) - (((((ld5Var.b || ld5Var.r) ? ne5Var.c : f2) * gl.M(74.0f)) + gl.M(17.0f)) * f13)));
                int i3 = M3 + i;
                drawable.setBounds(measuredWidth, M3, measuredWidth + i, i3);
                drawable.draw(canvas);
                float f14 = ne5Var.c;
                if (f14 > f2 || f12 > f2) {
                    float max = Math.max(f14, f12) * f13;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (ld5Var.r || ld5Var.b) {
                        qx0Var.setAlpha((1.0f - f12) * max);
                    } else {
                        qx0Var.setAlpha(0.0f);
                    }
                    i2 = i3;
                    canvas.drawText(this.n0, (i / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), gl.M(32.0f) + i3, textPaint2);
                } else {
                    qx0Var.setAlpha(f2);
                    i2 = i3;
                }
                qx0Var.setTranslationY(((gl.M(72.0f) + i2) + ld5Var.p0) - this.O);
                qx0Var.setTranslationX(((getMeasuredWidth() - qx0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (ne5Var.c < 1.0f && f12 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(r4, f12)) * 255.0d));
                    canvas.save();
                    canvas.translate((i / 2.0f) + (measuredWidth - (gl.M(f3) / 2.0f)), gl.M(10.0f) + i2);
                    this.p0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (qx0Var.getVisibility() != 4) {
                    qx0Var.setVisibility(4);
                }
                te1 te1Var = this.q0.f4;
                Paint paint2 = te1Var.c;
                Matrix matrix = te1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = te1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f15 = (j2 / 500.0f) + te1Var.g;
                        te1Var.g = f15;
                        if (f15 > 4.0f) {
                            te1Var.g = 0.0f;
                            dl8 dl8Var = te1Var.p;
                            if (dl8Var != null) {
                                dl8Var.run();
                            }
                        }
                        te1Var.h = currentTimeMillis;
                    }
                } else {
                    te1Var.h = currentTimeMillis;
                }
                float f16 = te1Var.g;
                if (f16 <= 1.0f) {
                    int i4 = te1Var.f;
                    matrix.setTranslate((((i4 + (r10 << 1)) * f16) - te1Var.e) - ld5Var.getX(), 0.0f);
                    te1Var.b.setLocalMatrix(matrix);
                    te1Var.d.setLocalMatrix(matrix);
                    RectF rectF = gl.P;
                    rectF.set(hd5Var.P, hd5Var.O, hd5Var.getMeasuredWidth() - hd5Var.P, hd5Var.getMeasuredHeight() - hd5Var.O);
                    canvas.drawRect(rectF, te1Var.a);
                    if (te1Var.k) {
                        if (te1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f17 = hd5Var.b;
                        canvas.drawRoundRect(rectF, f17, f17, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = ld5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            ld5Var.x0.setScaleX(hd5Var.d.getScaleX());
            ld5Var.x0.setScaleY(hd5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.O) - gl.M(80.0f);
        if (ld5Var.x != yd2Var.z) {
            canvas.save();
            if ((ld5Var.b || ld5Var.r) && !jc5.q5 && !jc5.r5) {
                measuredHeight = sw6.B(1.0f, ne5Var.a0, gl.M(90.0f) * ne5Var.c, measuredHeight);
            }
            f5 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(ld5Var.E);
            canvas.restore();
        } else {
            f5 = 0.0f;
        }
        boolean z3 = ld5Var.s0;
        float f18 = ld5Var.t0;
        if (z3) {
            f6 = 1.0f;
            if (f18 != 1.0f) {
                float f19 = f18 + 0.064f;
                ld5Var.t0 = f19;
                if (f19 > 1.0f) {
                    ld5Var.t0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else {
            if (f18 == f5) {
                return;
            }
            if (f18 != f5) {
                float f20 = f18 - 0.064f;
                ld5Var.t0 = f20;
                if (f20 < f5) {
                    ld5Var.t0 = f5;
                } else {
                    invalidate();
                }
            }
            f6 = 1.0f;
        }
        float f21 = ld5Var.t0;
        if (this.c0 != null) {
            float f22 = this.h0;
            float f23 = this.e0;
            f7 = (ld5Var.w0 * f23) + ((f6 - f23) * f22);
        } else {
            f7 = ld5Var.w0;
        }
        float f24 = f21 * f7;
        if (f24 > 0.0f) {
            float M4 = gl.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - M4) / 2.0f;
            if (ld5Var.x == yd2Var.z) {
                measuredHeight2 -= M4 / 2.5f;
            }
            RectF rectF2 = gl.P;
            float f25 = measuredHeight2 + M4;
            rectF2.set((int) measuredWidth2, (int) measuredHeight2, (int) (measuredWidth2 + M4), (int) f25);
            if (f24 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f24 * f), 31);
            } else {
                canvas.save();
            }
            i53Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            i53Var.draw(canvas);
            canvas.restore();
            float f26 = f24 * ne5Var.c;
            if (f26 <= 0.0f || ld5Var.x == yd2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f26 * f));
            canvas.drawText(this.r0, (M4 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f25 + gl.M(16.0f), textPaint);
        }
    }

    @Override // nrc, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ld5 ld5Var = this.t0;
        if (!ld5Var.j0 || view != ld5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = ld5Var.e0;
        canvas.scale(f, f, ld5Var.f0, ld5Var.g0);
        canvas.translate(ld5Var.h0, ld5Var.i0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // nrc
    public final void e() {
        super.e();
        ld5 ld5Var = this.t0;
        hd5 hd5Var = ld5Var.a;
        ImageView imageView = ld5Var.x0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        ld5Var.x0.getLayoutParams().width = hd5Var.d.getMeasuredWidth();
        ld5Var.x0.getLayoutParams().height = hd5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        ld5 ld5Var = this.t0;
        ld5Var.Q = true;
        ld5Var.invalidate();
        ld5Var.Q = false;
    }

    @Override // nrc, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        zd2 zd2Var;
        ld5 ld5Var = this.t0;
        hd5 hd5Var = ld5Var.a;
        boolean z2 = ld5Var.w;
        mrc mrcVar = this.d;
        if (z2 && ld5Var.R && mrcVar.f != 0 && mrcVar.e != 0) {
            if (ld5Var.h) {
                hd5Var.b0 = (byte) 1;
            } else if (ld5Var.b) {
                hd5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                hd5Var.b0 = (byte) 0;
            } else if (ld5Var.x.b) {
                hd5Var.b0 = (byte) 1;
            } else {
                hd5Var.b0 = (byte) 2;
            }
            ld5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = mrcVar.f;
        if (i6 == 0 || (i5 = mrcVar.e) == 0 || (zd2Var = ld5Var.x) == null) {
            return;
        }
        zd2Var.a(i5, i6, this.i0);
    }

    @Override // nrc, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
