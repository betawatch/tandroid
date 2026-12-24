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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class um5 extends r9d {
    public float k0;
    public final /* synthetic */ fh2 l0;
    public final /* synthetic */ zn5 m0;
    public final /* synthetic */ TextPaint n0;
    public final /* synthetic */ StaticLayout o0;
    public final /* synthetic */ TextPaint p0;
    public final /* synthetic */ String q0;
    public final /* synthetic */ float r0;
    public final /* synthetic */ StaticLayout s0;
    public final /* synthetic */ yl5 t0;
    public final /* synthetic */ String u0;
    public final /* synthetic */ float v0;
    public final /* synthetic */ ym5 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public um5(ym5 ym5Var, Context context, fh2 fh2Var, zn5 zn5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, yl5 yl5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.w0 = ym5Var;
        this.l0 = fh2Var;
        this.m0 = zn5Var;
        this.n0 = textPaint;
        this.o0 = staticLayout;
        this.p0 = textPaint2;
        this.q0 = str;
        this.r0 = f;
        this.s0 = staticLayout2;
        this.t0 = yl5Var;
        this.u0 = str2;
        this.v0 = f2;
    }

    @Override // r9d
    public final void a() {
        super.a();
        this.k0 = this.w0.z0;
    }

    @Override // r9d
    public final void b() {
        int i;
        gh2 gh2Var;
        invalidate();
        ym5 ym5Var = this.w0;
        boolean z = ym5Var.v0;
        p9d p9dVar = this.d;
        if (!z && p9dVar.getAlpha() != 1.0f) {
            p9dVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = ym5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = ym5Var.A0.getAlpha();
            ImageView imageView2 = ym5Var.A0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new so4((Object) this, (byte) 10)).start();
            } else if (imageView2.getParent() != null) {
                ym5Var.a.removeView(ym5Var.A0);
            }
        }
        int i2 = p9dVar.f;
        if (i2 == 0 || (i = p9dVar.e) == 0 || (gh2Var = ym5Var.x) == null) {
            return;
        }
        gh2Var.a(i, i2, this.l0);
    }

    @Override // r9d, android.view.ViewGroup, android.view.View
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
        ym5 ym5Var = this.w0;
        e93 e93Var = ym5Var.x0;
        Drawable drawable = ym5Var.y0;
        um5 um5Var = ym5Var.a;
        ImageReceiver imageReceiver = ym5Var.o0;
        a01 a01Var = ym5Var.R;
        p9d p9dVar = this.d;
        boolean z = p9dVar.c.S;
        TextPaint textPaint = this.n0;
        fh2 fh2Var = this.l0;
        zn5 zn5Var = this.m0;
        if (!z || (!(p9dVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || ym5Var.v0)) {
            float f8 = ym5Var.n0;
            if (f8 != 1.0f) {
                float f9 = f8 + 0.10666667f;
                ym5Var.n0 = f9;
                if (f9 > 1.0f) {
                    ym5Var.n0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (ym5Var.t0 != null) {
                canvas.save();
                float f10 = this.d0;
                canvas.scale(f10, f10, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (ym5Var.u0 == null) {
                    Paint paint = new Paint(1);
                    ym5Var.u0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(ym5Var.t0, (getMeasuredWidth() - ym5Var.t0.getWidth()) / 2.0f, (getMeasuredHeight() - ym5Var.t0.getHeight()) / 2.0f, ym5Var.u0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.h0(this.S, this.R, getMeasuredWidth() - (this.S * 2.0f), getMeasuredHeight() - (this.R * 2.0f));
                imageReceiver.setAlpha(ym5Var.n0);
                imageReceiver.g(canvas);
            }
            gh2 gh2Var = ym5Var.x;
            if (gh2Var == fh2Var.z) {
                if (ym5Var.b || !zn5Var.b) {
                    float M = cn.M(48.0f);
                    textPaint.setAlpha(j38.d4);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (cn.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + cn.M(10.0f));
                    this.o0.draw(canvas);
                    canvas.restore();
                }
                if (a01Var.getVisibility() != 4) {
                    a01Var.setVisibility(4);
                }
            } else if (gh2Var.b && gh2Var.a.self) {
                if (a01Var.getVisibility() != 0) {
                    a01Var.setVisibility(0);
                    a01Var.setScaleX(1.0f);
                    a01Var.setScaleY(1.0f);
                }
                float f11 = ym5Var.B0 ? f2 : zn5Var.c;
                int M2 = cn.M(33.0f);
                if (ym5Var.r || ym5Var.b) {
                    f3 = 400.0f;
                    i = (int) ax2.i(cn.M(39.0f), zn5Var.c, cn.M(10.0f), M2);
                } else {
                    f3 = 400.0f;
                    i = (int) ((Math.max(1.0f - zn5Var.c, (ym5Var.h || ym5Var.f) ? zn5Var.n : f2) * cn.M(10.0f)) + M2);
                }
                int measuredWidth = (getMeasuredWidth() - i) / 2;
                boolean z2 = ym5Var.h;
                float f12 = (z2 || ym5Var.f) ? zn5Var.n : f2;
                if (ym5Var.b) {
                    f4 = f11;
                } else {
                    f11 = ym5Var.r ? zn5Var.c : f12;
                    f4 = (z2 || ym5Var.f) ? zn5Var.n : zn5Var.c;
                }
                float f13 = f11;
                int M3 = (int) ((cn.M(17.0f) * f4) + ((((getMeasuredHeight() - i) / 2) - cn.M(28.0f)) - (((((ym5Var.b || ym5Var.r) ? zn5Var.c : f2) * cn.M(74.0f)) + cn.M(17.0f)) * f13)));
                int i3 = M3 + i;
                drawable.setBounds(measuredWidth, M3, measuredWidth + i, i3);
                drawable.draw(canvas);
                float f14 = zn5Var.c;
                if (f14 > f2 || f12 > f2) {
                    float max = Math.max(f14, f12) * f13;
                    TextPaint textPaint2 = this.p0;
                    textPaint2.setAlpha((int) (max * f));
                    if (ym5Var.r || ym5Var.b) {
                        a01Var.setAlpha((1.0f - f12) * max);
                    } else {
                        a01Var.setAlpha(0.0f);
                    }
                    i2 = i3;
                    canvas.drawText(this.q0, (i / 2.0f) + (measuredWidth - (this.r0 / 2.0f)), cn.M(32.0f) + i3, textPaint2);
                } else {
                    a01Var.setAlpha(f2);
                    i2 = i3;
                }
                a01Var.setTranslationY(((cn.M(72.0f) + i2) + ym5Var.s0) - this.R);
                a01Var.setTranslationX(((getMeasuredWidth() - a01Var.getMeasuredWidth()) / 2.0f) - this.S);
                if (zn5Var.c < 1.0f && f12 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(r4, f12)) * 255.0d));
                    canvas.save();
                    canvas.translate((i / 2.0f) + (measuredWidth - (cn.M(f3) / 2.0f)), cn.M(10.0f) + i2);
                    this.s0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (a01Var.getVisibility() != 4) {
                    a01Var.setVisibility(4);
                }
                jh1 jh1Var = this.t0.i4;
                Paint paint2 = jh1Var.c;
                Matrix matrix = jh1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = jh1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f15 = (j2 / 500.0f) + jh1Var.g;
                        jh1Var.g = f15;
                        if (f15 > 4.0f) {
                            jh1Var.g = 0.0f;
                            n19 n19Var = jh1Var.p;
                            if (n19Var != null) {
                                n19Var.run();
                            }
                        }
                        jh1Var.h = currentTimeMillis;
                    }
                } else {
                    jh1Var.h = currentTimeMillis;
                }
                float f16 = jh1Var.g;
                if (f16 <= 1.0f) {
                    int i4 = jh1Var.f;
                    matrix.setTranslate((((i4 + (r10 << 1)) * f16) - jh1Var.e) - ym5Var.getX(), 0.0f);
                    jh1Var.b.setLocalMatrix(matrix);
                    jh1Var.d.setLocalMatrix(matrix);
                    RectF rectF = cn.P;
                    rectF.set(um5Var.S, um5Var.R, um5Var.getMeasuredWidth() - um5Var.S, um5Var.getMeasuredHeight() - um5Var.R);
                    canvas.drawRect(rectF, jh1Var.a);
                    if (jh1Var.k) {
                        if (jh1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f17 = um5Var.b;
                        canvas.drawRoundRect(rectF, f17, f17, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = ym5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            ym5Var.A0.setScaleX(um5Var.d.getScaleX());
            ym5Var.A0.setScaleY(um5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.R) - cn.M(80.0f);
        if (ym5Var.x != fh2Var.z) {
            canvas.save();
            if ((ym5Var.b || ym5Var.r) && !yl5.t5 && !yl5.u5) {
                measuredHeight = dg9.d(1.0f, zn5Var.d0, cn.M(90.0f) * zn5Var.c, measuredHeight);
            }
            f5 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(ym5Var.H);
            canvas.restore();
        } else {
            f5 = 0.0f;
        }
        boolean z3 = ym5Var.v0;
        float f18 = ym5Var.w0;
        if (z3) {
            f6 = 1.0f;
            if (f18 != 1.0f) {
                float f19 = f18 + 0.064f;
                ym5Var.w0 = f19;
                if (f19 > 1.0f) {
                    ym5Var.w0 = 1.0f;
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
                ym5Var.w0 = f20;
                if (f20 < f5) {
                    ym5Var.w0 = f5;
                } else {
                    invalidate();
                }
            }
            f6 = 1.0f;
        }
        float f21 = ym5Var.w0;
        if (this.f0 != null) {
            float f22 = this.k0;
            float f23 = this.h0;
            f7 = (ym5Var.z0 * f23) + ((f6 - f23) * f22);
        } else {
            f7 = ym5Var.z0;
        }
        float f24 = f21 * f7;
        if (f24 > 0.0f) {
            float M4 = cn.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - M4) / 2.0f;
            if (ym5Var.x == fh2Var.z) {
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
            e93Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            e93Var.draw(canvas);
            canvas.restore();
            float f26 = f24 * zn5Var.c;
            if (f26 <= 0.0f || ym5Var.x == fh2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f26 * f));
            canvas.drawText(this.u0, (M4 / 2.0f) + (measuredWidth2 - (this.v0 / 2.0f)), f25 + cn.M(16.0f), textPaint);
        }
    }

    @Override // r9d, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ym5 ym5Var = this.w0;
        if (!ym5Var.m0 || view != ym5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = ym5Var.h0;
        canvas.scale(f, f, ym5Var.i0, ym5Var.j0);
        canvas.translate(ym5Var.k0, ym5Var.l0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // r9d
    public final void e() {
        super.e();
        ym5 ym5Var = this.w0;
        um5 um5Var = ym5Var.a;
        ImageView imageView = ym5Var.A0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        ym5Var.A0.getLayoutParams().width = um5Var.d.getMeasuredWidth();
        ym5Var.A0.getLayoutParams().height = um5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        ym5 ym5Var = this.w0;
        ym5Var.T = true;
        ym5Var.invalidate();
        ym5Var.T = false;
    }

    @Override // r9d, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        gh2 gh2Var;
        ym5 ym5Var = this.w0;
        um5 um5Var = ym5Var.a;
        boolean z2 = ym5Var.w;
        p9d p9dVar = this.d;
        if (z2 && ym5Var.U && p9dVar.f != 0 && p9dVar.e != 0) {
            if (ym5Var.h) {
                um5Var.e0 = (byte) 1;
            } else if (ym5Var.b) {
                um5Var.e0 = (byte) 1;
            } else if (this.m0.b) {
                um5Var.e0 = (byte) 0;
            } else if (ym5Var.x.b) {
                um5Var.e0 = (byte) 1;
            } else {
                um5Var.e0 = (byte) 2;
            }
            ym5Var.U = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = p9dVar.f;
        if (i6 == 0 || (i5 = p9dVar.e) == 0 || (gh2Var = ym5Var.x) == null) {
            return;
        }
        gh2Var.a(i5, i6, this.l0);
    }

    @Override // r9d, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.w0.requestLayout();
        super.requestLayout();
    }
}
