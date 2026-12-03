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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class be5 extends ksc {
    public float h0;
    public final /* synthetic */ le2 i0;
    public final /* synthetic */ hf5 j0;
    public final /* synthetic */ TextPaint k0;
    public final /* synthetic */ StaticLayout l0;
    public final /* synthetic */ TextPaint m0;
    public final /* synthetic */ String n0;
    public final /* synthetic */ float o0;
    public final /* synthetic */ StaticLayout p0;
    public final /* synthetic */ ed5 q0;
    public final /* synthetic */ String r0;
    public final /* synthetic */ float s0;
    public final /* synthetic */ fe5 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be5(fe5 fe5Var, Context context, le2 le2Var, hf5 hf5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, ed5 ed5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = fe5Var;
        this.i0 = le2Var;
        this.j0 = hf5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = ed5Var;
        this.r0 = str2;
        this.s0 = f2;
    }

    @Override // ksc
    public final void a() {
        super.a();
        this.h0 = this.t0.w0;
    }

    @Override // ksc
    public final void b() {
        int i;
        me2 me2Var;
        invalidate();
        fe5 fe5Var = this.t0;
        boolean z = fe5Var.s0;
        jsc jscVar = this.d;
        if (!z && jscVar.getAlpha() != 1.0f) {
            jscVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = fe5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = fe5Var.x0.getAlpha();
            ImageView imageView2 = fe5Var.x0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new ae5((Object) this, (byte) 0)).start();
            } else if (imageView2.getParent() != null) {
                fe5Var.a.removeView(fe5Var.x0);
            }
        }
        int i2 = jscVar.f;
        if (i2 == 0 || (i = jscVar.e) == 0 || (me2Var = fe5Var.x) == null) {
            return;
        }
        me2Var.a(i, i2, this.i0);
    }

    @Override // ksc, android.view.ViewGroup, android.view.View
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
        fe5 fe5Var = this.t0;
        b63 b63Var = fe5Var.u0;
        Drawable drawable = fe5Var.v0;
        be5 be5Var = fe5Var.a;
        ImageReceiver imageReceiver = fe5Var.l0;
        cy0 cy0Var = fe5Var.O;
        jsc jscVar = this.d;
        boolean z = jscVar.c.P;
        TextPaint textPaint = this.k0;
        le2 le2Var = this.i0;
        hf5 hf5Var = this.j0;
        if (!z || (!(jscVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || fe5Var.s0)) {
            float f8 = fe5Var.k0;
            if (f8 != 1.0f) {
                float f9 = f8 + 0.10666667f;
                fe5Var.k0 = f9;
                if (f9 > 1.0f) {
                    fe5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (fe5Var.q0 != null) {
                canvas.save();
                float f10 = this.a0;
                canvas.scale(f10, f10, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (fe5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    fe5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(fe5Var.q0, (getMeasuredWidth() - fe5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - fe5Var.q0.getHeight()) / 2.0f, fe5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(fe5Var.k0);
                imageReceiver.h(canvas, null);
            }
            me2 me2Var = fe5Var.x;
            if (me2Var == le2Var.z) {
                if (fe5Var.b || !hf5Var.b) {
                    float M = ol.M(48.0f);
                    textPaint.setAlpha(es7.d4);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (ol.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + ol.M(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (cy0Var.getVisibility() != 4) {
                    cy0Var.setVisibility(4);
                }
            } else if (me2Var.b && me2Var.a.self) {
                if (cy0Var.getVisibility() != 0) {
                    cy0Var.setVisibility(0);
                    cy0Var.setScaleX(1.0f);
                    cy0Var.setScaleY(1.0f);
                }
                float f11 = fe5Var.y0 ? f2 : hf5Var.c;
                int M2 = ol.M(33.0f);
                if (fe5Var.r || fe5Var.b) {
                    f3 = 400.0f;
                    i = (int) wt2.i(ol.M(39.0f), hf5Var.c, ol.M(10.0f), M2);
                } else {
                    f3 = 400.0f;
                    i = (int) ((Math.max(1.0f - hf5Var.c, (fe5Var.h || fe5Var.f) ? hf5Var.n : f2) * ol.M(10.0f)) + M2);
                }
                int measuredWidth = (getMeasuredWidth() - i) / 2;
                boolean z2 = fe5Var.h;
                float f12 = (z2 || fe5Var.f) ? hf5Var.n : f2;
                if (fe5Var.b) {
                    f4 = f11;
                } else {
                    f11 = fe5Var.r ? hf5Var.c : f12;
                    f4 = (z2 || fe5Var.f) ? hf5Var.n : hf5Var.c;
                }
                float f13 = f11;
                int M3 = (int) ((ol.M(17.0f) * f4) + ((((getMeasuredHeight() - i) / 2) - ol.M(28.0f)) - (((((fe5Var.b || fe5Var.r) ? hf5Var.c : f2) * ol.M(74.0f)) + ol.M(17.0f)) * f13)));
                int i3 = M3 + i;
                drawable.setBounds(measuredWidth, M3, measuredWidth + i, i3);
                drawable.draw(canvas);
                float f14 = hf5Var.c;
                if (f14 > f2 || f12 > f2) {
                    float max = Math.max(f14, f12) * f13;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (fe5Var.r || fe5Var.b) {
                        cy0Var.setAlpha((1.0f - f12) * max);
                    } else {
                        cy0Var.setAlpha(0.0f);
                    }
                    i2 = i3;
                    canvas.drawText(this.n0, (i / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), ol.M(32.0f) + i3, textPaint2);
                } else {
                    cy0Var.setAlpha(f2);
                    i2 = i3;
                }
                cy0Var.setTranslationY(((ol.M(72.0f) + i2) + fe5Var.p0) - this.O);
                cy0Var.setTranslationX(((getMeasuredWidth() - cy0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (hf5Var.c < 1.0f && f12 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(r4, f12)) * 255.0d));
                    canvas.save();
                    canvas.translate((i / 2.0f) + (measuredWidth - (ol.M(f3) / 2.0f)), ol.M(10.0f) + i2);
                    this.p0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (cy0Var.getVisibility() != 4) {
                    cy0Var.setVisibility(4);
                }
                gf1 gf1Var = this.q0.f4;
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
                            rj8 rj8Var = gf1Var.p;
                            if (rj8Var != null) {
                                rj8Var.run();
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
                    matrix.setTranslate((((i4 + (r10 << 1)) * f16) - gf1Var.e) - fe5Var.getX(), 0.0f);
                    gf1Var.b.setLocalMatrix(matrix);
                    gf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = ol.P;
                    rectF.set(be5Var.P, be5Var.O, be5Var.getMeasuredWidth() - be5Var.P, be5Var.getMeasuredHeight() - be5Var.O);
                    canvas.drawRect(rectF, gf1Var.a);
                    if (gf1Var.k) {
                        if (gf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f17 = be5Var.b;
                        canvas.drawRoundRect(rectF, f17, f17, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = fe5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            fe5Var.x0.setScaleX(be5Var.d.getScaleX());
            fe5Var.x0.setScaleY(be5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.O) - ol.M(80.0f);
        if (fe5Var.x != le2Var.z) {
            canvas.save();
            if ((fe5Var.b || fe5Var.r) && !ed5.q5 && !ed5.r5) {
                measuredHeight = ny6.B(1.0f, hf5Var.a0, ol.M(90.0f) * hf5Var.c, measuredHeight);
            }
            f5 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(fe5Var.E);
            canvas.restore();
        } else {
            f5 = 0.0f;
        }
        boolean z3 = fe5Var.s0;
        float f18 = fe5Var.t0;
        if (z3) {
            f6 = 1.0f;
            if (f18 != 1.0f) {
                float f19 = f18 + 0.064f;
                fe5Var.t0 = f19;
                if (f19 > 1.0f) {
                    fe5Var.t0 = 1.0f;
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
                fe5Var.t0 = f20;
                if (f20 < f5) {
                    fe5Var.t0 = f5;
                } else {
                    invalidate();
                }
            }
            f6 = 1.0f;
        }
        float f21 = fe5Var.t0;
        if (this.c0 != null) {
            float f22 = this.h0;
            float f23 = this.e0;
            f7 = (fe5Var.w0 * f23) + ((f6 - f23) * f22);
        } else {
            f7 = fe5Var.w0;
        }
        float f24 = f21 * f7;
        if (f24 > 0.0f) {
            float M4 = ol.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - M4) / 2.0f;
            if (fe5Var.x == le2Var.z) {
                measuredHeight2 -= M4 / 2.5f;
            }
            RectF rectF2 = ol.P;
            float f25 = measuredHeight2 + M4;
            rectF2.set((int) measuredWidth2, (int) measuredHeight2, (int) (measuredWidth2 + M4), (int) f25);
            if (f24 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f24 * f), 31);
            } else {
                canvas.save();
            }
            b63Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            b63Var.draw(canvas);
            canvas.restore();
            float f26 = f24 * hf5Var.c;
            if (f26 <= 0.0f || fe5Var.x == le2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f26 * f));
            canvas.drawText(this.r0, (M4 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f25 + ol.M(16.0f), textPaint);
        }
    }

    @Override // ksc, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        fe5 fe5Var = this.t0;
        if (!fe5Var.j0 || view != fe5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = fe5Var.e0;
        canvas.scale(f, f, fe5Var.f0, fe5Var.g0);
        canvas.translate(fe5Var.h0, fe5Var.i0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // ksc
    public final void e() {
        super.e();
        fe5 fe5Var = this.t0;
        be5 be5Var = fe5Var.a;
        ImageView imageView = fe5Var.x0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        fe5Var.x0.getLayoutParams().width = be5Var.d.getMeasuredWidth();
        fe5Var.x0.getLayoutParams().height = be5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        fe5 fe5Var = this.t0;
        fe5Var.Q = true;
        fe5Var.invalidate();
        fe5Var.Q = false;
    }

    @Override // ksc, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        me2 me2Var;
        fe5 fe5Var = this.t0;
        be5 be5Var = fe5Var.a;
        boolean z2 = fe5Var.w;
        jsc jscVar = this.d;
        if (z2 && fe5Var.R && jscVar.f != 0 && jscVar.e != 0) {
            if (fe5Var.h) {
                be5Var.b0 = (byte) 1;
            } else if (fe5Var.b) {
                be5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                be5Var.b0 = (byte) 0;
            } else if (fe5Var.x.b) {
                be5Var.b0 = (byte) 1;
            } else {
                be5Var.b0 = (byte) 2;
            }
            fe5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = jscVar.f;
        if (i6 == 0 || (i5 = jscVar.e) == 0 || (me2Var = fe5Var.x) == null) {
            return;
        }
        me2Var.a(i5, i6, this.i0);
    }

    @Override // ksc, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
