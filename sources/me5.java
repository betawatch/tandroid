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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class me5 extends hvf {
    public float k0;
    public final /* synthetic */ ed2 l0;
    public final /* synthetic */ jf5 m0;
    public final /* synthetic */ TextPaint n0;
    public final /* synthetic */ StaticLayout o0;
    public final /* synthetic */ TextPaint p0;
    public final /* synthetic */ String q0;
    public final /* synthetic */ float r0;
    public final /* synthetic */ StaticLayout s0;
    public final /* synthetic */ rd5 t0;
    public final /* synthetic */ String u0;
    public final /* synthetic */ float v0;
    public final /* synthetic */ qe5 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me5(qe5 qe5Var, Context context, ed2 ed2Var, jf5 jf5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, rd5 rd5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.w0 = qe5Var;
        this.l0 = ed2Var;
        this.m0 = jf5Var;
        this.n0 = textPaint;
        this.o0 = staticLayout;
        this.p0 = textPaint2;
        this.q0 = str;
        this.r0 = f;
        this.s0 = staticLayout2;
        this.t0 = rd5Var;
        this.u0 = str2;
        this.v0 = f2;
    }

    @Override // hvf
    public final void a() {
        super.a();
        this.k0 = this.w0.z0;
    }

    @Override // hvf
    public final void b() {
        int i;
        fd2 fd2Var;
        invalidate();
        qe5 qe5Var = this.w0;
        boolean z = qe5Var.v0;
        gvf gvfVar = this.d;
        if (!z && gvfVar.getAlpha() != 1.0f) {
            gvfVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = qe5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = qe5Var.A0.getAlpha();
            ImageView imageView2 = qe5Var.A0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new qg4((Object) this, (byte) 11)).start();
            } else if (imageView2.getParent() != null) {
                qe5Var.a.removeView(qe5Var.A0);
            }
        }
        int i2 = gvfVar.f;
        if (i2 == 0 || (i = gvfVar.e) == 0 || (fd2Var = qe5Var.x) == null) {
            return;
        }
        fd2Var.a(i, i2, this.l0);
    }

    @Override // hvf, android.view.ViewGroup, android.view.View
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
        qe5 qe5Var = this.w0;
        l43 l43Var = qe5Var.x0;
        Drawable drawable = qe5Var.y0;
        me5 me5Var = qe5Var.a;
        ImageReceiver imageReceiver = qe5Var.o0;
        ky0 ky0Var = qe5Var.R;
        gvf gvfVar = this.d;
        boolean z = gvfVar.c.S;
        TextPaint textPaint = this.n0;
        ed2 ed2Var = this.l0;
        jf5 jf5Var = this.m0;
        if (!z || (!(gvfVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || qe5Var.v0)) {
            float f8 = qe5Var.n0;
            if (f8 != 1.0f) {
                float f9 = f8 + 0.10666667f;
                qe5Var.n0 = f9;
                if (f9 > 1.0f) {
                    qe5Var.n0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (qe5Var.t0 != null) {
                canvas.save();
                float f10 = this.d0;
                canvas.scale(f10, f10, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (qe5Var.u0 == null) {
                    Paint paint = new Paint(1);
                    qe5Var.u0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(qe5Var.t0, (getMeasuredWidth() - qe5Var.t0.getWidth()) / 2.0f, (getMeasuredHeight() - qe5Var.t0.getHeight()) / 2.0f, qe5Var.u0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.g0(this.S, this.R, getMeasuredWidth() - (this.S * 2.0f), getMeasuredHeight() - (this.R * 2.0f));
                imageReceiver.setAlpha(qe5Var.n0);
                imageReceiver.g(canvas);
            }
            fd2 fd2Var = qe5Var.x;
            if (fd2Var == ed2Var.z) {
                if (qe5Var.b || !jf5Var.b) {
                    float M = pm.M(48.0f);
                    textPaint.setAlpha(ws7.d4);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (pm.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + pm.M(10.0f));
                    this.o0.draw(canvas);
                    canvas.restore();
                }
                if (ky0Var.getVisibility() != 4) {
                    ky0Var.setVisibility(4);
                }
            } else if (fd2Var.b && fd2Var.a.self) {
                if (ky0Var.getVisibility() != 0) {
                    ky0Var.setVisibility(0);
                    ky0Var.setScaleX(1.0f);
                    ky0Var.setScaleY(1.0f);
                }
                float f11 = qe5Var.B0 ? f2 : jf5Var.c;
                int M2 = pm.M(33.0f);
                if (qe5Var.r || qe5Var.b) {
                    f3 = 400.0f;
                    i = (int) os2.i(pm.M(39.0f), jf5Var.c, pm.M(10.0f), M2);
                } else {
                    f3 = 400.0f;
                    i = (int) ((Math.max(1.0f - jf5Var.c, (qe5Var.h || qe5Var.f) ? jf5Var.n : f2) * pm.M(10.0f)) + M2);
                }
                int measuredWidth = (getMeasuredWidth() - i) / 2;
                boolean z2 = qe5Var.h;
                float f12 = (z2 || qe5Var.f) ? jf5Var.n : f2;
                if (qe5Var.b) {
                    f4 = f11;
                } else {
                    f11 = qe5Var.r ? jf5Var.c : f12;
                    f4 = (z2 || qe5Var.f) ? jf5Var.n : jf5Var.c;
                }
                float f13 = f11;
                int M3 = (int) ((pm.M(17.0f) * f4) + ((((getMeasuredHeight() - i) / 2) - pm.M(28.0f)) - (((((qe5Var.b || qe5Var.r) ? jf5Var.c : f2) * pm.M(74.0f)) + pm.M(17.0f)) * f13)));
                int i3 = M3 + i;
                drawable.setBounds(measuredWidth, M3, measuredWidth + i, i3);
                drawable.draw(canvas);
                float f14 = jf5Var.c;
                if (f14 > f2 || f12 > f2) {
                    float max = Math.max(f14, f12) * f13;
                    TextPaint textPaint2 = this.p0;
                    textPaint2.setAlpha((int) (max * f));
                    if (qe5Var.r || qe5Var.b) {
                        ky0Var.setAlpha((1.0f - f12) * max);
                    } else {
                        ky0Var.setAlpha(0.0f);
                    }
                    i2 = i3;
                    canvas.drawText(this.q0, (i / 2.0f) + (measuredWidth - (this.r0 / 2.0f)), pm.M(32.0f) + i3, textPaint2);
                } else {
                    ky0Var.setAlpha(f2);
                    i2 = i3;
                }
                ky0Var.setTranslationY(((pm.M(72.0f) + i2) + qe5Var.s0) - this.R);
                ky0Var.setTranslationX(((getMeasuredWidth() - ky0Var.getMeasuredWidth()) / 2.0f) - this.S);
                if (jf5Var.c < 1.0f && f12 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(r4, f12)) * 255.0d));
                    canvas.save();
                    canvas.translate((i / 2.0f) + (measuredWidth - (pm.M(f3) / 2.0f)), pm.M(10.0f) + i2);
                    this.s0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (ky0Var.getVisibility() != 4) {
                    ky0Var.setVisibility(4);
                }
                gf1 gf1Var = this.t0.i4;
                Paint paint2 = gf1Var.c;
                Matrix matrix = gf1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = gf1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f15 = (j2 / 500.0f) + gf1Var.g;
                        gf1Var.g = f15;
                        if (f15 > 4.0f) {
                            gf1Var.g = 0.0f;
                            up8 up8Var = gf1Var.p;
                            if (up8Var != null) {
                                up8Var.run();
                            }
                        }
                        gf1Var.h = currentTimeMillis;
                    }
                } else {
                    gf1Var.h = currentTimeMillis;
                }
                float f16 = gf1Var.g;
                if (f16 <= 1.0f) {
                    int i4 = gf1Var.f;
                    matrix.setTranslate((((i4 + (r10 << 1)) * f16) - gf1Var.e) - qe5Var.getX(), 0.0f);
                    gf1Var.b.setLocalMatrix(matrix);
                    gf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = pm.P;
                    rectF.set(me5Var.S, me5Var.R, me5Var.getMeasuredWidth() - me5Var.S, me5Var.getMeasuredHeight() - me5Var.R);
                    canvas.drawRect(rectF, gf1Var.a);
                    if (gf1Var.k) {
                        if (gf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f17 = me5Var.b;
                        canvas.drawRoundRect(rectF, f17, f17, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = qe5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            qe5Var.A0.setScaleX(me5Var.d.getScaleX());
            qe5Var.A0.setScaleY(me5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.R) - pm.M(80.0f);
        if (qe5Var.x != ed2Var.z) {
            canvas.save();
            if ((qe5Var.b || qe5Var.r) && !rd5.t5 && !rd5.u5) {
                measuredHeight = dd8.u(1.0f, jf5Var.d0, pm.M(90.0f) * jf5Var.c, measuredHeight);
            }
            f5 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(qe5Var.H);
            canvas.restore();
        } else {
            f5 = 0.0f;
        }
        boolean z3 = qe5Var.v0;
        float f18 = qe5Var.w0;
        if (z3) {
            f6 = 1.0f;
            if (f18 != 1.0f) {
                float f19 = f18 + 0.064f;
                qe5Var.w0 = f19;
                if (f19 > 1.0f) {
                    qe5Var.w0 = 1.0f;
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
                qe5Var.w0 = f20;
                if (f20 < f5) {
                    qe5Var.w0 = f5;
                } else {
                    invalidate();
                }
            }
            f6 = 1.0f;
        }
        float f21 = qe5Var.w0;
        if (this.f0 != null) {
            float f22 = this.k0;
            float f23 = this.h0;
            f7 = (qe5Var.z0 * f23) + ((f6 - f23) * f22);
        } else {
            f7 = qe5Var.z0;
        }
        float f24 = f21 * f7;
        if (f24 > 0.0f) {
            float M4 = pm.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - M4) / 2.0f;
            if (qe5Var.x == ed2Var.z) {
                measuredHeight2 -= M4 / 2.5f;
            }
            RectF rectF2 = pm.P;
            float f25 = measuredHeight2 + M4;
            rectF2.set((int) measuredWidth2, (int) measuredHeight2, (int) (measuredWidth2 + M4), (int) f25);
            if (f24 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f24 * f), 31);
            } else {
                canvas.save();
            }
            l43Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            l43Var.draw(canvas);
            canvas.restore();
            float f26 = f24 * jf5Var.c;
            if (f26 <= 0.0f || qe5Var.x == ed2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f26 * f));
            canvas.drawText(this.u0, (M4 / 2.0f) + (measuredWidth2 - (this.v0 / 2.0f)), f25 + pm.M(16.0f), textPaint);
        }
    }

    @Override // hvf, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qe5 qe5Var = this.w0;
        if (!qe5Var.m0 || view != qe5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = qe5Var.h0;
        canvas.scale(f, f, qe5Var.i0, qe5Var.j0);
        canvas.translate(qe5Var.k0, qe5Var.l0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // hvf
    public final void e() {
        super.e();
        qe5 qe5Var = this.w0;
        me5 me5Var = qe5Var.a;
        ImageView imageView = qe5Var.A0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        qe5Var.A0.getLayoutParams().width = me5Var.d.getMeasuredWidth();
        qe5Var.A0.getLayoutParams().height = me5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        qe5 qe5Var = this.w0;
        qe5Var.T = true;
        qe5Var.invalidate();
        qe5Var.T = false;
    }

    @Override // hvf, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        fd2 fd2Var;
        qe5 qe5Var = this.w0;
        me5 me5Var = qe5Var.a;
        boolean z2 = qe5Var.w;
        gvf gvfVar = this.d;
        if (z2 && qe5Var.U && gvfVar.f != 0 && gvfVar.e != 0) {
            if (qe5Var.h) {
                me5Var.e0 = (byte) 1;
            } else if (qe5Var.b) {
                me5Var.e0 = (byte) 1;
            } else if (this.m0.b) {
                me5Var.e0 = (byte) 0;
            } else if (qe5Var.x.b) {
                me5Var.e0 = (byte) 1;
            } else {
                me5Var.e0 = (byte) 2;
            }
            qe5Var.U = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = gvfVar.f;
        if (i6 == 0 || (i5 = gvfVar.e) == 0 || (fd2Var = qe5Var.x) == null) {
            return;
        }
        fd2Var.a(i5, i6, this.l0);
    }

    @Override // hvf, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.w0.requestLayout();
        super.requestLayout();
    }
}
