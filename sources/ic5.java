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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ic5 extends kqc {
    public float h0;
    public final /* synthetic */ ed2 i0;
    public final /* synthetic */ od5 j0;
    public final /* synthetic */ TextPaint k0;
    public final /* synthetic */ StaticLayout l0;
    public final /* synthetic */ TextPaint m0;
    public final /* synthetic */ String n0;
    public final /* synthetic */ float o0;
    public final /* synthetic */ StaticLayout p0;
    public final /* synthetic */ lb5 q0;
    public final /* synthetic */ String r0;
    public final /* synthetic */ float s0;
    public final /* synthetic */ mc5 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic5(mc5 mc5Var, Context context, ed2 ed2Var, od5 od5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, lb5 lb5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = mc5Var;
        this.i0 = ed2Var;
        this.j0 = od5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = lb5Var;
        this.r0 = str2;
        this.s0 = f2;
    }

    @Override // kqc
    public final void a() {
        super.a();
        this.h0 = this.t0.w0;
    }

    @Override // kqc
    public final void b() {
        int i;
        fd2 fd2Var;
        invalidate();
        mc5 mc5Var = this.t0;
        boolean z = mc5Var.s0;
        jqc jqcVar = this.d;
        if (!z && jqcVar.getAlpha() != 1.0f) {
            jqcVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = mc5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = mc5Var.x0.getAlpha();
            ImageView imageView2 = mc5Var.x0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new mn2(this, (byte) 28)).start();
            } else if (imageView2.getParent() != null) {
                mc5Var.a.removeView(mc5Var.x0);
            }
        }
        int i2 = jqcVar.f;
        if (i2 == 0 || (i = jqcVar.e) == 0 || (fd2Var = mc5Var.x) == null) {
            return;
        }
        fd2Var.a(i, i2, this.i0);
    }

    @Override // kqc, android.view.ViewGroup, android.view.View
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
        mc5 mc5Var = this.t0;
        n43 n43Var = mc5Var.u0;
        Drawable drawable = mc5Var.v0;
        ic5 ic5Var = mc5Var.a;
        ImageReceiver imageReceiver = mc5Var.l0;
        fx0 fx0Var = mc5Var.O;
        jqc jqcVar = this.d;
        boolean z = jqcVar.c.P;
        TextPaint textPaint = this.k0;
        ed2 ed2Var = this.i0;
        od5 od5Var = this.j0;
        if (!z || (!(jqcVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || mc5Var.s0)) {
            float f8 = mc5Var.k0;
            if (f8 != 1.0f) {
                float f9 = f8 + 0.10666667f;
                mc5Var.k0 = f9;
                if (f9 > 1.0f) {
                    mc5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (mc5Var.q0 != null) {
                canvas.save();
                float f10 = this.a0;
                canvas.scale(f10, f10, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (mc5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    mc5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(mc5Var.q0, (getMeasuredWidth() - mc5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - mc5Var.q0.getHeight()) / 2.0f, mc5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(mc5Var.k0);
                imageReceiver.h(canvas, null);
            }
            fd2 fd2Var = mc5Var.x;
            if (fd2Var == ed2Var.z) {
                if (mc5Var.b || !od5Var.b) {
                    float M = hl.M(48.0f);
                    textPaint.setAlpha(lq7.d4);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (hl.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + hl.M(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (fx0Var.getVisibility() != 4) {
                    fx0Var.setVisibility(4);
                }
            } else if (fd2Var.b && fd2Var.a.self) {
                if (fx0Var.getVisibility() != 0) {
                    fx0Var.setVisibility(0);
                    fx0Var.setScaleX(1.0f);
                    fx0Var.setScaleY(1.0f);
                }
                float f11 = mc5Var.y0 ? f2 : od5Var.c;
                int M2 = hl.M(33.0f);
                if (mc5Var.r || mc5Var.b) {
                    f3 = 400.0f;
                    i = (int) ls2.i(hl.M(39.0f), od5Var.c, hl.M(10.0f), M2);
                } else {
                    f3 = 400.0f;
                    i = (int) ((Math.max(1.0f - od5Var.c, (mc5Var.h || mc5Var.f) ? od5Var.n : f2) * hl.M(10.0f)) + M2);
                }
                int measuredWidth = (getMeasuredWidth() - i) / 2;
                boolean z2 = mc5Var.h;
                float f12 = (z2 || mc5Var.f) ? od5Var.n : f2;
                if (mc5Var.b) {
                    f4 = f11;
                } else {
                    f11 = mc5Var.r ? od5Var.c : f12;
                    f4 = (z2 || mc5Var.f) ? od5Var.n : od5Var.c;
                }
                float f13 = f11;
                int M3 = (int) ((hl.M(17.0f) * f4) + ((((getMeasuredHeight() - i) / 2) - hl.M(28.0f)) - (((((mc5Var.b || mc5Var.r) ? od5Var.c : f2) * hl.M(74.0f)) + hl.M(17.0f)) * f13)));
                int i3 = M3 + i;
                drawable.setBounds(measuredWidth, M3, measuredWidth + i, i3);
                drawable.draw(canvas);
                float f14 = od5Var.c;
                if (f14 > f2 || f12 > f2) {
                    float max = Math.max(f14, f12) * f13;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (mc5Var.r || mc5Var.b) {
                        fx0Var.setAlpha((1.0f - f12) * max);
                    } else {
                        fx0Var.setAlpha(0.0f);
                    }
                    i2 = i3;
                    canvas.drawText(this.n0, (i / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), hl.M(32.0f) + i3, textPaint2);
                } else {
                    fx0Var.setAlpha(f2);
                    i2 = i3;
                }
                fx0Var.setTranslationY(((hl.M(72.0f) + i2) + mc5Var.p0) - this.O);
                fx0Var.setTranslationX(((getMeasuredWidth() - fx0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (od5Var.c < 1.0f && f12 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(r4, f12)) * 255.0d));
                    canvas.save();
                    canvas.translate((i / 2.0f) + (measuredWidth - (hl.M(f3) / 2.0f)), hl.M(10.0f) + i2);
                    this.p0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (fx0Var.getVisibility() != 4) {
                    fx0Var.setVisibility(4);
                }
                he1 he1Var = this.q0.j4;
                Paint paint2 = he1Var.c;
                Matrix matrix = he1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = he1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f15 = (j2 / 500.0f) + he1Var.g;
                        he1Var.g = f15;
                        if (f15 > 4.0f) {
                            he1Var.g = 0.0f;
                            hk8 hk8Var = he1Var.p;
                            if (hk8Var != null) {
                                hk8Var.run();
                            }
                        }
                        he1Var.h = currentTimeMillis;
                    }
                } else {
                    he1Var.h = currentTimeMillis;
                }
                float f16 = he1Var.g;
                if (f16 <= 1.0f) {
                    int i4 = he1Var.f;
                    matrix.setTranslate((((i4 + (r10 << 1)) * f16) - he1Var.e) - mc5Var.getX(), 0.0f);
                    he1Var.b.setLocalMatrix(matrix);
                    he1Var.d.setLocalMatrix(matrix);
                    RectF rectF = hl.P;
                    rectF.set(ic5Var.P, ic5Var.O, ic5Var.getMeasuredWidth() - ic5Var.P, ic5Var.getMeasuredHeight() - ic5Var.O);
                    canvas.drawRect(rectF, he1Var.a);
                    if (he1Var.k) {
                        if (he1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f17 = ic5Var.b;
                        canvas.drawRoundRect(rectF, f17, f17, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = mc5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            mc5Var.x0.setScaleX(ic5Var.d.getScaleX());
            mc5Var.x0.setScaleY(ic5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.O) - hl.M(80.0f);
        if (mc5Var.x != ed2Var.z) {
            canvas.save();
            if ((mc5Var.b || mc5Var.r) && !lb5.u5 && !lb5.v5) {
                measuredHeight = uv6.B(1.0f, od5Var.a0, hl.M(90.0f) * od5Var.c, measuredHeight);
            }
            f5 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(mc5Var.E);
            canvas.restore();
        } else {
            f5 = 0.0f;
        }
        boolean z3 = mc5Var.s0;
        float f18 = mc5Var.t0;
        if (z3) {
            f6 = 1.0f;
            if (f18 != 1.0f) {
                float f19 = f18 + 0.064f;
                mc5Var.t0 = f19;
                if (f19 > 1.0f) {
                    mc5Var.t0 = 1.0f;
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
                mc5Var.t0 = f20;
                if (f20 < f5) {
                    mc5Var.t0 = f5;
                } else {
                    invalidate();
                }
            }
            f6 = 1.0f;
        }
        float f21 = mc5Var.t0;
        if (this.c0 != null) {
            float f22 = this.h0;
            float f23 = this.e0;
            f7 = (mc5Var.w0 * f23) + ((f6 - f23) * f22);
        } else {
            f7 = mc5Var.w0;
        }
        float f24 = f21 * f7;
        if (f24 > 0.0f) {
            float M4 = hl.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - M4) / 2.0f;
            if (mc5Var.x == ed2Var.z) {
                measuredHeight2 -= M4 / 2.5f;
            }
            RectF rectF2 = hl.P;
            float f25 = measuredHeight2 + M4;
            rectF2.set((int) measuredWidth2, (int) measuredHeight2, (int) (measuredWidth2 + M4), (int) f25);
            if (f24 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f24 * f), 31);
            } else {
                canvas.save();
            }
            n43Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            n43Var.draw(canvas);
            canvas.restore();
            float f26 = f24 * od5Var.c;
            if (f26 <= 0.0f || mc5Var.x == ed2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f26 * f));
            canvas.drawText(this.r0, (M4 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f25 + hl.M(16.0f), textPaint);
        }
    }

    @Override // kqc, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        mc5 mc5Var = this.t0;
        if (!mc5Var.j0 || view != mc5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = mc5Var.e0;
        canvas.scale(f, f, mc5Var.f0, mc5Var.g0);
        canvas.translate(mc5Var.h0, mc5Var.i0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // kqc
    public final void e() {
        super.e();
        mc5 mc5Var = this.t0;
        ic5 ic5Var = mc5Var.a;
        ImageView imageView = mc5Var.x0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        mc5Var.x0.getLayoutParams().width = ic5Var.d.getMeasuredWidth();
        mc5Var.x0.getLayoutParams().height = ic5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        mc5 mc5Var = this.t0;
        mc5Var.Q = true;
        mc5Var.invalidate();
        mc5Var.Q = false;
    }

    @Override // kqc, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        fd2 fd2Var;
        mc5 mc5Var = this.t0;
        ic5 ic5Var = mc5Var.a;
        boolean z2 = mc5Var.w;
        jqc jqcVar = this.d;
        if (z2 && mc5Var.R && jqcVar.f != 0 && jqcVar.e != 0) {
            if (mc5Var.h) {
                ic5Var.b0 = (byte) 1;
            } else if (mc5Var.b) {
                ic5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                ic5Var.b0 = (byte) 0;
            } else if (mc5Var.x.b) {
                ic5Var.b0 = (byte) 1;
            } else {
                ic5Var.b0 = (byte) 2;
            }
            mc5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = jqcVar.f;
        if (i6 == 0 || (i5 = jqcVar.e) == 0 || (fd2Var = mc5Var.x) == null) {
            return;
        }
        fd2Var.a(i5, i6, this.i0);
    }

    @Override // kqc, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
