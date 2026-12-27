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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lm5 extends xse {
    public float k0;
    public final /* synthetic */ wg2 l0;
    public final /* synthetic */ qn5 m0;
    public final /* synthetic */ TextPaint n0;
    public final /* synthetic */ StaticLayout o0;
    public final /* synthetic */ TextPaint p0;
    public final /* synthetic */ String q0;
    public final /* synthetic */ float r0;
    public final /* synthetic */ StaticLayout s0;
    public final /* synthetic */ pl5 t0;
    public final /* synthetic */ String u0;
    public final /* synthetic */ float v0;
    public final /* synthetic */ pm5 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lm5(pm5 pm5Var, Context context, wg2 wg2Var, qn5 qn5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, pl5 pl5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.w0 = pm5Var;
        this.l0 = wg2Var;
        this.m0 = qn5Var;
        this.n0 = textPaint;
        this.o0 = staticLayout;
        this.p0 = textPaint2;
        this.q0 = str;
        this.r0 = f;
        this.s0 = staticLayout2;
        this.t0 = pl5Var;
        this.u0 = str2;
        this.v0 = f2;
    }

    @Override // xse
    public final void a() {
        super.a();
        this.k0 = this.w0.z0;
    }

    @Override // xse
    public final void b() {
        int i;
        xg2 xg2Var;
        invalidate();
        pm5 pm5Var = this.w0;
        boolean z = pm5Var.v0;
        wse wseVar = this.d;
        if (!z && wseVar.getAlpha() != 1.0f) {
            wseVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = pm5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = pm5Var.A0.getAlpha();
            ImageView imageView2 = pm5Var.A0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new jo4((Object) this, (byte) 10)).start();
            } else if (imageView2.getParent() != null) {
                pm5Var.a.removeView(pm5Var.A0);
            }
        }
        int i2 = wseVar.f;
        if (i2 == 0 || (i = wseVar.e) == 0 || (xg2Var = pm5Var.x) == null) {
            return;
        }
        xg2Var.a(i, i2, this.l0);
    }

    @Override // xse, android.view.ViewGroup, android.view.View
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
        pm5 pm5Var = this.w0;
        v83 v83Var = pm5Var.x0;
        Drawable drawable = pm5Var.y0;
        lm5 lm5Var = pm5Var.a;
        ImageReceiver imageReceiver = pm5Var.o0;
        vz0 vz0Var = pm5Var.R;
        wse wseVar = this.d;
        boolean z = wseVar.c.S;
        TextPaint textPaint = this.n0;
        wg2 wg2Var = this.l0;
        qn5 qn5Var = this.m0;
        if (!z || (!(wseVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || pm5Var.v0)) {
            float f8 = pm5Var.n0;
            if (f8 != 1.0f) {
                float f9 = f8 + 0.10666667f;
                pm5Var.n0 = f9;
                if (f9 > 1.0f) {
                    pm5Var.n0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (pm5Var.t0 != null) {
                canvas.save();
                float f10 = this.d0;
                canvas.scale(f10, f10, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (pm5Var.u0 == null) {
                    Paint paint = new Paint(1);
                    pm5Var.u0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(pm5Var.t0, (getMeasuredWidth() - pm5Var.t0.getWidth()) / 2.0f, (getMeasuredHeight() - pm5Var.t0.getHeight()) / 2.0f, pm5Var.u0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.h0(this.S, this.R, getMeasuredWidth() - (this.S * 2.0f), getMeasuredHeight() - (this.R * 2.0f));
                imageReceiver.setAlpha(pm5Var.n0);
                imageReceiver.g(canvas);
            }
            xg2 xg2Var = pm5Var.x;
            if (xg2Var == wg2Var.z) {
                if (pm5Var.b || !qn5Var.b) {
                    float M = an.M(48.0f);
                    textPaint.setAlpha(e38.d4);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (an.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + an.M(10.0f));
                    this.o0.draw(canvas);
                    canvas.restore();
                }
                if (vz0Var.getVisibility() != 4) {
                    vz0Var.setVisibility(4);
                }
            } else if (xg2Var.b && xg2Var.a.self) {
                if (vz0Var.getVisibility() != 0) {
                    vz0Var.setVisibility(0);
                    vz0Var.setScaleX(1.0f);
                    vz0Var.setScaleY(1.0f);
                }
                float f11 = pm5Var.B0 ? f2 : qn5Var.c;
                int M2 = an.M(33.0f);
                if (pm5Var.r || pm5Var.b) {
                    f3 = 400.0f;
                    i = (int) sw2.i(an.M(39.0f), qn5Var.c, an.M(10.0f), M2);
                } else {
                    f3 = 400.0f;
                    i = (int) ((Math.max(1.0f - qn5Var.c, (pm5Var.h || pm5Var.f) ? qn5Var.n : f2) * an.M(10.0f)) + M2);
                }
                int measuredWidth = (getMeasuredWidth() - i) / 2;
                boolean z2 = pm5Var.h;
                float f12 = (z2 || pm5Var.f) ? qn5Var.n : f2;
                if (pm5Var.b) {
                    f4 = f11;
                } else {
                    f11 = pm5Var.r ? qn5Var.c : f12;
                    f4 = (z2 || pm5Var.f) ? qn5Var.n : qn5Var.c;
                }
                float f13 = f11;
                int M3 = (int) ((an.M(17.0f) * f4) + ((((getMeasuredHeight() - i) / 2) - an.M(28.0f)) - (((((pm5Var.b || pm5Var.r) ? qn5Var.c : f2) * an.M(74.0f)) + an.M(17.0f)) * f13)));
                int i3 = M3 + i;
                drawable.setBounds(measuredWidth, M3, measuredWidth + i, i3);
                drawable.draw(canvas);
                float f14 = qn5Var.c;
                if (f14 > f2 || f12 > f2) {
                    float max = Math.max(f14, f12) * f13;
                    TextPaint textPaint2 = this.p0;
                    textPaint2.setAlpha((int) (max * f));
                    if (pm5Var.r || pm5Var.b) {
                        vz0Var.setAlpha((1.0f - f12) * max);
                    } else {
                        vz0Var.setAlpha(0.0f);
                    }
                    i2 = i3;
                    canvas.drawText(this.q0, (i / 2.0f) + (measuredWidth - (this.r0 / 2.0f)), an.M(32.0f) + i3, textPaint2);
                } else {
                    vz0Var.setAlpha(f2);
                    i2 = i3;
                }
                vz0Var.setTranslationY(((an.M(72.0f) + i2) + pm5Var.s0) - this.R);
                vz0Var.setTranslationX(((getMeasuredWidth() - vz0Var.getMeasuredWidth()) / 2.0f) - this.S);
                if (qn5Var.c < 1.0f && f12 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(r4, f12)) * 255.0d));
                    canvas.save();
                    canvas.translate((i / 2.0f) + (measuredWidth - (an.M(f3) / 2.0f)), an.M(10.0f) + i2);
                    this.s0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (vz0Var.getVisibility() != 4) {
                    vz0Var.setVisibility(4);
                }
                dh1 dh1Var = this.t0.i4;
                Paint paint2 = dh1Var.c;
                Matrix matrix = dh1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = dh1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f15 = (j2 / 500.0f) + dh1Var.g;
                        dh1Var.g = f15;
                        if (f15 > 4.0f) {
                            dh1Var.g = 0.0f;
                            k19 k19Var = dh1Var.p;
                            if (k19Var != null) {
                                k19Var.run();
                            }
                        }
                        dh1Var.h = currentTimeMillis;
                    }
                } else {
                    dh1Var.h = currentTimeMillis;
                }
                float f16 = dh1Var.g;
                if (f16 <= 1.0f) {
                    int i4 = dh1Var.f;
                    matrix.setTranslate((((i4 + (r10 << 1)) * f16) - dh1Var.e) - pm5Var.getX(), 0.0f);
                    dh1Var.b.setLocalMatrix(matrix);
                    dh1Var.d.setLocalMatrix(matrix);
                    RectF rectF = an.P;
                    rectF.set(lm5Var.S, lm5Var.R, lm5Var.getMeasuredWidth() - lm5Var.S, lm5Var.getMeasuredHeight() - lm5Var.R);
                    canvas.drawRect(rectF, dh1Var.a);
                    if (dh1Var.k) {
                        if (dh1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f17 = lm5Var.b;
                        canvas.drawRoundRect(rectF, f17, f17, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = pm5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            pm5Var.A0.setScaleX(lm5Var.d.getScaleX());
            pm5Var.A0.setScaleY(lm5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.R) - an.M(80.0f);
        if (pm5Var.x != wg2Var.z) {
            canvas.save();
            if ((pm5Var.b || pm5Var.r) && !pl5.t5 && !pl5.u5) {
                measuredHeight = de9.d(1.0f, qn5Var.d0, an.M(90.0f) * qn5Var.c, measuredHeight);
            }
            f5 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(pm5Var.H);
            canvas.restore();
        } else {
            f5 = 0.0f;
        }
        boolean z3 = pm5Var.v0;
        float f18 = pm5Var.w0;
        if (z3) {
            f6 = 1.0f;
            if (f18 != 1.0f) {
                float f19 = f18 + 0.064f;
                pm5Var.w0 = f19;
                if (f19 > 1.0f) {
                    pm5Var.w0 = 1.0f;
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
                pm5Var.w0 = f20;
                if (f20 < f5) {
                    pm5Var.w0 = f5;
                } else {
                    invalidate();
                }
            }
            f6 = 1.0f;
        }
        float f21 = pm5Var.w0;
        if (this.f0 != null) {
            float f22 = this.k0;
            float f23 = this.h0;
            f7 = (pm5Var.z0 * f23) + ((f6 - f23) * f22);
        } else {
            f7 = pm5Var.z0;
        }
        float f24 = f21 * f7;
        if (f24 > 0.0f) {
            float M4 = an.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - M4) / 2.0f;
            if (pm5Var.x == wg2Var.z) {
                measuredHeight2 -= M4 / 2.5f;
            }
            RectF rectF2 = an.P;
            float f25 = measuredHeight2 + M4;
            rectF2.set((int) measuredWidth2, (int) measuredHeight2, (int) (measuredWidth2 + M4), (int) f25);
            if (f24 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f24 * f), 31);
            } else {
                canvas.save();
            }
            v83Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            v83Var.draw(canvas);
            canvas.restore();
            float f26 = f24 * qn5Var.c;
            if (f26 <= 0.0f || pm5Var.x == wg2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f26 * f));
            canvas.drawText(this.u0, (M4 / 2.0f) + (measuredWidth2 - (this.v0 / 2.0f)), f25 + an.M(16.0f), textPaint);
        }
    }

    @Override // xse, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pm5 pm5Var = this.w0;
        if (!pm5Var.m0 || view != pm5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = pm5Var.h0;
        canvas.scale(f, f, pm5Var.i0, pm5Var.j0);
        canvas.translate(pm5Var.k0, pm5Var.l0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // xse
    public final void e() {
        super.e();
        pm5 pm5Var = this.w0;
        lm5 lm5Var = pm5Var.a;
        ImageView imageView = pm5Var.A0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        pm5Var.A0.getLayoutParams().width = lm5Var.d.getMeasuredWidth();
        pm5Var.A0.getLayoutParams().height = lm5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        pm5 pm5Var = this.w0;
        pm5Var.T = true;
        pm5Var.invalidate();
        pm5Var.T = false;
    }

    @Override // xse, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        xg2 xg2Var;
        pm5 pm5Var = this.w0;
        lm5 lm5Var = pm5Var.a;
        boolean z2 = pm5Var.w;
        wse wseVar = this.d;
        if (z2 && pm5Var.U && wseVar.f != 0 && wseVar.e != 0) {
            if (pm5Var.h) {
                lm5Var.e0 = (byte) 1;
            } else if (pm5Var.b) {
                lm5Var.e0 = (byte) 1;
            } else if (this.m0.b) {
                lm5Var.e0 = (byte) 0;
            } else if (pm5Var.x.b) {
                lm5Var.e0 = (byte) 1;
            } else {
                lm5Var.e0 = (byte) 2;
            }
            pm5Var.U = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = wseVar.f;
        if (i6 == 0 || (i5 = wseVar.e) == 0 || (xg2Var = pm5Var.x) == null) {
            return;
        }
        xg2Var.a(i5, i6, this.l0);
    }

    @Override // xse, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.w0.requestLayout();
        super.requestLayout();
    }
}
