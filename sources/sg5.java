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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sg5 extends twc {
    public float h0;
    public final /* synthetic */ ze2 i0;
    public final /* synthetic */ xh5 j0;
    public final /* synthetic */ TextPaint k0;
    public final /* synthetic */ StaticLayout l0;
    public final /* synthetic */ TextPaint m0;
    public final /* synthetic */ String n0;
    public final /* synthetic */ float o0;
    public final /* synthetic */ StaticLayout p0;
    public final /* synthetic */ vf5 q0;
    public final /* synthetic */ String r0;
    public final /* synthetic */ float s0;
    public final /* synthetic */ wg5 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sg5(wg5 wg5Var, Context context, ze2 ze2Var, xh5 xh5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, vf5 vf5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = wg5Var;
        this.i0 = ze2Var;
        this.j0 = xh5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = vf5Var;
        this.r0 = str2;
        this.s0 = f2;
    }

    @Override // twc
    public final void a() {
        super.a();
        this.h0 = this.t0.w0;
    }

    @Override // twc
    public final void b() {
        int i;
        af2 af2Var;
        invalidate();
        wg5 wg5Var = this.t0;
        boolean z = wg5Var.s0;
        swc swcVar = this.d;
        if (!z && swcVar.getAlpha() != 1.0f) {
            swcVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = wg5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = wg5Var.x0.getAlpha();
            ImageView imageView2 = wg5Var.x0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new qx4((Object) this, (byte) 7)).start();
            } else if (imageView2.getParent() != null) {
                wg5Var.a.removeView(wg5Var.x0);
            }
        }
        int i2 = swcVar.f;
        if (i2 == 0 || (i = swcVar.e) == 0 || (af2Var = wg5Var.x) == null) {
            return;
        }
        af2Var.a(i, i2, this.i0);
    }

    @Override // twc, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int f4;
        float f5;
        int i;
        float f6;
        float f7;
        float f8;
        wg5 wg5Var = this.t0;
        x63 x63Var = wg5Var.u0;
        Drawable drawable = wg5Var.v0;
        sg5 sg5Var = wg5Var.a;
        ImageReceiver imageReceiver = wg5Var.l0;
        ny0 ny0Var = wg5Var.O;
        swc swcVar = this.d;
        boolean z = swcVar.c.P;
        TextPaint textPaint = this.k0;
        ze2 ze2Var = this.i0;
        xh5 xh5Var = this.j0;
        if (!z || (!(swcVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || wg5Var.s0)) {
            float f9 = wg5Var.k0;
            if (f9 != 1.0f) {
                float f10 = f9 + 0.10666667f;
                wg5Var.k0 = f10;
                if (f10 > 1.0f) {
                    wg5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (wg5Var.q0 != null) {
                canvas.save();
                float f11 = this.a0;
                canvas.scale(f11, f11, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (wg5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    wg5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(wg5Var.q0, (getMeasuredWidth() - wg5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - wg5Var.q0.getHeight()) / 2.0f, wg5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(wg5Var.k0);
                imageReceiver.h(canvas, null);
            }
            af2 af2Var = wg5Var.x;
            if (af2Var == ze2Var.z) {
                if (wg5Var.b || !xh5Var.b) {
                    float M = bm.M(48.0f);
                    textPaint.setAlpha(sv7.d4);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (bm.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + bm.M(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (ny0Var.getVisibility() != 4) {
                    ny0Var.setVisibility(4);
                }
            } else if (af2Var.b && af2Var.a.self) {
                if (ny0Var.getVisibility() != 0) {
                    ny0Var.setVisibility(0);
                    ny0Var.setScaleX(1.0f);
                    ny0Var.setScaleY(1.0f);
                }
                float f12 = wg5Var.y0 ? f2 : xh5Var.c;
                int M2 = bm.M(33.0f);
                if (wg5Var.r || wg5Var.b) {
                    f3 = 400.0f;
                    f4 = (int) zu2.f(bm.M(39.0f), xh5Var.c, bm.M(10.0f), M2);
                } else {
                    f3 = 400.0f;
                    f4 = (int) ((Math.max(1.0f - xh5Var.c, (wg5Var.h || wg5Var.f) ? xh5Var.n : f2) * bm.M(10.0f)) + M2);
                }
                int measuredWidth = (getMeasuredWidth() - f4) / 2;
                boolean z2 = wg5Var.h;
                float f13 = (z2 || wg5Var.f) ? xh5Var.n : f2;
                if (wg5Var.b) {
                    f5 = f12;
                } else {
                    f12 = wg5Var.r ? xh5Var.c : f13;
                    f5 = (z2 || wg5Var.f) ? xh5Var.n : xh5Var.c;
                }
                float f14 = f12;
                int M3 = (int) ((bm.M(17.0f) * f5) + ((((getMeasuredHeight() - f4) / 2) - bm.M(28.0f)) - (((((wg5Var.b || wg5Var.r) ? xh5Var.c : f2) * bm.M(74.0f)) + bm.M(17.0f)) * f14)));
                int i2 = M3 + f4;
                drawable.setBounds(measuredWidth, M3, measuredWidth + f4, i2);
                drawable.draw(canvas);
                float f15 = xh5Var.c;
                if (f15 > f2 || f13 > f2) {
                    float max = Math.max(f15, f13) * f14;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (wg5Var.r || wg5Var.b) {
                        ny0Var.setAlpha((1.0f - f13) * max);
                    } else {
                        ny0Var.setAlpha(0.0f);
                    }
                    i = i2;
                    canvas.drawText(this.n0, (f4 / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), bm.M(32.0f) + i2, textPaint2);
                } else {
                    ny0Var.setAlpha(f2);
                    i = i2;
                }
                ny0Var.setTranslationY(((bm.M(72.0f) + i) + wg5Var.p0) - this.O);
                ny0Var.setTranslationX(((getMeasuredWidth() - ny0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (xh5Var.c < 1.0f && f13 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(r4, f13)) * 255.0d));
                    canvas.save();
                    canvas.translate((f4 / 2.0f) + (measuredWidth - (bm.M(f3) / 2.0f)), bm.M(10.0f) + i);
                    this.p0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (ny0Var.getVisibility() != 4) {
                    ny0Var.setVisibility(4);
                }
                tf1 tf1Var = this.q0.f4;
                Paint paint2 = tf1Var.c;
                Matrix matrix = tf1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = tf1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f16 = (j2 / 500.0f) + tf1Var.g;
                        tf1Var.g = f16;
                        if (f16 > 4.0f) {
                            tf1Var.g = 0.0f;
                            hl8 hl8Var = tf1Var.p;
                            if (hl8Var != null) {
                                hl8Var.run();
                            }
                        }
                        tf1Var.h = currentTimeMillis;
                    }
                } else {
                    tf1Var.h = currentTimeMillis;
                }
                float f17 = tf1Var.g;
                if (f17 <= 1.0f) {
                    int i3 = tf1Var.f;
                    matrix.setTranslate((((i3 + (r10 << 1)) * f17) - tf1Var.e) - wg5Var.getX(), 0.0f);
                    tf1Var.b.setLocalMatrix(matrix);
                    tf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = bm.P;
                    rectF.set(sg5Var.P, sg5Var.O, sg5Var.getMeasuredWidth() - sg5Var.P, sg5Var.getMeasuredHeight() - sg5Var.O);
                    canvas.drawRect(rectF, tf1Var.a);
                    if (tf1Var.k) {
                        if (tf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f18 = sg5Var.b;
                        canvas.drawRoundRect(rectF, f18, f18, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = wg5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            wg5Var.x0.setScaleX(sg5Var.d.getScaleX());
            wg5Var.x0.setScaleY(sg5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.O) - bm.M(80.0f);
        if (wg5Var.x != ze2Var.z) {
            canvas.save();
            if ((wg5Var.b || wg5Var.r) && !vf5.q5 && !vf5.r5) {
                measuredHeight = e37.z(1.0f, xh5Var.a0, bm.M(90.0f) * xh5Var.c, measuredHeight);
            }
            f6 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(wg5Var.E);
            canvas.restore();
        } else {
            f6 = 0.0f;
        }
        boolean z3 = wg5Var.s0;
        float f19 = wg5Var.t0;
        if (z3) {
            f7 = 1.0f;
            if (f19 != 1.0f) {
                float f20 = f19 + 0.064f;
                wg5Var.t0 = f20;
                if (f20 > 1.0f) {
                    wg5Var.t0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else {
            if (f19 == f6) {
                return;
            }
            if (f19 != f6) {
                float f21 = f19 - 0.064f;
                wg5Var.t0 = f21;
                if (f21 < f6) {
                    wg5Var.t0 = f6;
                } else {
                    invalidate();
                }
            }
            f7 = 1.0f;
        }
        float f22 = wg5Var.t0;
        if (this.c0 != null) {
            float f23 = this.h0;
            float f24 = this.e0;
            f8 = (wg5Var.w0 * f24) + ((f7 - f24) * f23);
        } else {
            f8 = wg5Var.w0;
        }
        float f25 = f22 * f8;
        if (f25 > 0.0f) {
            float M4 = bm.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - M4) / 2.0f;
            if (wg5Var.x == ze2Var.z) {
                measuredHeight2 -= M4 / 2.5f;
            }
            RectF rectF2 = bm.P;
            float f26 = measuredHeight2 + M4;
            rectF2.set((int) measuredWidth2, (int) measuredHeight2, (int) (measuredWidth2 + M4), (int) f26);
            if (f25 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f25 * f), 31);
            } else {
                canvas.save();
            }
            x63Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            x63Var.draw(canvas);
            canvas.restore();
            float f27 = f25 * xh5Var.c;
            if (f27 <= 0.0f || wg5Var.x == ze2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f27 * f));
            canvas.drawText(this.r0, (M4 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f26 + bm.M(16.0f), textPaint);
        }
    }

    @Override // twc, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        wg5 wg5Var = this.t0;
        if (!wg5Var.j0 || view != wg5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = wg5Var.e0;
        canvas.scale(f, f, wg5Var.f0, wg5Var.g0);
        canvas.translate(wg5Var.h0, wg5Var.i0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // twc
    public final void e() {
        super.e();
        wg5 wg5Var = this.t0;
        sg5 sg5Var = wg5Var.a;
        ImageView imageView = wg5Var.x0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        wg5Var.x0.getLayoutParams().width = sg5Var.d.getMeasuredWidth();
        wg5Var.x0.getLayoutParams().height = sg5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        wg5 wg5Var = this.t0;
        wg5Var.Q = true;
        wg5Var.invalidate();
        wg5Var.Q = false;
    }

    @Override // twc, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        af2 af2Var;
        wg5 wg5Var = this.t0;
        sg5 sg5Var = wg5Var.a;
        boolean z2 = wg5Var.w;
        swc swcVar = this.d;
        if (z2 && wg5Var.R && swcVar.f != 0 && swcVar.e != 0) {
            if (wg5Var.h) {
                sg5Var.b0 = (byte) 1;
            } else if (wg5Var.b) {
                sg5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                sg5Var.b0 = (byte) 0;
            } else if (wg5Var.x.b) {
                sg5Var.b0 = (byte) 1;
            } else {
                sg5Var.b0 = (byte) 2;
            }
            wg5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = swcVar.f;
        if (i6 == 0 || (i5 = swcVar.e) == 0 || (af2Var = wg5Var.x) == null) {
            return;
        }
        af2Var.a(i5, i6, this.i0);
    }

    @Override // twc, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
