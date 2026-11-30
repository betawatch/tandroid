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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class db5 extends apc {
    public float h0;
    public final /* synthetic */ dd2 i0;
    public final /* synthetic */ kc5 j0;
    public final /* synthetic */ TextPaint k0;
    public final /* synthetic */ StaticLayout l0;
    public final /* synthetic */ TextPaint m0;
    public final /* synthetic */ String n0;
    public final /* synthetic */ float o0;
    public final /* synthetic */ StaticLayout p0;
    public final /* synthetic */ ha5 q0;
    public final /* synthetic */ String r0;
    public final /* synthetic */ float s0;
    public final /* synthetic */ hb5 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db5(hb5 hb5Var, Context context, dd2 dd2Var, kc5 kc5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, ha5 ha5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = hb5Var;
        this.i0 = dd2Var;
        this.j0 = kc5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = ha5Var;
        this.r0 = str2;
        this.s0 = f2;
    }

    @Override // apc
    public final void a() {
        super.a();
        this.h0 = this.t0.w0;
    }

    @Override // apc
    public final void b() {
        int i;
        ed2 ed2Var;
        invalidate();
        hb5 hb5Var = this.t0;
        boolean z = hb5Var.s0;
        zoc zocVar = this.d;
        if (!z && zocVar.getAlpha() != 1.0f) {
            zocVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = hb5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = hb5Var.x0.getAlpha();
            ImageView imageView2 = hb5Var.x0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new ln2(this, (byte) 28)).start();
            } else if (imageView2.getParent() != null) {
                hb5Var.a.removeView(hb5Var.x0);
            }
        }
        int i2 = zocVar.f;
        if (i2 == 0 || (i = zocVar.e) == 0 || (ed2Var = hb5Var.x) == null) {
            return;
        }
        ed2Var.a(i, i2, this.i0);
    }

    @Override // apc, android.view.ViewGroup, android.view.View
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
        hb5 hb5Var = this.t0;
        l43 l43Var = hb5Var.u0;
        Drawable drawable = hb5Var.v0;
        db5 db5Var = hb5Var.a;
        ImageReceiver imageReceiver = hb5Var.l0;
        fx0 fx0Var = hb5Var.O;
        zoc zocVar = this.d;
        boolean z = zocVar.c.P;
        TextPaint textPaint = this.k0;
        dd2 dd2Var = this.i0;
        kc5 kc5Var = this.j0;
        if (!z || (!(zocVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || hb5Var.s0)) {
            float f8 = hb5Var.k0;
            if (f8 != 1.0f) {
                float f9 = f8 + 0.10666667f;
                hb5Var.k0 = f9;
                if (f9 > 1.0f) {
                    hb5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (hb5Var.q0 != null) {
                canvas.save();
                float f10 = this.a0;
                canvas.scale(f10, f10, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (hb5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    hb5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(hb5Var.q0, (getMeasuredWidth() - hb5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - hb5Var.q0.getHeight()) / 2.0f, hb5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(hb5Var.k0);
                imageReceiver.h(canvas, null);
            }
            ed2 ed2Var = hb5Var.x;
            if (ed2Var == dd2Var.z) {
                if (hb5Var.b || !kc5Var.b) {
                    float M = gl.M(48.0f);
                    textPaint.setAlpha(ep7.d4);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (gl.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + gl.M(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (fx0Var.getVisibility() != 4) {
                    fx0Var.setVisibility(4);
                }
            } else if (ed2Var.b && ed2Var.a.self) {
                if (fx0Var.getVisibility() != 0) {
                    fx0Var.setVisibility(0);
                    fx0Var.setScaleX(1.0f);
                    fx0Var.setScaleY(1.0f);
                }
                float f11 = hb5Var.y0 ? f2 : kc5Var.c;
                int M2 = gl.M(33.0f);
                if (hb5Var.r || hb5Var.b) {
                    f3 = 400.0f;
                    i = (int) ks2.i(gl.M(39.0f), kc5Var.c, gl.M(10.0f), M2);
                } else {
                    f3 = 400.0f;
                    i = (int) ((Math.max(1.0f - kc5Var.c, (hb5Var.h || hb5Var.f) ? kc5Var.n : f2) * gl.M(10.0f)) + M2);
                }
                int measuredWidth = (getMeasuredWidth() - i) / 2;
                boolean z2 = hb5Var.h;
                float f12 = (z2 || hb5Var.f) ? kc5Var.n : f2;
                if (hb5Var.b) {
                    f4 = f11;
                } else {
                    f11 = hb5Var.r ? kc5Var.c : f12;
                    f4 = (z2 || hb5Var.f) ? kc5Var.n : kc5Var.c;
                }
                float f13 = f11;
                int M3 = (int) ((gl.M(17.0f) * f4) + ((((getMeasuredHeight() - i) / 2) - gl.M(28.0f)) - (((((hb5Var.b || hb5Var.r) ? kc5Var.c : f2) * gl.M(74.0f)) + gl.M(17.0f)) * f13)));
                int i3 = M3 + i;
                drawable.setBounds(measuredWidth, M3, measuredWidth + i, i3);
                drawable.draw(canvas);
                float f14 = kc5Var.c;
                if (f14 > f2 || f12 > f2) {
                    float max = Math.max(f14, f12) * f13;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (hb5Var.r || hb5Var.b) {
                        fx0Var.setAlpha((1.0f - f12) * max);
                    } else {
                        fx0Var.setAlpha(0.0f);
                    }
                    i2 = i3;
                    canvas.drawText(this.n0, (i / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), gl.M(32.0f) + i3, textPaint2);
                } else {
                    fx0Var.setAlpha(f2);
                    i2 = i3;
                }
                fx0Var.setTranslationY(((gl.M(72.0f) + i2) + hb5Var.p0) - this.O);
                fx0Var.setTranslationX(((getMeasuredWidth() - fx0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (kc5Var.c < 1.0f && f12 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(r4, f12)) * 255.0d));
                    canvas.save();
                    canvas.translate((i / 2.0f) + (measuredWidth - (gl.M(f3) / 2.0f)), gl.M(10.0f) + i2);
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
                            om8 om8Var = he1Var.p;
                            if (om8Var != null) {
                                om8Var.run();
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
                    matrix.setTranslate((((i4 + (r10 << 1)) * f16) - he1Var.e) - hb5Var.getX(), 0.0f);
                    he1Var.b.setLocalMatrix(matrix);
                    he1Var.d.setLocalMatrix(matrix);
                    RectF rectF = gl.P;
                    rectF.set(db5Var.P, db5Var.O, db5Var.getMeasuredWidth() - db5Var.P, db5Var.getMeasuredHeight() - db5Var.O);
                    canvas.drawRect(rectF, he1Var.a);
                    if (he1Var.k) {
                        if (he1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f17 = db5Var.b;
                        canvas.drawRoundRect(rectF, f17, f17, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = hb5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            hb5Var.x0.setScaleX(db5Var.d.getScaleX());
            hb5Var.x0.setScaleY(db5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.O) - gl.M(80.0f);
        if (hb5Var.x != dd2Var.z) {
            canvas.save();
            if ((hb5Var.b || hb5Var.r) && !ha5.u5 && !ha5.v5) {
                measuredHeight = uv6.B(1.0f, kc5Var.a0, gl.M(90.0f) * kc5Var.c, measuredHeight);
            }
            f5 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(hb5Var.E);
            canvas.restore();
        } else {
            f5 = 0.0f;
        }
        boolean z3 = hb5Var.s0;
        float f18 = hb5Var.t0;
        if (z3) {
            f6 = 1.0f;
            if (f18 != 1.0f) {
                float f19 = f18 + 0.064f;
                hb5Var.t0 = f19;
                if (f19 > 1.0f) {
                    hb5Var.t0 = 1.0f;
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
                hb5Var.t0 = f20;
                if (f20 < f5) {
                    hb5Var.t0 = f5;
                } else {
                    invalidate();
                }
            }
            f6 = 1.0f;
        }
        float f21 = hb5Var.t0;
        if (this.c0 != null) {
            float f22 = this.h0;
            float f23 = this.e0;
            f7 = (hb5Var.w0 * f23) + ((f6 - f23) * f22);
        } else {
            f7 = hb5Var.w0;
        }
        float f24 = f21 * f7;
        if (f24 > 0.0f) {
            float M4 = gl.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - M4) / 2.0f;
            if (hb5Var.x == dd2Var.z) {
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
            l43Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            l43Var.draw(canvas);
            canvas.restore();
            float f26 = f24 * kc5Var.c;
            if (f26 <= 0.0f || hb5Var.x == dd2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f26 * f));
            canvas.drawText(this.r0, (M4 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f25 + gl.M(16.0f), textPaint);
        }
    }

    @Override // apc, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hb5 hb5Var = this.t0;
        if (!hb5Var.j0 || view != hb5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = hb5Var.e0;
        canvas.scale(f, f, hb5Var.f0, hb5Var.g0);
        canvas.translate(hb5Var.h0, hb5Var.i0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // apc
    public final void e() {
        super.e();
        hb5 hb5Var = this.t0;
        db5 db5Var = hb5Var.a;
        ImageView imageView = hb5Var.x0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        hb5Var.x0.getLayoutParams().width = db5Var.d.getMeasuredWidth();
        hb5Var.x0.getLayoutParams().height = db5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        hb5 hb5Var = this.t0;
        hb5Var.Q = true;
        hb5Var.invalidate();
        hb5Var.Q = false;
    }

    @Override // apc, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ed2 ed2Var;
        hb5 hb5Var = this.t0;
        db5 db5Var = hb5Var.a;
        boolean z2 = hb5Var.w;
        zoc zocVar = this.d;
        if (z2 && hb5Var.R && zocVar.f != 0 && zocVar.e != 0) {
            if (hb5Var.h) {
                db5Var.b0 = (byte) 1;
            } else if (hb5Var.b) {
                db5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                db5Var.b0 = (byte) 0;
            } else if (hb5Var.x.b) {
                db5Var.b0 = (byte) 1;
            } else {
                db5Var.b0 = (byte) 2;
            }
            hb5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = zocVar.f;
        if (i6 == 0 || (i5 = zocVar.e) == 0 || (ed2Var = hb5Var.x) == null) {
            return;
        }
        ed2Var.a(i5, i6, this.i0);
    }

    @Override // apc, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
