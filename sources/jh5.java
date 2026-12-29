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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jh5 extends enf {
    public float k0;
    public final /* synthetic */ oe2 l0;
    public final /* synthetic */ hi5 m0;
    public final /* synthetic */ TextPaint n0;
    public final /* synthetic */ StaticLayout o0;
    public final /* synthetic */ TextPaint p0;
    public final /* synthetic */ String q0;
    public final /* synthetic */ float r0;
    public final /* synthetic */ StaticLayout s0;
    public final /* synthetic */ og5 t0;
    public final /* synthetic */ String u0;
    public final /* synthetic */ float v0;
    public final /* synthetic */ nh5 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jh5(nh5 nh5Var, Context context, oe2 oe2Var, hi5 hi5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, og5 og5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.w0 = nh5Var;
        this.l0 = oe2Var;
        this.m0 = hi5Var;
        this.n0 = textPaint;
        this.o0 = staticLayout;
        this.p0 = textPaint2;
        this.q0 = str;
        this.r0 = f;
        this.s0 = staticLayout2;
        this.t0 = og5Var;
        this.u0 = str2;
        this.v0 = f2;
    }

    @Override // enf
    public final void a() {
        super.a();
        this.k0 = this.w0.z0;
    }

    @Override // enf
    public final void b() {
        int i;
        pe2 pe2Var;
        invalidate();
        nh5 nh5Var = this.w0;
        boolean z = nh5Var.v0;
        dnf dnfVar = this.d;
        if (!z && dnfVar.getAlpha() != 1.0f) {
            dnfVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = nh5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = nh5Var.A0.getAlpha();
            ImageView imageView2 = nh5Var.A0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new ui4((Object) this, (byte) 11)).start();
            } else if (imageView2.getParent() != null) {
                nh5Var.a.removeView(nh5Var.A0);
            }
        }
        int i2 = dnfVar.f;
        if (i2 == 0 || (i = dnfVar.e) == 0 || (pe2Var = nh5Var.x) == null) {
            return;
        }
        pe2Var.a(i, i2, this.l0);
    }

    @Override // enf, android.view.ViewGroup, android.view.View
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
        nh5 nh5Var = this.w0;
        a63 a63Var = nh5Var.x0;
        Drawable drawable = nh5Var.y0;
        jh5 jh5Var = nh5Var.a;
        ImageReceiver imageReceiver = nh5Var.o0;
        vy0 vy0Var = nh5Var.R;
        dnf dnfVar = this.d;
        boolean z = dnfVar.c.S;
        TextPaint textPaint = this.n0;
        oe2 oe2Var = this.l0;
        hi5 hi5Var = this.m0;
        if (!z || (!(dnfVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || nh5Var.v0)) {
            float f8 = nh5Var.n0;
            if (f8 != 1.0f) {
                float f9 = f8 + 0.10666667f;
                nh5Var.n0 = f9;
                if (f9 > 1.0f) {
                    nh5Var.n0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (nh5Var.t0 != null) {
                canvas.save();
                float f10 = this.d0;
                canvas.scale(f10, f10, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (nh5Var.u0 == null) {
                    Paint paint = new Paint(1);
                    nh5Var.u0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(nh5Var.t0, (getMeasuredWidth() - nh5Var.t0.getWidth()) / 2.0f, (getMeasuredHeight() - nh5Var.t0.getHeight()) / 2.0f, nh5Var.u0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.g0(this.S, this.R, getMeasuredWidth() - (this.S * 2.0f), getMeasuredHeight() - (this.R * 2.0f));
                imageReceiver.setAlpha(nh5Var.n0);
                imageReceiver.g(canvas);
            }
            pe2 pe2Var = nh5Var.x;
            if (pe2Var == oe2Var.z) {
                if (nh5Var.b || !hi5Var.b) {
                    float M = nm.M(48.0f);
                    textPaint.setAlpha(ex7.d4);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (nm.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + nm.M(10.0f));
                    this.o0.draw(canvas);
                    canvas.restore();
                }
                if (vy0Var.getVisibility() != 4) {
                    vy0Var.setVisibility(4);
                }
            } else if (pe2Var.b && pe2Var.a.self) {
                if (vy0Var.getVisibility() != 0) {
                    vy0Var.setVisibility(0);
                    vy0Var.setScaleX(1.0f);
                    vy0Var.setScaleY(1.0f);
                }
                float f11 = nh5Var.B0 ? f2 : hi5Var.c;
                int M2 = nm.M(33.0f);
                if (nh5Var.r || nh5Var.b) {
                    f3 = 400.0f;
                    i = (int) eu2.i(nm.M(39.0f), hi5Var.c, nm.M(10.0f), M2);
                } else {
                    f3 = 400.0f;
                    i = (int) ((Math.max(1.0f - hi5Var.c, (nh5Var.h || nh5Var.f) ? hi5Var.n : f2) * nm.M(10.0f)) + M2);
                }
                int measuredWidth = (getMeasuredWidth() - i) / 2;
                boolean z2 = nh5Var.h;
                float f12 = (z2 || nh5Var.f) ? hi5Var.n : f2;
                if (nh5Var.b) {
                    f4 = f11;
                } else {
                    f11 = nh5Var.r ? hi5Var.c : f12;
                    f4 = (z2 || nh5Var.f) ? hi5Var.n : hi5Var.c;
                }
                float f13 = f11;
                int M3 = (int) ((nm.M(17.0f) * f4) + ((((getMeasuredHeight() - i) / 2) - nm.M(28.0f)) - (((((nh5Var.b || nh5Var.r) ? hi5Var.c : f2) * nm.M(74.0f)) + nm.M(17.0f)) * f13)));
                int i3 = M3 + i;
                drawable.setBounds(measuredWidth, M3, measuredWidth + i, i3);
                drawable.draw(canvas);
                float f14 = hi5Var.c;
                if (f14 > f2 || f12 > f2) {
                    float max = Math.max(f14, f12) * f13;
                    TextPaint textPaint2 = this.p0;
                    textPaint2.setAlpha((int) (max * f));
                    if (nh5Var.r || nh5Var.b) {
                        vy0Var.setAlpha((1.0f - f12) * max);
                    } else {
                        vy0Var.setAlpha(0.0f);
                    }
                    i2 = i3;
                    canvas.drawText(this.q0, (i / 2.0f) + (measuredWidth - (this.r0 / 2.0f)), nm.M(32.0f) + i3, textPaint2);
                } else {
                    vy0Var.setAlpha(f2);
                    i2 = i3;
                }
                vy0Var.setTranslationY(((nm.M(72.0f) + i2) + nh5Var.s0) - this.R);
                vy0Var.setTranslationX(((getMeasuredWidth() - vy0Var.getMeasuredWidth()) / 2.0f) - this.S);
                if (hi5Var.c < 1.0f && f12 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(r4, f12)) * 255.0d));
                    canvas.save();
                    canvas.translate((i / 2.0f) + (measuredWidth - (nm.M(f3) / 2.0f)), nm.M(10.0f) + i2);
                    this.s0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (vy0Var.getVisibility() != 4) {
                    vy0Var.setVisibility(4);
                }
                vf1 vf1Var = this.t0.i4;
                Paint paint2 = vf1Var.c;
                Matrix matrix = vf1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = vf1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f15 = (j2 / 500.0f) + vf1Var.g;
                        vf1Var.g = f15;
                        if (f15 > 4.0f) {
                            vf1Var.g = 0.0f;
                            ru8 ru8Var = vf1Var.p;
                            if (ru8Var != null) {
                                ru8Var.run();
                            }
                        }
                        vf1Var.h = currentTimeMillis;
                    }
                } else {
                    vf1Var.h = currentTimeMillis;
                }
                float f16 = vf1Var.g;
                if (f16 <= 1.0f) {
                    int i4 = vf1Var.f;
                    matrix.setTranslate((((i4 + (r10 << 1)) * f16) - vf1Var.e) - nh5Var.getX(), 0.0f);
                    vf1Var.b.setLocalMatrix(matrix);
                    vf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = nm.P;
                    rectF.set(jh5Var.S, jh5Var.R, jh5Var.getMeasuredWidth() - jh5Var.S, jh5Var.getMeasuredHeight() - jh5Var.R);
                    canvas.drawRect(rectF, vf1Var.a);
                    if (vf1Var.k) {
                        if (vf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f17 = jh5Var.b;
                        canvas.drawRoundRect(rectF, f17, f17, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = nh5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            nh5Var.A0.setScaleX(jh5Var.d.getScaleX());
            nh5Var.A0.setScaleY(jh5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.R) - nm.M(80.0f);
        if (nh5Var.x != oe2Var.z) {
            canvas.save();
            if ((nh5Var.b || nh5Var.r) && !og5.t5 && !og5.u5) {
                measuredHeight = y69.d(1.0f, hi5Var.d0, nm.M(90.0f) * hi5Var.c, measuredHeight);
            }
            f5 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(nh5Var.H);
            canvas.restore();
        } else {
            f5 = 0.0f;
        }
        boolean z3 = nh5Var.v0;
        float f18 = nh5Var.w0;
        if (z3) {
            f6 = 1.0f;
            if (f18 != 1.0f) {
                float f19 = f18 + 0.064f;
                nh5Var.w0 = f19;
                if (f19 > 1.0f) {
                    nh5Var.w0 = 1.0f;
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
                nh5Var.w0 = f20;
                if (f20 < f5) {
                    nh5Var.w0 = f5;
                } else {
                    invalidate();
                }
            }
            f6 = 1.0f;
        }
        float f21 = nh5Var.w0;
        if (this.f0 != null) {
            float f22 = this.k0;
            float f23 = this.h0;
            f7 = (nh5Var.z0 * f23) + ((f6 - f23) * f22);
        } else {
            f7 = nh5Var.z0;
        }
        float f24 = f21 * f7;
        if (f24 > 0.0f) {
            float M4 = nm.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - M4) / 2.0f;
            if (nh5Var.x == oe2Var.z) {
                measuredHeight2 -= M4 / 2.5f;
            }
            RectF rectF2 = nm.P;
            float f25 = measuredHeight2 + M4;
            rectF2.set((int) measuredWidth2, (int) measuredHeight2, (int) (measuredWidth2 + M4), (int) f25);
            if (f24 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f24 * f), 31);
            } else {
                canvas.save();
            }
            a63Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            a63Var.draw(canvas);
            canvas.restore();
            float f26 = f24 * hi5Var.c;
            if (f26 <= 0.0f || nh5Var.x == oe2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f26 * f));
            canvas.drawText(this.u0, (M4 / 2.0f) + (measuredWidth2 - (this.v0 / 2.0f)), f25 + nm.M(16.0f), textPaint);
        }
    }

    @Override // enf, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        nh5 nh5Var = this.w0;
        if (!nh5Var.m0 || view != nh5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = nh5Var.h0;
        canvas.scale(f, f, nh5Var.i0, nh5Var.j0);
        canvas.translate(nh5Var.k0, nh5Var.l0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // enf
    public final void e() {
        super.e();
        nh5 nh5Var = this.w0;
        jh5 jh5Var = nh5Var.a;
        ImageView imageView = nh5Var.A0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        nh5Var.A0.getLayoutParams().width = jh5Var.d.getMeasuredWidth();
        nh5Var.A0.getLayoutParams().height = jh5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        nh5 nh5Var = this.w0;
        nh5Var.T = true;
        nh5Var.invalidate();
        nh5Var.T = false;
    }

    @Override // enf, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        pe2 pe2Var;
        nh5 nh5Var = this.w0;
        jh5 jh5Var = nh5Var.a;
        boolean z2 = nh5Var.w;
        dnf dnfVar = this.d;
        if (z2 && nh5Var.U && dnfVar.f != 0 && dnfVar.e != 0) {
            if (nh5Var.h) {
                jh5Var.e0 = (byte) 1;
            } else if (nh5Var.b) {
                jh5Var.e0 = (byte) 1;
            } else if (this.m0.b) {
                jh5Var.e0 = (byte) 0;
            } else if (nh5Var.x.b) {
                jh5Var.e0 = (byte) 1;
            } else {
                jh5Var.e0 = (byte) 2;
            }
            nh5Var.U = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = dnfVar.f;
        if (i6 == 0 || (i5 = dnfVar.e) == 0 || (pe2Var = nh5Var.x) == null) {
            return;
        }
        pe2Var.a(i5, i6, this.l0);
    }

    @Override // enf, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.w0.requestLayout();
        super.requestLayout();
    }
}
