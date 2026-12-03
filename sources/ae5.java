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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ae5 extends jsc {
    public float h0;
    public final /* synthetic */ le2 i0;
    public final /* synthetic */ gf5 j0;
    public final /* synthetic */ TextPaint k0;
    public final /* synthetic */ StaticLayout l0;
    public final /* synthetic */ TextPaint m0;
    public final /* synthetic */ String n0;
    public final /* synthetic */ float o0;
    public final /* synthetic */ StaticLayout p0;
    public final /* synthetic */ dd5 q0;
    public final /* synthetic */ String r0;
    public final /* synthetic */ float s0;
    public final /* synthetic */ ee5 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae5(ee5 ee5Var, Context context, le2 le2Var, gf5 gf5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, dd5 dd5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = ee5Var;
        this.i0 = le2Var;
        this.j0 = gf5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = dd5Var;
        this.r0 = str2;
        this.s0 = f2;
    }

    @Override // jsc
    public final void a() {
        super.a();
        this.h0 = this.t0.w0;
    }

    @Override // jsc
    public final void b() {
        int i;
        me2 me2Var;
        invalidate();
        ee5 ee5Var = this.t0;
        boolean z = ee5Var.s0;
        isc iscVar = this.d;
        if (!z && iscVar.getAlpha() != 1.0f) {
            iscVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = ee5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = ee5Var.x0.getAlpha();
            ImageView imageView2 = ee5Var.x0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new zd5((Object) this, (byte) 0)).start();
            } else if (imageView2.getParent() != null) {
                ee5Var.a.removeView(ee5Var.x0);
            }
        }
        int i2 = iscVar.f;
        if (i2 == 0 || (i = iscVar.e) == 0 || (me2Var = ee5Var.x) == null) {
            return;
        }
        me2Var.a(i, i2, this.i0);
    }

    @Override // jsc, android.view.ViewGroup, android.view.View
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
        ee5 ee5Var = this.t0;
        b63 b63Var = ee5Var.u0;
        Drawable drawable = ee5Var.v0;
        ae5 ae5Var = ee5Var.a;
        ImageReceiver imageReceiver = ee5Var.l0;
        cy0 cy0Var = ee5Var.O;
        isc iscVar = this.d;
        boolean z = iscVar.c.P;
        TextPaint textPaint = this.k0;
        le2 le2Var = this.i0;
        gf5 gf5Var = this.j0;
        if (!z || (!(iscVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || ee5Var.s0)) {
            float f8 = ee5Var.k0;
            if (f8 != 1.0f) {
                float f9 = f8 + 0.10666667f;
                ee5Var.k0 = f9;
                if (f9 > 1.0f) {
                    ee5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (ee5Var.q0 != null) {
                canvas.save();
                float f10 = this.a0;
                canvas.scale(f10, f10, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (ee5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    ee5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(ee5Var.q0, (getMeasuredWidth() - ee5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - ee5Var.q0.getHeight()) / 2.0f, ee5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(ee5Var.k0);
                imageReceiver.h(canvas, null);
            }
            me2 me2Var = ee5Var.x;
            if (me2Var == le2Var.z) {
                if (ee5Var.b || !gf5Var.b) {
                    float M = ol.M(48.0f);
                    textPaint.setAlpha(ds7.d4);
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
                float f11 = ee5Var.y0 ? f2 : gf5Var.c;
                int M2 = ol.M(33.0f);
                if (ee5Var.r || ee5Var.b) {
                    f3 = 400.0f;
                    i = (int) wt2.i(ol.M(39.0f), gf5Var.c, ol.M(10.0f), M2);
                } else {
                    f3 = 400.0f;
                    i = (int) ((Math.max(1.0f - gf5Var.c, (ee5Var.h || ee5Var.f) ? gf5Var.n : f2) * ol.M(10.0f)) + M2);
                }
                int measuredWidth = (getMeasuredWidth() - i) / 2;
                boolean z2 = ee5Var.h;
                float f12 = (z2 || ee5Var.f) ? gf5Var.n : f2;
                if (ee5Var.b) {
                    f4 = f11;
                } else {
                    f11 = ee5Var.r ? gf5Var.c : f12;
                    f4 = (z2 || ee5Var.f) ? gf5Var.n : gf5Var.c;
                }
                float f13 = f11;
                int M3 = (int) ((ol.M(17.0f) * f4) + ((((getMeasuredHeight() - i) / 2) - ol.M(28.0f)) - (((((ee5Var.b || ee5Var.r) ? gf5Var.c : f2) * ol.M(74.0f)) + ol.M(17.0f)) * f13)));
                int i3 = M3 + i;
                drawable.setBounds(measuredWidth, M3, measuredWidth + i, i3);
                drawable.draw(canvas);
                float f14 = gf5Var.c;
                if (f14 > f2 || f12 > f2) {
                    float max = Math.max(f14, f12) * f13;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (ee5Var.r || ee5Var.b) {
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
                cy0Var.setTranslationY(((ol.M(72.0f) + i2) + ee5Var.p0) - this.O);
                cy0Var.setTranslationX(((getMeasuredWidth() - cy0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (gf5Var.c < 1.0f && f12 < 1.0f) {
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
                            qj8 qj8Var = gf1Var.p;
                            if (qj8Var != null) {
                                qj8Var.run();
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
                    matrix.setTranslate((((i4 + (r10 << 1)) * f16) - gf1Var.e) - ee5Var.getX(), 0.0f);
                    gf1Var.b.setLocalMatrix(matrix);
                    gf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = ol.P;
                    rectF.set(ae5Var.P, ae5Var.O, ae5Var.getMeasuredWidth() - ae5Var.P, ae5Var.getMeasuredHeight() - ae5Var.O);
                    canvas.drawRect(rectF, gf1Var.a);
                    if (gf1Var.k) {
                        if (gf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f17 = ae5Var.b;
                        canvas.drawRoundRect(rectF, f17, f17, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = ee5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            ee5Var.x0.setScaleX(ae5Var.d.getScaleX());
            ee5Var.x0.setScaleY(ae5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.O) - ol.M(80.0f);
        if (ee5Var.x != le2Var.z) {
            canvas.save();
            if ((ee5Var.b || ee5Var.r) && !dd5.q5 && !dd5.r5) {
                measuredHeight = my6.B(1.0f, gf5Var.a0, ol.M(90.0f) * gf5Var.c, measuredHeight);
            }
            f5 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(ee5Var.E);
            canvas.restore();
        } else {
            f5 = 0.0f;
        }
        boolean z3 = ee5Var.s0;
        float f18 = ee5Var.t0;
        if (z3) {
            f6 = 1.0f;
            if (f18 != 1.0f) {
                float f19 = f18 + 0.064f;
                ee5Var.t0 = f19;
                if (f19 > 1.0f) {
                    ee5Var.t0 = 1.0f;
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
                ee5Var.t0 = f20;
                if (f20 < f5) {
                    ee5Var.t0 = f5;
                } else {
                    invalidate();
                }
            }
            f6 = 1.0f;
        }
        float f21 = ee5Var.t0;
        if (this.c0 != null) {
            float f22 = this.h0;
            float f23 = this.e0;
            f7 = (ee5Var.w0 * f23) + ((f6 - f23) * f22);
        } else {
            f7 = ee5Var.w0;
        }
        float f24 = f21 * f7;
        if (f24 > 0.0f) {
            float M4 = ol.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - M4) / 2.0f;
            if (ee5Var.x == le2Var.z) {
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
            float f26 = f24 * gf5Var.c;
            if (f26 <= 0.0f || ee5Var.x == le2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f26 * f));
            canvas.drawText(this.r0, (M4 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f25 + ol.M(16.0f), textPaint);
        }
    }

    @Override // jsc, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ee5 ee5Var = this.t0;
        if (!ee5Var.j0 || view != ee5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = ee5Var.e0;
        canvas.scale(f, f, ee5Var.f0, ee5Var.g0);
        canvas.translate(ee5Var.h0, ee5Var.i0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // jsc
    public final void e() {
        super.e();
        ee5 ee5Var = this.t0;
        ae5 ae5Var = ee5Var.a;
        ImageView imageView = ee5Var.x0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        ee5Var.x0.getLayoutParams().width = ae5Var.d.getMeasuredWidth();
        ee5Var.x0.getLayoutParams().height = ae5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        ee5 ee5Var = this.t0;
        ee5Var.Q = true;
        ee5Var.invalidate();
        ee5Var.Q = false;
    }

    @Override // jsc, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        me2 me2Var;
        ee5 ee5Var = this.t0;
        ae5 ae5Var = ee5Var.a;
        boolean z2 = ee5Var.w;
        isc iscVar = this.d;
        if (z2 && ee5Var.R && iscVar.f != 0 && iscVar.e != 0) {
            if (ee5Var.h) {
                ae5Var.b0 = (byte) 1;
            } else if (ee5Var.b) {
                ae5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                ae5Var.b0 = (byte) 0;
            } else if (ee5Var.x.b) {
                ae5Var.b0 = (byte) 1;
            } else {
                ae5Var.b0 = (byte) 2;
            }
            ee5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = iscVar.f;
        if (i6 == 0 || (i5 = iscVar.e) == 0 || (me2Var = ee5Var.x) == null) {
            return;
        }
        me2Var.a(i5, i6, this.i0);
    }

    @Override // jsc, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
