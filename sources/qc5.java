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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qc5 extends fvf {
    public float k0;
    public final /* synthetic */ jc2 l0;
    public final /* synthetic */ nd5 m0;
    public final /* synthetic */ TextPaint n0;
    public final /* synthetic */ StaticLayout o0;
    public final /* synthetic */ TextPaint p0;
    public final /* synthetic */ String q0;
    public final /* synthetic */ float r0;
    public final /* synthetic */ StaticLayout s0;
    public final /* synthetic */ vb5 t0;
    public final /* synthetic */ String u0;
    public final /* synthetic */ float v0;
    public final /* synthetic */ uc5 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc5(uc5 uc5Var, Context context, jc2 jc2Var, nd5 nd5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, vb5 vb5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.w0 = uc5Var;
        this.l0 = jc2Var;
        this.m0 = nd5Var;
        this.n0 = textPaint;
        this.o0 = staticLayout;
        this.p0 = textPaint2;
        this.q0 = str;
        this.r0 = f;
        this.s0 = staticLayout2;
        this.t0 = vb5Var;
        this.u0 = str2;
        this.v0 = f2;
    }

    @Override // fvf
    public final void a() {
        super.a();
        this.k0 = this.w0.z0;
    }

    @Override // fvf
    public final void b() {
        int i;
        kc2 kc2Var;
        invalidate();
        uc5 uc5Var = this.w0;
        boolean z = uc5Var.v0;
        evf evfVar = this.d;
        if (!z && evfVar.getAlpha() != 1.0f) {
            evfVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = uc5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = uc5Var.A0.getAlpha();
            ImageView imageView2 = uc5Var.A0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new xe4((Object) this, (byte) 11)).start();
            } else if (imageView2.getParent() != null) {
                uc5Var.a.removeView(uc5Var.A0);
            }
        }
        int i2 = evfVar.f;
        if (i2 == 0 || (i = evfVar.e) == 0 || (kc2Var = uc5Var.x) == null) {
            return;
        }
        kc2Var.a(i, i2, this.l0);
    }

    @Override // fvf, android.view.ViewGroup, android.view.View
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
        uc5 uc5Var = this.w0;
        i33 i33Var = uc5Var.x0;
        Drawable drawable = uc5Var.y0;
        qc5 qc5Var = uc5Var.a;
        ImageReceiver imageReceiver = uc5Var.o0;
        fy0 fy0Var = uc5Var.R;
        evf evfVar = this.d;
        boolean z = evfVar.c.S;
        TextPaint textPaint = this.n0;
        jc2 jc2Var = this.l0;
        nd5 nd5Var = this.m0;
        if (!z || (!(evfVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || uc5Var.v0)) {
            float f8 = uc5Var.n0;
            if (f8 != 1.0f) {
                float f9 = f8 + 0.10666667f;
                uc5Var.n0 = f9;
                if (f9 > 1.0f) {
                    uc5Var.n0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (uc5Var.t0 != null) {
                canvas.save();
                float f10 = this.d0;
                canvas.scale(f10, f10, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (uc5Var.u0 == null) {
                    Paint paint = new Paint(1);
                    uc5Var.u0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(uc5Var.t0, (getMeasuredWidth() - uc5Var.t0.getWidth()) / 2.0f, (getMeasuredHeight() - uc5Var.t0.getHeight()) / 2.0f, uc5Var.u0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.g0(this.S, this.R, getMeasuredWidth() - (this.S * 2.0f), getMeasuredHeight() - (this.R * 2.0f));
                imageReceiver.setAlpha(uc5Var.n0);
                imageReceiver.g(canvas);
            }
            kc2 kc2Var = uc5Var.x;
            if (kc2Var == jc2Var.z) {
                if (uc5Var.b || !nd5Var.b) {
                    float M = pm.M(48.0f);
                    textPaint.setAlpha(jq7.d4);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (pm.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + pm.M(10.0f));
                    this.o0.draw(canvas);
                    canvas.restore();
                }
                if (fy0Var.getVisibility() != 4) {
                    fy0Var.setVisibility(4);
                }
            } else if (kc2Var.b && kc2Var.a.self) {
                if (fy0Var.getVisibility() != 0) {
                    fy0Var.setVisibility(0);
                    fy0Var.setScaleX(1.0f);
                    fy0Var.setScaleY(1.0f);
                }
                float f11 = uc5Var.B0 ? f2 : nd5Var.c;
                int M2 = pm.M(33.0f);
                if (uc5Var.r || uc5Var.b) {
                    f3 = 400.0f;
                    i = (int) sr2.i(pm.M(39.0f), nd5Var.c, pm.M(10.0f), M2);
                } else {
                    f3 = 400.0f;
                    i = (int) ((Math.max(1.0f - nd5Var.c, (uc5Var.h || uc5Var.f) ? nd5Var.n : f2) * pm.M(10.0f)) + M2);
                }
                int measuredWidth = (getMeasuredWidth() - i) / 2;
                boolean z2 = uc5Var.h;
                float f12 = (z2 || uc5Var.f) ? nd5Var.n : f2;
                if (uc5Var.b) {
                    f4 = f11;
                } else {
                    f11 = uc5Var.r ? nd5Var.c : f12;
                    f4 = (z2 || uc5Var.f) ? nd5Var.n : nd5Var.c;
                }
                float f13 = f11;
                int M3 = (int) ((pm.M(17.0f) * f4) + ((((getMeasuredHeight() - i) / 2) - pm.M(28.0f)) - (((((uc5Var.b || uc5Var.r) ? nd5Var.c : f2) * pm.M(74.0f)) + pm.M(17.0f)) * f13)));
                int i3 = M3 + i;
                drawable.setBounds(measuredWidth, M3, measuredWidth + i, i3);
                drawable.draw(canvas);
                float f14 = nd5Var.c;
                if (f14 > f2 || f12 > f2) {
                    float max = Math.max(f14, f12) * f13;
                    TextPaint textPaint2 = this.p0;
                    textPaint2.setAlpha((int) (max * f));
                    if (uc5Var.r || uc5Var.b) {
                        fy0Var.setAlpha((1.0f - f12) * max);
                    } else {
                        fy0Var.setAlpha(0.0f);
                    }
                    i2 = i3;
                    canvas.drawText(this.q0, (i / 2.0f) + (measuredWidth - (this.r0 / 2.0f)), pm.M(32.0f) + i3, textPaint2);
                } else {
                    fy0Var.setAlpha(f2);
                    i2 = i3;
                }
                fy0Var.setTranslationY(((pm.M(72.0f) + i2) + uc5Var.s0) - this.R);
                fy0Var.setTranslationX(((getMeasuredWidth() - fy0Var.getMeasuredWidth()) / 2.0f) - this.S);
                if (nd5Var.c < 1.0f && f12 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(r4, f12)) * 255.0d));
                    canvas.save();
                    canvas.translate((i / 2.0f) + (measuredWidth - (pm.M(f3) / 2.0f)), pm.M(10.0f) + i2);
                    this.s0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (fy0Var.getVisibility() != 4) {
                    fy0Var.setVisibility(4);
                }
                af1 af1Var = this.t0.i4;
                Paint paint2 = af1Var.c;
                Matrix matrix = af1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = af1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f15 = (j2 / 500.0f) + af1Var.g;
                        af1Var.g = f15;
                        if (f15 > 4.0f) {
                            af1Var.g = 0.0f;
                            um8 um8Var = af1Var.p;
                            if (um8Var != null) {
                                um8Var.run();
                            }
                        }
                        af1Var.h = currentTimeMillis;
                    }
                } else {
                    af1Var.h = currentTimeMillis;
                }
                float f16 = af1Var.g;
                if (f16 <= 1.0f) {
                    int i4 = af1Var.f;
                    matrix.setTranslate((((i4 + (r10 << 1)) * f16) - af1Var.e) - uc5Var.getX(), 0.0f);
                    af1Var.b.setLocalMatrix(matrix);
                    af1Var.d.setLocalMatrix(matrix);
                    RectF rectF = pm.P;
                    rectF.set(qc5Var.S, qc5Var.R, qc5Var.getMeasuredWidth() - qc5Var.S, qc5Var.getMeasuredHeight() - qc5Var.R);
                    canvas.drawRect(rectF, af1Var.a);
                    if (af1Var.k) {
                        if (af1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f17 = qc5Var.b;
                        canvas.drawRoundRect(rectF, f17, f17, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = uc5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            uc5Var.A0.setScaleX(qc5Var.d.getScaleX());
            uc5Var.A0.setScaleY(qc5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.R) - pm.M(80.0f);
        if (uc5Var.x != jc2Var.z) {
            canvas.save();
            if ((uc5Var.b || uc5Var.r) && !vb5.t5 && !vb5.u5) {
                measuredHeight = s98.t(1.0f, nd5Var.d0, pm.M(90.0f) * nd5Var.c, measuredHeight);
            }
            f5 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(uc5Var.H);
            canvas.restore();
        } else {
            f5 = 0.0f;
        }
        boolean z3 = uc5Var.v0;
        float f18 = uc5Var.w0;
        if (z3) {
            f6 = 1.0f;
            if (f18 != 1.0f) {
                float f19 = f18 + 0.064f;
                uc5Var.w0 = f19;
                if (f19 > 1.0f) {
                    uc5Var.w0 = 1.0f;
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
                uc5Var.w0 = f20;
                if (f20 < f5) {
                    uc5Var.w0 = f5;
                } else {
                    invalidate();
                }
            }
            f6 = 1.0f;
        }
        float f21 = uc5Var.w0;
        if (this.f0 != null) {
            float f22 = this.k0;
            float f23 = this.h0;
            f7 = (uc5Var.z0 * f23) + ((f6 - f23) * f22);
        } else {
            f7 = uc5Var.z0;
        }
        float f24 = f21 * f7;
        if (f24 > 0.0f) {
            float M4 = pm.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - M4) / 2.0f;
            if (uc5Var.x == jc2Var.z) {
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
            i33Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            i33Var.draw(canvas);
            canvas.restore();
            float f26 = f24 * nd5Var.c;
            if (f26 <= 0.0f || uc5Var.x == jc2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f26 * f));
            canvas.drawText(this.u0, (M4 / 2.0f) + (measuredWidth2 - (this.v0 / 2.0f)), f25 + pm.M(16.0f), textPaint);
        }
    }

    @Override // fvf, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        uc5 uc5Var = this.w0;
        if (!uc5Var.m0 || view != uc5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = uc5Var.h0;
        canvas.scale(f, f, uc5Var.i0, uc5Var.j0);
        canvas.translate(uc5Var.k0, uc5Var.l0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // fvf
    public final void e() {
        super.e();
        uc5 uc5Var = this.w0;
        qc5 qc5Var = uc5Var.a;
        ImageView imageView = uc5Var.A0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        uc5Var.A0.getLayoutParams().width = qc5Var.d.getMeasuredWidth();
        uc5Var.A0.getLayoutParams().height = qc5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        uc5 uc5Var = this.w0;
        uc5Var.T = true;
        uc5Var.invalidate();
        uc5Var.T = false;
    }

    @Override // fvf, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        kc2 kc2Var;
        uc5 uc5Var = this.w0;
        qc5 qc5Var = uc5Var.a;
        boolean z2 = uc5Var.w;
        evf evfVar = this.d;
        if (z2 && uc5Var.U && evfVar.f != 0 && evfVar.e != 0) {
            if (uc5Var.h) {
                qc5Var.e0 = (byte) 1;
            } else if (uc5Var.b) {
                qc5Var.e0 = (byte) 1;
            } else if (this.m0.b) {
                qc5Var.e0 = (byte) 0;
            } else if (uc5Var.x.b) {
                qc5Var.e0 = (byte) 1;
            } else {
                qc5Var.e0 = (byte) 2;
            }
            uc5Var.U = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = evfVar.f;
        if (i6 == 0 || (i5 = evfVar.e) == 0 || (kc2Var = uc5Var.x) == null) {
            return;
        }
        kc2Var.a(i5, i6, this.l0);
    }

    @Override // fvf, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.w0.requestLayout();
        super.requestLayout();
    }
}
