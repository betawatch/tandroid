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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rg5 extends qwc {
    public float h0;
    public final /* synthetic */ ze2 i0;
    public final /* synthetic */ wh5 j0;
    public final /* synthetic */ TextPaint k0;
    public final /* synthetic */ StaticLayout l0;
    public final /* synthetic */ TextPaint m0;
    public final /* synthetic */ String n0;
    public final /* synthetic */ float o0;
    public final /* synthetic */ StaticLayout p0;
    public final /* synthetic */ uf5 q0;
    public final /* synthetic */ String r0;
    public final /* synthetic */ float s0;
    public final /* synthetic */ vg5 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rg5(vg5 vg5Var, Context context, ze2 ze2Var, wh5 wh5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, uf5 uf5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = vg5Var;
        this.i0 = ze2Var;
        this.j0 = wh5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = uf5Var;
        this.r0 = str2;
        this.s0 = f2;
    }

    @Override // qwc
    public final void a() {
        super.a();
        this.h0 = this.t0.w0;
    }

    @Override // qwc
    public final void b() {
        int i;
        af2 af2Var;
        invalidate();
        vg5 vg5Var = this.t0;
        boolean z = vg5Var.s0;
        pwc pwcVar = this.d;
        if (!z && pwcVar.getAlpha() != 1.0f) {
            pwcVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = vg5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = vg5Var.x0.getAlpha();
            ImageView imageView2 = vg5Var.x0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new px4((Object) this, (byte) 7)).start();
            } else if (imageView2.getParent() != null) {
                vg5Var.a.removeView(vg5Var.x0);
            }
        }
        int i2 = pwcVar.f;
        if (i2 == 0 || (i = pwcVar.e) == 0 || (af2Var = vg5Var.x) == null) {
            return;
        }
        af2Var.a(i, i2, this.i0);
    }

    @Override // qwc, android.view.ViewGroup, android.view.View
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
        vg5 vg5Var = this.t0;
        x63 x63Var = vg5Var.u0;
        Drawable drawable = vg5Var.v0;
        rg5 rg5Var = vg5Var.a;
        ImageReceiver imageReceiver = vg5Var.l0;
        ny0 ny0Var = vg5Var.O;
        pwc pwcVar = this.d;
        boolean z = pwcVar.c.P;
        TextPaint textPaint = this.k0;
        ze2 ze2Var = this.i0;
        wh5 wh5Var = this.j0;
        if (!z || (!(pwcVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || vg5Var.s0)) {
            float f9 = vg5Var.k0;
            if (f9 != 1.0f) {
                float f10 = f9 + 0.10666667f;
                vg5Var.k0 = f10;
                if (f10 > 1.0f) {
                    vg5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (vg5Var.q0 != null) {
                canvas.save();
                float f11 = this.a0;
                canvas.scale(f11, f11, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (vg5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    vg5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(vg5Var.q0, (getMeasuredWidth() - vg5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - vg5Var.q0.getHeight()) / 2.0f, vg5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(vg5Var.k0);
                imageReceiver.h(canvas, null);
            }
            af2 af2Var = vg5Var.x;
            if (af2Var == ze2Var.z) {
                if (vg5Var.b || !wh5Var.b) {
                    float M = bm.M(48.0f);
                    textPaint.setAlpha(rv7.d4);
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
                float f12 = vg5Var.y0 ? f2 : wh5Var.c;
                int M2 = bm.M(33.0f);
                if (vg5Var.r || vg5Var.b) {
                    f3 = 400.0f;
                    f4 = (int) zu2.f(bm.M(39.0f), wh5Var.c, bm.M(10.0f), M2);
                } else {
                    f3 = 400.0f;
                    f4 = (int) ((Math.max(1.0f - wh5Var.c, (vg5Var.h || vg5Var.f) ? wh5Var.n : f2) * bm.M(10.0f)) + M2);
                }
                int measuredWidth = (getMeasuredWidth() - f4) / 2;
                boolean z2 = vg5Var.h;
                float f13 = (z2 || vg5Var.f) ? wh5Var.n : f2;
                if (vg5Var.b) {
                    f5 = f12;
                } else {
                    f12 = vg5Var.r ? wh5Var.c : f13;
                    f5 = (z2 || vg5Var.f) ? wh5Var.n : wh5Var.c;
                }
                float f14 = f12;
                int M3 = (int) ((bm.M(17.0f) * f5) + ((((getMeasuredHeight() - f4) / 2) - bm.M(28.0f)) - (((((vg5Var.b || vg5Var.r) ? wh5Var.c : f2) * bm.M(74.0f)) + bm.M(17.0f)) * f14)));
                int i2 = M3 + f4;
                drawable.setBounds(measuredWidth, M3, measuredWidth + f4, i2);
                drawable.draw(canvas);
                float f15 = wh5Var.c;
                if (f15 > f2 || f13 > f2) {
                    float max = Math.max(f15, f13) * f14;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (vg5Var.r || vg5Var.b) {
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
                ny0Var.setTranslationY(((bm.M(72.0f) + i) + vg5Var.p0) - this.O);
                ny0Var.setTranslationX(((getMeasuredWidth() - ny0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (wh5Var.c < 1.0f && f13 < 1.0f) {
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
                            gl8 gl8Var = tf1Var.p;
                            if (gl8Var != null) {
                                gl8Var.run();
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
                    matrix.setTranslate((((i3 + (r10 << 1)) * f17) - tf1Var.e) - vg5Var.getX(), 0.0f);
                    tf1Var.b.setLocalMatrix(matrix);
                    tf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = bm.P;
                    rectF.set(rg5Var.P, rg5Var.O, rg5Var.getMeasuredWidth() - rg5Var.P, rg5Var.getMeasuredHeight() - rg5Var.O);
                    canvas.drawRect(rectF, tf1Var.a);
                    if (tf1Var.k) {
                        if (tf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f18 = rg5Var.b;
                        canvas.drawRoundRect(rectF, f18, f18, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = vg5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            vg5Var.x0.setScaleX(rg5Var.d.getScaleX());
            vg5Var.x0.setScaleY(rg5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.O) - bm.M(80.0f);
        if (vg5Var.x != ze2Var.z) {
            canvas.save();
            if ((vg5Var.b || vg5Var.r) && !uf5.q5 && !uf5.r5) {
                measuredHeight = d37.z(1.0f, wh5Var.a0, bm.M(90.0f) * wh5Var.c, measuredHeight);
            }
            f6 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(vg5Var.E);
            canvas.restore();
        } else {
            f6 = 0.0f;
        }
        boolean z3 = vg5Var.s0;
        float f19 = vg5Var.t0;
        if (z3) {
            f7 = 1.0f;
            if (f19 != 1.0f) {
                float f20 = f19 + 0.064f;
                vg5Var.t0 = f20;
                if (f20 > 1.0f) {
                    vg5Var.t0 = 1.0f;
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
                vg5Var.t0 = f21;
                if (f21 < f6) {
                    vg5Var.t0 = f6;
                } else {
                    invalidate();
                }
            }
            f7 = 1.0f;
        }
        float f22 = vg5Var.t0;
        if (this.c0 != null) {
            float f23 = this.h0;
            float f24 = this.e0;
            f8 = (vg5Var.w0 * f24) + ((f7 - f24) * f23);
        } else {
            f8 = vg5Var.w0;
        }
        float f25 = f22 * f8;
        if (f25 > 0.0f) {
            float M4 = bm.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - M4) / 2.0f;
            if (vg5Var.x == ze2Var.z) {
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
            float f27 = f25 * wh5Var.c;
            if (f27 <= 0.0f || vg5Var.x == ze2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f27 * f));
            canvas.drawText(this.r0, (M4 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f26 + bm.M(16.0f), textPaint);
        }
    }

    @Override // qwc, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vg5 vg5Var = this.t0;
        if (!vg5Var.j0 || view != vg5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = vg5Var.e0;
        canvas.scale(f, f, vg5Var.f0, vg5Var.g0);
        canvas.translate(vg5Var.h0, vg5Var.i0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // qwc
    public final void e() {
        super.e();
        vg5 vg5Var = this.t0;
        rg5 rg5Var = vg5Var.a;
        ImageView imageView = vg5Var.x0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        vg5Var.x0.getLayoutParams().width = rg5Var.d.getMeasuredWidth();
        vg5Var.x0.getLayoutParams().height = rg5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        vg5 vg5Var = this.t0;
        vg5Var.Q = true;
        vg5Var.invalidate();
        vg5Var.Q = false;
    }

    @Override // qwc, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        af2 af2Var;
        vg5 vg5Var = this.t0;
        rg5 rg5Var = vg5Var.a;
        boolean z2 = vg5Var.w;
        pwc pwcVar = this.d;
        if (z2 && vg5Var.R && pwcVar.f != 0 && pwcVar.e != 0) {
            if (vg5Var.h) {
                rg5Var.b0 = (byte) 1;
            } else if (vg5Var.b) {
                rg5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                rg5Var.b0 = (byte) 0;
            } else if (vg5Var.x.b) {
                rg5Var.b0 = (byte) 1;
            } else {
                rg5Var.b0 = (byte) 2;
            }
            vg5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = pwcVar.f;
        if (i6 == 0 || (i5 = pwcVar.e) == 0 || (af2Var = vg5Var.x) == null) {
            return;
        }
        af2Var.a(i5, i6, this.i0);
    }

    @Override // qwc, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
