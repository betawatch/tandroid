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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qm5 extends f8d {
    public float k0;
    public final /* synthetic */ dh2 l0;
    public final /* synthetic */ vn5 m0;
    public final /* synthetic */ TextPaint n0;
    public final /* synthetic */ StaticLayout o0;
    public final /* synthetic */ TextPaint p0;
    public final /* synthetic */ String q0;
    public final /* synthetic */ float r0;
    public final /* synthetic */ StaticLayout s0;
    public final /* synthetic */ ul5 t0;
    public final /* synthetic */ String u0;
    public final /* synthetic */ float v0;
    public final /* synthetic */ um5 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm5(um5 um5Var, Context context, dh2 dh2Var, vn5 vn5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, ul5 ul5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.w0 = um5Var;
        this.l0 = dh2Var;
        this.m0 = vn5Var;
        this.n0 = textPaint;
        this.o0 = staticLayout;
        this.p0 = textPaint2;
        this.q0 = str;
        this.r0 = f;
        this.s0 = staticLayout2;
        this.t0 = ul5Var;
        this.u0 = str2;
        this.v0 = f2;
    }

    @Override // f8d
    public final void a() {
        super.a();
        this.k0 = this.w0.z0;
    }

    @Override // f8d
    public final void b() {
        int i;
        eh2 eh2Var;
        invalidate();
        um5 um5Var = this.w0;
        boolean z = um5Var.v0;
        d8d d8dVar = this.d;
        if (!z && d8dVar.getAlpha() != 1.0f) {
            d8dVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = um5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = um5Var.A0.getAlpha();
            ImageView imageView2 = um5Var.A0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new qo4((Object) this, (byte) 10)).start();
            } else if (imageView2.getParent() != null) {
                um5Var.a.removeView(um5Var.A0);
            }
        }
        int i2 = d8dVar.f;
        if (i2 == 0 || (i = d8dVar.e) == 0 || (eh2Var = um5Var.x) == null) {
            return;
        }
        eh2Var.a(i, i2, this.l0);
    }

    @Override // f8d, android.view.ViewGroup, android.view.View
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
        um5 um5Var = this.w0;
        c93 c93Var = um5Var.x0;
        Drawable drawable = um5Var.y0;
        qm5 qm5Var = um5Var.a;
        ImageReceiver imageReceiver = um5Var.o0;
        zz0 zz0Var = um5Var.R;
        d8d d8dVar = this.d;
        boolean z = d8dVar.c.S;
        TextPaint textPaint = this.n0;
        dh2 dh2Var = this.l0;
        vn5 vn5Var = this.m0;
        if (!z || (!(d8dVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || um5Var.v0)) {
            float f8 = um5Var.n0;
            if (f8 != 1.0f) {
                float f9 = f8 + 0.10666667f;
                um5Var.n0 = f9;
                if (f9 > 1.0f) {
                    um5Var.n0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (um5Var.t0 != null) {
                canvas.save();
                float f10 = this.d0;
                canvas.scale(f10, f10, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (um5Var.u0 == null) {
                    Paint paint = new Paint(1);
                    um5Var.u0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(um5Var.t0, (getMeasuredWidth() - um5Var.t0.getWidth()) / 2.0f, (getMeasuredHeight() - um5Var.t0.getHeight()) / 2.0f, um5Var.u0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.h0(this.S, this.R, getMeasuredWidth() - (this.S * 2.0f), getMeasuredHeight() - (this.R * 2.0f));
                imageReceiver.setAlpha(um5Var.n0);
                imageReceiver.g(canvas);
            }
            eh2 eh2Var = um5Var.x;
            if (eh2Var == dh2Var.z) {
                if (um5Var.b || !vn5Var.b) {
                    float M = cn.M(48.0f);
                    textPaint.setAlpha(v28.d4);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (cn.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + cn.M(10.0f));
                    this.o0.draw(canvas);
                    canvas.restore();
                }
                if (zz0Var.getVisibility() != 4) {
                    zz0Var.setVisibility(4);
                }
            } else if (eh2Var.b && eh2Var.a.self) {
                if (zz0Var.getVisibility() != 0) {
                    zz0Var.setVisibility(0);
                    zz0Var.setScaleX(1.0f);
                    zz0Var.setScaleY(1.0f);
                }
                float f11 = um5Var.B0 ? f2 : vn5Var.c;
                int M2 = cn.M(33.0f);
                if (um5Var.r || um5Var.b) {
                    f3 = 400.0f;
                    i = (int) yw2.i(cn.M(39.0f), vn5Var.c, cn.M(10.0f), M2);
                } else {
                    f3 = 400.0f;
                    i = (int) ((Math.max(1.0f - vn5Var.c, (um5Var.h || um5Var.f) ? vn5Var.n : f2) * cn.M(10.0f)) + M2);
                }
                int measuredWidth = (getMeasuredWidth() - i) / 2;
                boolean z2 = um5Var.h;
                float f12 = (z2 || um5Var.f) ? vn5Var.n : f2;
                if (um5Var.b) {
                    f4 = f11;
                } else {
                    f11 = um5Var.r ? vn5Var.c : f12;
                    f4 = (z2 || um5Var.f) ? vn5Var.n : vn5Var.c;
                }
                float f13 = f11;
                int M3 = (int) ((cn.M(17.0f) * f4) + ((((getMeasuredHeight() - i) / 2) - cn.M(28.0f)) - (((((um5Var.b || um5Var.r) ? vn5Var.c : f2) * cn.M(74.0f)) + cn.M(17.0f)) * f13)));
                int i3 = M3 + i;
                drawable.setBounds(measuredWidth, M3, measuredWidth + i, i3);
                drawable.draw(canvas);
                float f14 = vn5Var.c;
                if (f14 > f2 || f12 > f2) {
                    float max = Math.max(f14, f12) * f13;
                    TextPaint textPaint2 = this.p0;
                    textPaint2.setAlpha((int) (max * f));
                    if (um5Var.r || um5Var.b) {
                        zz0Var.setAlpha((1.0f - f12) * max);
                    } else {
                        zz0Var.setAlpha(0.0f);
                    }
                    i2 = i3;
                    canvas.drawText(this.q0, (i / 2.0f) + (measuredWidth - (this.r0 / 2.0f)), cn.M(32.0f) + i3, textPaint2);
                } else {
                    zz0Var.setAlpha(f2);
                    i2 = i3;
                }
                zz0Var.setTranslationY(((cn.M(72.0f) + i2) + um5Var.s0) - this.R);
                zz0Var.setTranslationX(((getMeasuredWidth() - zz0Var.getMeasuredWidth()) / 2.0f) - this.S);
                if (vn5Var.c < 1.0f && f12 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(r4, f12)) * 255.0d));
                    canvas.save();
                    canvas.translate((i / 2.0f) + (measuredWidth - (cn.M(f3) / 2.0f)), cn.M(10.0f) + i2);
                    this.s0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (zz0Var.getVisibility() != 4) {
                    zz0Var.setVisibility(4);
                }
                hh1 hh1Var = this.t0.i4;
                Paint paint2 = hh1Var.c;
                Matrix matrix = hh1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = hh1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f15 = (j2 / 500.0f) + hh1Var.g;
                        hh1Var.g = f15;
                        if (f15 > 4.0f) {
                            hh1Var.g = 0.0f;
                            o09 o09Var = hh1Var.p;
                            if (o09Var != null) {
                                o09Var.run();
                            }
                        }
                        hh1Var.h = currentTimeMillis;
                    }
                } else {
                    hh1Var.h = currentTimeMillis;
                }
                float f16 = hh1Var.g;
                if (f16 <= 1.0f) {
                    int i4 = hh1Var.f;
                    matrix.setTranslate((((i4 + (r10 << 1)) * f16) - hh1Var.e) - um5Var.getX(), 0.0f);
                    hh1Var.b.setLocalMatrix(matrix);
                    hh1Var.d.setLocalMatrix(matrix);
                    RectF rectF = cn.P;
                    rectF.set(qm5Var.S, qm5Var.R, qm5Var.getMeasuredWidth() - qm5Var.S, qm5Var.getMeasuredHeight() - qm5Var.R);
                    canvas.drawRect(rectF, hh1Var.a);
                    if (hh1Var.k) {
                        if (hh1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f17 = qm5Var.b;
                        canvas.drawRoundRect(rectF, f17, f17, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = um5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            um5Var.A0.setScaleX(qm5Var.d.getScaleX());
            um5Var.A0.setScaleY(qm5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.R) - cn.M(80.0f);
        if (um5Var.x != dh2Var.z) {
            canvas.save();
            if ((um5Var.b || um5Var.r) && !ul5.t5 && !ul5.u5) {
                measuredHeight = hd9.d(1.0f, vn5Var.d0, cn.M(90.0f) * vn5Var.c, measuredHeight);
            }
            f5 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(um5Var.H);
            canvas.restore();
        } else {
            f5 = 0.0f;
        }
        boolean z3 = um5Var.v0;
        float f18 = um5Var.w0;
        if (z3) {
            f6 = 1.0f;
            if (f18 != 1.0f) {
                float f19 = f18 + 0.064f;
                um5Var.w0 = f19;
                if (f19 > 1.0f) {
                    um5Var.w0 = 1.0f;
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
                um5Var.w0 = f20;
                if (f20 < f5) {
                    um5Var.w0 = f5;
                } else {
                    invalidate();
                }
            }
            f6 = 1.0f;
        }
        float f21 = um5Var.w0;
        if (this.f0 != null) {
            float f22 = this.k0;
            float f23 = this.h0;
            f7 = (um5Var.z0 * f23) + ((f6 - f23) * f22);
        } else {
            f7 = um5Var.z0;
        }
        float f24 = f21 * f7;
        if (f24 > 0.0f) {
            float M4 = cn.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - M4) / 2.0f;
            if (um5Var.x == dh2Var.z) {
                measuredHeight2 -= M4 / 2.5f;
            }
            RectF rectF2 = cn.P;
            float f25 = measuredHeight2 + M4;
            rectF2.set((int) measuredWidth2, (int) measuredHeight2, (int) (measuredWidth2 + M4), (int) f25);
            if (f24 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f24 * f), 31);
            } else {
                canvas.save();
            }
            c93Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            c93Var.draw(canvas);
            canvas.restore();
            float f26 = f24 * vn5Var.c;
            if (f26 <= 0.0f || um5Var.x == dh2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f26 * f));
            canvas.drawText(this.u0, (M4 / 2.0f) + (measuredWidth2 - (this.v0 / 2.0f)), f25 + cn.M(16.0f), textPaint);
        }
    }

    @Override // f8d, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        um5 um5Var = this.w0;
        if (!um5Var.m0 || view != um5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = um5Var.h0;
        canvas.scale(f, f, um5Var.i0, um5Var.j0);
        canvas.translate(um5Var.k0, um5Var.l0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // f8d
    public final void e() {
        super.e();
        um5 um5Var = this.w0;
        qm5 qm5Var = um5Var.a;
        ImageView imageView = um5Var.A0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        um5Var.A0.getLayoutParams().width = qm5Var.d.getMeasuredWidth();
        um5Var.A0.getLayoutParams().height = qm5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        um5 um5Var = this.w0;
        um5Var.T = true;
        um5Var.invalidate();
        um5Var.T = false;
    }

    @Override // f8d, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        eh2 eh2Var;
        um5 um5Var = this.w0;
        qm5 qm5Var = um5Var.a;
        boolean z2 = um5Var.w;
        d8d d8dVar = this.d;
        if (z2 && um5Var.U && d8dVar.f != 0 && d8dVar.e != 0) {
            if (um5Var.h) {
                qm5Var.e0 = (byte) 1;
            } else if (um5Var.b) {
                qm5Var.e0 = (byte) 1;
            } else if (this.m0.b) {
                qm5Var.e0 = (byte) 0;
            } else if (um5Var.x.b) {
                qm5Var.e0 = (byte) 1;
            } else {
                qm5Var.e0 = (byte) 2;
            }
            um5Var.U = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = d8dVar.f;
        if (i6 == 0 || (i5 = d8dVar.e) == 0 || (eh2Var = um5Var.x) == null) {
            return;
        }
        eh2Var.a(i5, i6, this.l0);
    }

    @Override // f8d, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.w0.requestLayout();
        super.requestLayout();
    }
}
